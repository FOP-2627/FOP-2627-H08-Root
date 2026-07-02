package h08.implementations;

import h08.Links;
import h08.TestUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.SpoonUtils;
import org.tudalgo.algoutils.tutor.general.assertions.Context;
import org.tudalgo.algoutils.tutor.general.reflections.ConstructorLink;
import org.tudalgo.algoutils.tutor.general.reflections.MethodLink;
import spoon.reflect.code.CtLambda;
import spoon.reflect.declaration.CtMethod;
import spoon.reflect.declaration.CtType;

import static h08.TestUtils.assertDoubleEquals;
import static h08.TestUtils.assertLambdaMatchesRegex;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

@TestForSubmission
public class MyStringBiFunctionImplementationTests {

    @ParameterizedTest
    @ArgumentsSource(TestUtils.CartesianProductProvider_5x5.class)
    public void testMethodImpl(double x, double y) {
        Context context = contextBuilder()
            .add("sub argument 1", x)
            .add("sub argument 2", y)
            .build();

        assertDoubleEquals(x - y, Methods.sub(x, y), 1e-6, context,
            r -> "Methods.sub(double, double) did not return the correct value");
    }

    @ParameterizedTest
    @ArgumentsSource(TestUtils.CartesianProductProvider_5x5.class)
    public void testClassImpl(double x, double y) throws Throwable {
        ConstructorLink constructorLink = assertCallNotNull(Links.SUB_CONSTRUCTOR_LINK::get, emptyContext(),
            r -> "Could not find no-args constructor for h08.implementations.Sub");
        Object instance = callObject(constructorLink::invoke, emptyContext(),
            r -> "An exception occurred while invoking constructor of h08.implementations.Sub");
        MethodLink methodLink = assertCallNotNull(Links.SUB_APPLY_LINK::get, emptyContext(),
            r -> "Could not find method apply(double, double) in class h08.implementations.Sub");
        Context context = contextBuilder()
            .add("apply argument 1", x)
            .add("apply argument 2", y)
            .build();

        assertDoubleEquals(x - y, methodLink.invoke(instance, x, y), 1e-6, context,
            r -> "Sub.apply(double, double) did not return the correct value");
    }

    @ParameterizedTest
    @ArgumentsSource(TestUtils.CartesianProductProvider_5x5.class)
    public void testAnonymousClassImpl(double x, double y) throws Throwable {
        MethodLink methodLink = assertCallNotNull(Links.MY_DOUBLE_BI_FUNCTION_APPLY_LINK::get, emptyContext(),
            r -> "Could not find method apply(double, double) in h08.functions.MyDoubleBiFunction");
        Object anonymousClassInstance = AnonymousClassFactory.sub();
        Context context = contextBuilder()
            .add("sub argument 1", x)
            .add("sub argument 2", y)
            .build();

        assertDoubleEquals(x - y, methodLink.invoke(anonymousClassInstance, x, y), 1e-6, context,
            r -> "The apply-function of the returned anonymous class did not return the correct value");
    }

    @ParameterizedTest
    @ArgumentsSource(TestUtils.CartesianProductProvider_5x5.class)
    public void testLambdaImpl(double x, double y) throws Throwable {
        MethodLink methodLink = assertCallNotNull(Links.MY_DOUBLE_BI_FUNCTION_APPLY_LINK::get, emptyContext(),
            r -> "Could not find method apply(double, double) in h08.functions.MyDoubleBiFunction");
        Object lambdaInstance = LambdaFactory.sub();
        Context context = contextBuilder()
            .add("sub argument 1", x)
            .add("sub argument 2", y)
            .build();

        assertDoubleEquals(x - y, methodLink.invoke(lambdaInstance, x, y), 1e-6, context,
            r -> "The apply-function of the returned lambda did not return the correct value");
    }

    @Test
    public void testVA() {
        CtType<?> ctType = SpoonUtils.getType(LambdaFactory.class.getName());
        CtMethod<?> ctMethod = ctType.getMethods()
            .stream()
            .filter(method -> method.getSimpleName().equals("sub") && method.getParameters().isEmpty())
            .findAny()
            .orElseThrow();
        CtLambda<?> lambda = assertNotNull(ctMethod.getBody()
                .filterChildren(ctElement -> ctElement instanceof CtLambda<?>)
                .first(),
            emptyContext(),
            r -> "No lambdas found in Lambdas.prod()");

        assertLambdaMatchesRegex("^\\( ?double [\\w$]+ ?, ?double [\\w$]+ ?\\) ?-> ?\\{.*}$",
            lambda.toString().replaceAll("\\s+", " ").trim(),
            emptyContext(),
            r -> "The lambda expression does not match the regular expression");
    }
}
