package h08;

import h08.implementations.LambdaFactory;
import h08.implementations.Methods;
import kotlin.Pair;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.tudalgo.algoutils.tutor.general.reflections.TypeLink;

import java.util.List;
import java.util.function.Function;

import static h08.TestUtils.assertRef;
import static h08.TestUtils.invokeWrapped;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.contextBuilder;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions3.assertCorrectInterfaces;

public class H8_4 {
    private final TypeLink strVarFnLink = Links.classLink("h08.interfaces.MyStringVariadicFunction");

    private void assertFunctionality(List<Pair<String[], String>> input, Function<String[], Object> fn) {
        for (var pair: input) {
            var arg = pair.component1();
            var expected = pair.component2();
            var actual = fn.apply(arg);
            assertEquals(
                expected,
                actual,
                contextBuilder()
                    .add("input", arg)
                    .add("expected output", expected)
                    .build(),
                r -> "Returned value was incorrect."
            );
        }
    }

    @Nested
    class _1 {
        @Test
        void test() {
            Links.methodLink(strVarFnLink, "apply", String.class, String[].class);
        }
    }

    @Nested
    class _2 {
        // TODO: more test cases
        private final List<Pair<String[], String>> input = List.of(
            new Pair<>(new String[]{"Light", "Amplification", "by", "Stimulated", "Emission",
                "of", "Radiation"}, "LASER"),
            new Pair<>(new String[]{}, "")
        );

        @Test
        void testClass() {
            final var classLink = Links.classLink("h08.implementations.classes.Acronym");
            assertCorrectInterfaces(classLink, strVarFnLink);
            var applyLink = Links.methodLink(classLink, "apply", String.class, String[].class);
            var constructor = Links.constructorLink(classLink);
            assertFunctionality(input,x -> {
                try {
                    return applyLink.invoke(constructor.invoke(), (Object) x);
                } catch (Throwable e) {
                    return fail(e, emptyContext(), r -> "Something was thrown");
                }
            });
        }

        @Test
        void testLambda() throws NoSuchMethodException {
            var mth = Links.mthFromLambdaFactory("acronym");
            var actualFnClass = strVarFnLink.reflection();

            assertEquals(actualFnClass, mth.getReturnType(), emptyContext(), r -> "Return type is incorrect.");

            Object lambda = LambdaFactory.acronym();
            // check should never fail but doesn't hurt
            if (!actualFnClass.isInstance(lambda))
                fail(emptyContext(), r -> "Returned object was not of type " + strVarFnLink.name());

            var lMth = actualFnClass.getMethod("apply", String[].class);
            assertFunctionality(input, x -> invokeWrapped(lambda, lMth, (Object) x));
        }

        @Test
        void testMethod() {
            assertFunctionality(input, Methods::acronym);
        }

        @Test
        void testRef() {
            assertRef("acronym");
        }

        @Test
        void requirements() {
            var mth = Links.mthFromLambdaFactory("acronym");
            var lambda = Links.getReturnedLambda(mth);
            assertTrue(TestUtils.lambdaIsLong(lambda), emptyContext(), r -> "Lambda was not long.");
        }
    }

    @Nested
    class _3 {
        @Test
        void test() {
            fail(emptyContext(), r -> "Something was thrown");
        }
    }

    @Nested
    class _4 {
        @Test
        void test() {
            fail(emptyContext(), r -> "Something was thrown");
        }
    }
}
