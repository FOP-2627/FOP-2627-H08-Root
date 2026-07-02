package h08.implementations;

import h08.Links;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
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
public class MyStringFunctionImplementationTests {

    @ParameterizedTest
    @ValueSource(doubles = {1.1, 2.2, 3.3, 4.4, 5.5})
    public void testMethodImpl(double x) {
        Context context = contextBuilder()
            .add("sqr argument 1", x)
            .build();

        assertDoubleEquals(x * x, Methods.sqr(x), 1e-6, context,
            r -> "Methods.sqr(double) did not return the correct value");
    }

    @ParameterizedTest
    @ValueSource(doubles = {1.1, 2.2, 3.3, 4.4, 5.5})
    public void testClassImpl(double x) throws Throwable {
        ConstructorLink constructorLink = assertCallNotNull(Links.SQR_CONSTRUCTOR_LINK::get, emptyContext(),
            r -> "Could not find no-args constructor for h08.implementations.Sqr");
        Object instance = callObject(constructorLink::invoke, emptyContext(),
            r -> "An exception occurred while invoking constructor of h08.implementations.Sqr");
        MethodLink methodLink = assertCallNotNull(Links.SQR_APPLY_LINK::get, emptyContext(),
            r -> "Could not find method apply(double) in class h08.implementations.Sqr");
        Context context = contextBuilder()
            .add("apply argument 1", x)
            .build();

        assertDoubleEquals(x * x, methodLink.invoke(instance, x), 1e-6, context,
            r -> "Sqr.apply(double) did not return the correct value");
    }

    @ParameterizedTest
    @ValueSource(doubles = {1.1, 2.2, 3.3, 4.4, 5.5})
    public void testAnonymousClassImpl(double x) throws Throwable {
        MethodLink methodLink = assertCallNotNull(Links.MY_DOUBLE_FUNCTION_APPLY_LINK::get, emptyContext(),
            r -> "Could not find method apply(double) in h08.functions.MyDoubleFunction");
        Object anonymousClassInstance = AnonymousClassFactory.sqr();
        Context context = contextBuilder()
            .add("sqr argument 1", x)
            .build();

        assertDoubleEquals(x * x, methodLink.invoke(anonymousClassInstance, x), 1e-6, context,
            r -> "The apply-function of the returned anonymous class did not return the correct value");
    }

    @ParameterizedTest
    @ValueSource(doubles = {1.1, 2.2, 3.3, 4.4, 5.5})
    public void testLambdaImpl(double x) throws Throwable {
        MethodLink methodLink = assertCallNotNull(Links.MY_DOUBLE_FUNCTION_APPLY_LINK::get, emptyContext(),
            r -> "Could not find method apply(double) in h08.functions.MyDoubleFunction");
        Object lambdaInstance = LambdaFactory.sqr();
        Context context = contextBuilder()
            .add("sqr argument 1", x)
            .build();

        assertDoubleEquals(x * x, methodLink.invoke(lambdaInstance, x), 1e-6, context,
            r -> "The apply-function of the returned lambda did not return the correct value");
    }

    @ParameterizedTest
    @ValueSource(doubles = {1.1, 2.2, 3.3, 4.4, 5.5})
    public void testMethodReferenceImpl(double x) throws Throwable {
        MethodLink methodLink = assertCallNotNull(Links.MY_DOUBLE_FUNCTION_APPLY_LINK::get, emptyContext(),
            r -> "Could not find method apply(double) in h08.functions.MyDoubleFunction");
        Object methodRefInstance = MethodReferences.sqrt();
        Context context = contextBuilder()
            .add("sqr argument 1", x)
            .build();

        assertDoubleEquals(Math.sqrt(x), methodLink.invoke(methodRefInstance, x), 1e-6, context,
            r -> "The apply-function of the returned method reference did not return the correct value");
    }

    @Test
    public void testVA() {
        CtType<?> ctType = SpoonUtils.getType(LambdaFactory.class.getName());
        CtMethod<?> ctMethod = ctType.getMethods()
            .stream()
            .filter(method -> method.getSimpleName().equals("sqr") && method.getParameters().isEmpty())
            .findAny()
            .orElseThrow();
        CtLambda<?> lambda = assertNotNull(ctMethod.getBody()
                .filterChildren(ctElement -> ctElement instanceof CtLambda<?>)
                .first(),
            emptyContext(),
            r -> "No lambdas found in Lambdas.prod()");

        assertLambdaMatchesRegex("^(?:[\\w$]+|\\( ?[\\w$]+ ?\\)) ?->.*",
            lambda.toString().replaceAll("\\s+", " ").trim(),
            emptyContext(),
            r -> "The lambda expression does not match the regular expression");
    }
}
