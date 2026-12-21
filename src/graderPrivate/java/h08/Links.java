package h08;

import h08.implementations.AnonymousClassFactory;
import h08.implementations.LambdaFactory;
import h08.implementations.MethodReferences;
import kotlin.Pair;
import org.opentest4j.AssertionFailedError;
import org.tudalgo.algoutils.tutor.general.match.MatchingUtils;
import org.tudalgo.algoutils.tutor.general.reflections.*;
import spoon.reflect.code.*;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.emptyContext;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.fail;

public class Links {
    private static final double MIN_SIMILARITY = 0.85;

    // classes used in tests, i.e., that shouldn't be part of the student implementation
    private static final Set<String> TEST_CLASSES = Set.of(
        "h08.H8_1",
        "h08.H8_2",
        "h08.H8_3",
        "h08.H8_4",
        "h08.H8_5",
        "h08.H8_6",
        "h08.H08_RubricProviderPrivate",
        "h08.Links",
        "h08.TestUtils"
    );
    private static final Set<Class<?>> CLASSES = getClasses();

    public static Set<Class<?>> getClasses() {
        try {
            return Arrays.stream(ReflectUtils.getClassesRecursive("h08"))
                .filter(clazz -> !TEST_CLASSES.contains(clazz.getName()))
                .collect(Collectors.toUnmodifiableSet());
        } catch (IOException e) {
            return fail(e, emptyContext(), r -> "Something was thrown"); // should not happen
        }
    }

    public static TypeLink classLink(String className) {
        return CLASSES.stream()
            .map(clazz -> new Pair<>(clazz, MatchingUtils.similarity(className, clazz.getName())))
            .filter(pair -> pair.getSecond() >= MIN_SIMILARITY)
            .sorted(Comparator.comparingDouble((Pair<?, Double> pair) -> pair.getSecond()).reversed())
            .map(Pair::getFirst)
            .findFirst()
            .map(BasicTypeLink::of)
            .orElseThrow(() -> new AssertionFailedError("Could not find matching class for " + className));
    }

    public static ConstructorLink constructorLink(TypeLink typeLink, Class<?>... paramTypes) {
        return Optional.of(typeLink)
            .map(TypeLink::reflection)
            .flatMap(type -> Stream.concat(Arrays.stream(type.getConstructors()), Arrays.stream(type.getDeclaredConstructors()))
                .distinct()
                .filter(method -> Arrays.equals(method.getParameterTypes(), paramTypes))
                .findAny())
            .map(BasicConstructorLink::of)
            .orElseThrow(() -> new AssertionFailedError("Couldn't find correct constructor in class " + typeLink.name()));
    }

    public static MethodLink methodLink(TypeLink typeLink, String name, Class<?> returnType, Class<?>... paramTypes) {
        return Optional.of(typeLink)
            .map(TypeLink::reflection)
            .flatMap(type -> Stream.concat(Arrays.stream(type.getMethods()), Arrays.stream(type.getDeclaredMethods()))
                .distinct()
                .filter(method -> MatchingUtils.similarity(name, method.getName()) >= MIN_SIMILARITY)
                .filter(method -> method.getReturnType().equals(returnType))
                .filter(method -> Arrays.equals(method.getParameterTypes(), paramTypes))
                .findAny())
            .map(BasicMethodLink::of)
            .orElseThrow(() -> new AssertionFailedError("Could not find method " + name + " in " + typeLink.name()));
    }

    private static Method mthFrom(Class<?> clazz, String name, Class<?>... paramTypes) {
        return Arrays.stream(clazz.getDeclaredMethods())
            .filter(mth ->
                mth.getName().equals(name)
                    && Arrays.equals(mth.getParameterTypes(), paramTypes)
            ).findFirst()
            .orElseThrow(() -> new AssertionFailedError("Unable to find method " + name + " in " + clazz.getName()));
    }

    public static Method mthFromAnonFactory(String name, Class<?>... paramTypes) {
        return mthFrom(AnonymousClassFactory.class, name, paramTypes);
    }

    public static Method mthFromLambdaFactory(String name, Class<?>... paramTypes) {
        return mthFrom(LambdaFactory.class, name, paramTypes);
    }

    public static Method mthFromMthRef(String name, Class<?>... paramTypes) {
        return mthFrom(MethodReferences.class, name, paramTypes);
    }

    // resolves variable references
    private static List<? extends CtExpression<?>> getReturnedExpressions(Method mth) {
        final var stmts = BasicMethodLink.of(mth)
            .getCtElement()
            .getBody()
            .getStatements();
        return stmts
            .stream()
            .filter(CtReturn.class::isInstance)
            .map(c -> ((CtReturn<?>) c).getReturnedExpression())
            .map(e -> e instanceof CtVariableRead<?> r ? stmts
                .stream()
                .map(stmt -> {
                    if (stmt instanceof CtLocalVariable<?> v && v.getReference().equals(r.getVariable()))
                        return v.getAssignment();
                    else if (stmt instanceof CtAssignment<?, ?> a && a.getAssigned() instanceof CtVariableWrite<?> w && w.getVariable().equals(r.getVariable()))
                        return a.getAssignment();
                    return null;
                })
                .filter(Objects::nonNull)
                .reduce((_$, $) -> $) // $
                .orElseThrow(() -> new AssertionFailedError("failed to find last assignment to variable referenced by return expression"))
                : e)
            .toList();
    }

    public static CtLambda<?> getReturnedLambda(Method mth) {
        return (CtLambda<?>) getReturnedExpressions(mth)
            .stream()
            .filter(CtLambda.class::isInstance)
            .reduce((_$, $) -> $) // $
            .orElseThrow(() -> new AssertionFailedError("No return statement returning a lambda expression found in " + mth.getName()));
    }

    public static CtNewClass<?> getRetClass(Method mth) {
        return (CtNewClass<?>) getReturnedExpressions(mth)
            .stream()
            .filter(CtNewClass.class::isInstance)
            .reduce((_$, $) -> $) // $
            .orElseThrow(() -> new AssertionFailedError("No return statement returning an anonymous class found in " + mth.getName()));
    }

    public static CtExecutableReferenceExpression<?, ?> getRetRef(Method mth) {
        return (CtExecutableReferenceExpression<?, ?>) getReturnedExpressions(mth)
            .stream()
            .filter(CtExecutableReferenceExpression.class::isInstance)
            .reduce((_$, $) -> $) // $
            .orElseThrow(() -> new AssertionFailedError("No return statement returning a method reference found in " + mth.getName()));
    }
}
