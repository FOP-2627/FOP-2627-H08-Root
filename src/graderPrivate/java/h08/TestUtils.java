package h08;

import org.intellij.lang.annotations.Language;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import org.tudalgo.algoutils.tutor.general.assertions.Assertions2;
import org.tudalgo.algoutils.tutor.general.assertions.Context;
import org.tudalgo.algoutils.tutor.general.assertions.PreCommentSupplier;
import org.tudalgo.algoutils.tutor.general.assertions.ResultOfObject;
import org.tudalgo.algoutils.tutor.general.assertions.expected.ExpectedObject;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;

public class TestUtils {

    public static void assertDoubleEquals(double expected,
                                          double actual,
                                          double epsilon,
                                          Context context,
                                          PreCommentSupplier<ResultOfObject<Double>> preCommentSupplier) {
        Assertions2.<Double>testOfObjectBuilder()
            .expected(ExpectedObject.of(expected, d -> d >= expected - epsilon && d <= expected + epsilon, Function.identity()))
            .build()
            .run(actual)
            .check(context, preCommentSupplier);
    }

    public static void assertLambdaMatchesRegex(@Language("regexp") String regex,
                                                String lambdaExpression,
                                                Context context,
                                                PreCommentSupplier<ResultOfObject<String>> preCommentSupplier) {
        Assertions2.<String>testOfObjectBuilder()
            .expected(ExpectedObject.of(regex,
                s -> s.matches(regex),
                s -> "<Lambda expression matching '%s'>".formatted(s.substring(1, s.length() - 1))))
            .build()
            .run(lambdaExpression)
            .check(context, preCommentSupplier);
    }

    public static boolean methodSignatureEquals(Method method, String methodName, Class<?>... parameterTypes) {
        return method.getName().equals(methodName) && Arrays.equals(method.getParameterTypes(), parameterTypes);
    }

    public static class CartesianProductProvider_5x5 implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext) {
            double[] values = new double[] {1.1, 2.2, 3.3, 4.4, 5.5};
            Stream.Builder<Arguments> builder = Stream.builder();
            for (double x : values) {
                for (double y : values) {
                    builder.add(Arguments.of(x, y));
                }
            }
            return builder.build();
        }
    }

    public static class SeriesProvider_5 implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext) {
            List<Double> values = List.of(1.1, 2.2, 3.3, 4.4, 5.5);
            Stream.Builder<Arguments> builder = Stream.builder();
            for (int i = 1; i <= 5; i++) {
                final int finalI = i;
                builder.add(Arguments.of((Object) values.stream().mapToDouble(d -> d * finalI).toArray()));
            }
            return builder.build();
        }
    }
}
