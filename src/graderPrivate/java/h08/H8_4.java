package h08;

import h08.implementations.AnonymousClassFactory;
import h08.implementations.LambdaFactory;
import h08.implementations.Methods;
import kotlin.Pair;
import kotlin.Triple;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.reflections.TypeLink;

import java.util.List;
import java.util.function.Function;

import static h08.TestUtils.assertRef;
import static h08.TestUtils.invokeWrapped;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.contextBuilder;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions3.assertCorrectInterfaces;

@TestForSubmission
@SuppressWarnings("NewClassNamingConvention")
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
            new Pair<>(new String[]{"Light", "Amplification", "by", "Stimulated", "Emission", "of", "Radiation"}, "LASER"),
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
        // TODO: more test cases
        private final List<Pair<String[], String>> input = List.of(
            new Pair<>(new String[]{"Light", "Amplification", "by", "Stimulated", "Emission", "of", "Radiation"}, "Light Amplification by Stimulated Emission of Radiation"),
            new Pair<>(new String[]{}, "")
        );

        @Test
        void testClass() {
            final var classLink = Links.classLink("h08.implementations.classes.JoinWithSpaces");
            assertCorrectInterfaces(classLink, strVarFnLink);
            var applyLink = Links.methodLink(classLink, "apply", String.class, String[].class);
            var constructor = Links.constructorLink(classLink);
            assertFunctionality(input,x -> {
                try {
                    return applyLink.invoke(constructor.invoke(), (Object) x);
                } catch (Throwable e) {
                    throw new RuntimeException(e);
                }
            });
        }

        @Test
        void testMethod() {
            assertFunctionality(input, Methods::joinWithSpaces);
        }

        @Test
        void testRef() {
            assertRef("joinWithSpaces");
        }
    }

    @Nested
    class _4 {
        // TODO: more test cases
        private final List<Triple<String, String[], String>> input = List.of(
            new Triple<>(" ", new String[]{"Light", "Amplification", "by", "Stimulated", "Emission", "of", "Radiation"}, "Light Amplification by Stimulated Emission of Radiation"),
            new Triple<>("lorem ipsum", new String[]{}, "")
        );

        private void constructClosureAndAssert(Function<String, Function<String[], Object>> fn) {
            for (var tuple: input) {
                var arg = tuple.component1();
                var closure = fn.apply(arg);
                var callArg = tuple.component2();
                var expected = tuple.component3();
                var actual = closure.apply(callArg);
                assertEquals(
                    expected,
                    actual,
                    contextBuilder()
                        .add("closure argument", arg)
                        .add("input", callArg)
                        .add("expected output", expected)
                        .build(),
                    r -> "Returned value was incorrect."
                );
            }
        }

        @Test
        void testAnon() {
            var mth = Links.mthFromAnonFactory("join", String.class);
            // compiler should assert everything else such as the anonymous class implementing the interface
            assertEquals(strVarFnLink.reflection(), mth.getReturnType(), emptyContext(), r -> "Incorrect return type.");

            var anon = Links.getRetClass(mth);
            var strArrTypeRef = anon.getFactory().Class().get(String[].class).getReference();
            var anonMth = anon.getAnonymousClass().getMethod("apply", strArrTypeRef).getReference().getActualMethod();
            anonMth.setAccessible(true);
            constructClosureAndAssert(a ->x -> invokeWrapped(AnonymousClassFactory.join(a), anonMth, (Object) x));
        }

        @Test
        void testLambda() throws NoSuchMethodException {
            var mth = Links.mthFromLambdaFactory("join", String.class);
            var actualFnClass = strVarFnLink.reflection();

            assertEquals(actualFnClass, mth.getReturnType(), emptyContext(), r -> "Return type is incorrect.");

            var lMth = actualFnClass.getMethod("apply", String[].class);
            constructClosureAndAssert(a -> {
                Object lambda = LambdaFactory.join(a);
                // check should never fail but doesn't hurt
                if (!actualFnClass.isInstance(lambda))
                    fail(emptyContext(), r -> "Returned object was not of type " + strVarFnLink.name());
                return x -> invokeWrapped(lambda, lMth, (Object) x);
            });
        }

        @Test
        void requirements() {
            var mth = Links.mthFromLambdaFactory("join", String.class);
            var lambda = Links.getReturnedLambda(mth);
            assertTrue(TestUtils.lambdaIsLong(lambda), emptyContext(), r -> "Lambda was not long.");
        }
    }
}
