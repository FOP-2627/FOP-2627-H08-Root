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

import java.util.stream.DoubleStream;

import static h08.TestUtils.assertDoubleEquals;
import static h08.TestUtils.assertLambdaMatchesRegex;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

@TestForSubmission
public class MyStringVariadicFunctionImplementationTests {

    @ParameterizedTest
    @ArgumentsSource(TestUtils.SeriesProvider_5.class)
    public void testMethodImpl(double[] values) {
        Context context = contextBuilder()
            .add("prod argument 1", values)
            .build();

        assertDoubleEquals(DoubleStream.of(values).reduce(1, (d1, d2) -> d1 * d2),
            Methods.prod(values),
            1e-6,
            context,
            r -> "Methods.prod(double[]) did not return the correct value");
    }

    @ParameterizedTest
    @ArgumentsSource(TestUtils.SeriesProvider_5.class)
    public void testClassImpl(double[] values) throws Throwable {
        ConstructorLink constructorLink = assertCallNotNull(Links.PROD_CONSTRUCTOR_LINK::get, emptyContext(),
            r -> "Could not find no-args constructor for h08.implementations.Prod");
        Object instance = callObject(constructorLink::invoke, emptyContext(),
            r -> "An exception occurred while invoking constructor of h08.implementations.Prod");
        MethodLink methodLink = assertCallNotNull(Links.PROD_APPLY_LINK::get, emptyContext(),
            r -> "Could not find method apply(double[]) in class h08.implementations.Prod");
        Context context = contextBuilder()
            .add("apply argument 1", values)
            .build();

        assertDoubleEquals(DoubleStream.of(values).reduce(1, (d1, d2) -> d1 * d2),
            methodLink.invoke(instance, (Object) values),
            1e-6,
            context,
            r -> "Prod.apply(double[]) did not return the correct value");
    }

    @ParameterizedTest
    @ArgumentsSource(TestUtils.SeriesProvider_5.class)
    public void testLambdaImpl(double[] values) throws Throwable {
        MethodLink methodLink = assertCallNotNull(Links.MY_DOUBLE_ARRAY_FUNCTION_APPLY_LINK::get, emptyContext(),
            r -> "Could not find method apply(double[]) in h08.functions.MyDoubleArrayFunction");
        Object lambdaInstance = LambdaFactory.prod();
        Context context = contextBuilder()
            .add("prod argument 1", values)
            .build();

        assertDoubleEquals(DoubleStream.of(values).reduce(1, (d1, d2) -> d1 * d2),
            methodLink.invoke(lambdaInstance, (Object) values),
            1e-6,
            context,
            r -> "The apply-function of the returned lambda did not return the correct value");
    }

    @Test
    public void testVA() {
        CtType<?> ctType = SpoonUtils.getType(LambdaFactory.class.getName());
        CtMethod<?> ctMethod = ctType.getMethods()
            .stream()
            .filter(method -> method.getSimpleName().equals("prod") && method.getParameters().isEmpty())
            .findAny()
            .orElseThrow();
        CtLambda<?> lambda = assertNotNull(ctMethod.getBody()
                .filterChildren(ctElement -> ctElement instanceof CtLambda<?>)
                .first(),
            emptyContext(),
            r -> "No lambdas found in Lambdas.prod()");

        assertLambdaMatchesRegex("^\\( ?double ?\\[ ?] [\\w$]+ ?\\) ?-> ?\\{.*}$",
            lambda.toString().replaceAll("\\s+", " ").trim(),
            emptyContext(),
            r -> "The lambda expression does not match the regular expression");
    }
}
