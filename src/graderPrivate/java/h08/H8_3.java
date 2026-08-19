package h08;

import h08.implementations.AnonymousClassFactory;
import h08.implementations.LambdaFactory;
import h08.implementations.Methods;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.assertions.Context;
import org.tudalgo.algoutils.tutor.general.reflections.TypeLink;

import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;

import static h08.TestUtils.invokeWrapped;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.emptyContext;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions3.assertCorrectInterfaces;

@TestForSubmission
public class H8_3 {
    private final TypeLink strBiFnLink = Links.classLink("h08.interfaces.MyStringBiFunction");

    private void assertFunctionality(String[][] input, BiFunction<String, String, Object> fn) {
        assertFunctionality(input, contextBuilder(), fn);
    }

    private void assertFunctionality(String[][] input, Context.Builder<?> builder, BiFunction<String, String, Object> fn) {
        for (String[] tuple: input) {
            var expected = tuple[2];
            var actual = fn.apply(tuple[0], tuple[1]);
            assertEquals(
                expected,
                actual,
                builder
                    .add("input 1", tuple[0])
                    .add("input 2", tuple[1])
                    .add("expected output", tuple[2])
                    .build(),
                r -> "Returned value was incorrect."
            );
        }
    }

    @Nested
    class _1 {
        @Test
        void test() {
            Links.methodLink(strBiFnLink, "apply", String.class, String.class, String.class);
        }
    }

    @Nested
    class _2 {
        // TODO: add more test cases
        final private String[][] input = {
            {"a", "b", "ab"},
            {"b", "a", "ba"},
            {"# a", "# a", "# a# a"}
        };

        @Test
        void testClass() {
            final var classLink = Links.classLink("h08.implementations.classes.Concat");
            assertCorrectInterfaces(classLink, strBiFnLink);
            var applyLink = Links.methodLink(classLink, "apply", String.class, String.class, String.class);
            var constructor = Links.constructorLink(classLink);
            assertFunctionality(input, (x, y) -> {
                try {
                    return applyLink.invoke(constructor.invoke(), x, y);
                } catch (Throwable e) {
                    throw new RuntimeException(e);
                }
            });
        }

        @Test
        void testMethod() {
            assertFunctionality(input, Methods::concat);
        }

        @Test
        void testAnon() {
            var mth = Links.mthFromAnonFactory("concat");
            // compiler should assert everything else such as the anonymous class implementing the interface
            assertEquals(strBiFnLink.reflection(), mth.getReturnType(), emptyContext(), r -> "Incorrect return type.");

            var anon = Links.getRetClass(mth);
            var strTypeRef = anon.getFactory().Class().get(String.class).getReference();
            var anonMth = anon.getAnonymousClass().getMethod("apply", strTypeRef, strTypeRef).getReference().getActualMethod();
            // we get class loader conflicts (?) otherwise
            anonMth.setAccessible(true);
            // if students delete the given method we can't really recover since anonymous classes don't have constructors, and we want to obtain an object in a somewhat sensible way
            // so we link against the method stub
            Object instance = AnonymousClassFactory.concat();
            assertFunctionality(input, (x, y) -> invokeWrapped(instance, anonMth, x, y));
        }

        @Test
        void testLambda() throws NoSuchMethodException {
            var mth = Links.mthFromLambdaFactory("concat");
            var actualFnClass = strBiFnLink.reflection();

            assertEquals(actualFnClass, mth.getReturnType(), emptyContext(), r -> "Return type is incorrect.");

            Object lambda = LambdaFactory.concat();
            // check should never fail but doesn't hurt
            if (!actualFnClass.isInstance(lambda))
                fail(emptyContext(), r -> "Returned object was not of type " + strBiFnLink.name());

            var lMth = actualFnClass.getMethod("apply", String.class, String.class);
            assertFunctionality(input, (x, y) -> invokeWrapped(lambda, lMth, x, y));
        }

        @Test
        void testRef() {
            var mth = Links.mthFromMthRef("concat");
            var ref = Links.getRetRef(mth);
            var expected = "Methods::concat";
            var actual = ref.toString().chars().mapToObj(c -> (char) c).filter(c -> !Character.isWhitespace(c)).map(String::valueOf).collect(Collectors.joining());
            assertEquals(expected, actual, emptyContext(), r -> "Referenced method was incorrect.");
        }

        @Test
        void requirements() {
            var mth = Links.mthFromLambdaFactory("concat");
            var lambda = Links.getReturnedLambda(mth);
            assertTrue(TestUtils.lambdaIsLong(lambda), emptyContext(), r -> "Lambda was not long.");
        }
    }

    @Nested
    class _3 {
        // TODO: add more test cases
        final private String[][] input = {
            {"a", "b", "a"},
            {"OLD", "OLD", "OLD"},
            {"OLD", "a", "a"},
            {"OLDaOLD aOLDaOLD", "bbbb", "bbbbabbbb abbbbabbbb"},
        };

        @Test
        void testClass() {
            final var classLink = Links.classLink("h08.implementations.classes.ReplaceOLD");
            assertCorrectInterfaces(classLink, strBiFnLink);
            var applyLink = Links.methodLink(classLink, "apply", String.class, String.class, String.class);
            var constructor = Links.constructorLink(classLink);
            assertFunctionality(input, (x, y) -> {
                try {
                    return applyLink.invoke(constructor.invoke(), x, y);
                } catch (Throwable e) {
                    throw new RuntimeException(e);
                }
            });
        }

        @Test
        void testMethod() {
            assertFunctionality(input, Methods::replaceOLD);
        }

        @Test
        void testRef() {
            var mth = Links.mthFromMthRef("replaceOLD");
            var ref = Links.getRetRef(mth);
            var expected = "Methods::replaceOLD";
            var actual = ref.toString().chars().mapToObj(c -> (char) c).filter(c -> !Character.isWhitespace(c)).map(String::valueOf).collect(Collectors.joining());
            assertEquals(expected, actual, emptyContext(), r -> "Referenced method was incorrect.");
        }
    }

    @Nested
    class _4 {
        // TODO: add more test cases
        final private String[][] input = {
            // input 1, 2, output, closure arg
            {"a", "b", "a", "6832647642"},
            {"OLD", "OLD", "OLD", "OLD"},
            {"b", "a", "a", "b"},
            {"123a123 a12a123", "bbbb", "bbbbabbbb a12abbbb", "123"},
        };

        private void constructClosureAndAssert(Function<String, BiFunction<String, String, Object>> fn) {
            for (String[] tuple: input) {
                var arg = tuple[3];
                var closure = fn.apply(arg);
                var expected = tuple[2];
                var actual = closure.apply(tuple[0], tuple[1]);
                assertEquals(
                    expected,
                    actual,
                    contextBuilder()
                        .add("closure argument", tuple[3])
                        .add("input 1", tuple[0])
                        .add("input 2", tuple[1])
                        .add("expected output", tuple[2])
                        .build(),
                    r -> "Returned value was incorrect."
                );
            }
        }

        @Test
        void testAnon() {
            var mth = Links.mthFromAnonFactory("replace", String.class);
            // compiler should assert everything else such as the anonymous class implementing the interface
            assertEquals(strBiFnLink.reflection(), mth.getReturnType(), emptyContext(), r -> "Incorrect return type.");

            var anon = Links.getRetClass(mth);
            var strTypeRef = anon.getFactory().Class().get(String.class).getReference();
            var anonMth = anon.getAnonymousClass().getMethod("apply", strTypeRef, strTypeRef).getReference().getActualMethod();
            anonMth.setAccessible(true);
            constructClosureAndAssert(a -> (x, y) -> invokeWrapped(AnonymousClassFactory.replace(a), anonMth, x, y));
        }

        @Test
        void testLambda() throws NoSuchMethodException {
            var mth = Links.mthFromLambdaFactory("replace", String.class);
            var actualFnClass = strBiFnLink.reflection();

            assertEquals(actualFnClass, mth.getReturnType(), emptyContext(), r -> "Return type is incorrect.");

            var lMth = actualFnClass.getMethod("apply", String.class, String.class);
            constructClosureAndAssert(a -> {
                Object lambda = LambdaFactory.replace(a);
                // check should never fail but doesn't hurt
                if (!actualFnClass.isInstance(lambda))
                    fail(emptyContext(), r -> "Returned object was not of type " + strBiFnLink.name());
                return (x, y) -> invokeWrapped(lambda, lMth, x, y);
            });
        }

        @Test
        void requirements() {
            var mth = Links.mthFromLambdaFactory("replace", String.class);
            var lambda = Links.getReturnedLambda(mth);
            assertTrue(TestUtils.lambdaIsLong(lambda), emptyContext(), r -> "Lambda was not long.");
        }
    }
}
