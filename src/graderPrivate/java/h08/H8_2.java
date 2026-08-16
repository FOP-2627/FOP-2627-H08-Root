package h08;

import h08.implementations.AnonymousClassFactory;
import h08.implementations.LambdaFactory;
import h08.implementations.Methods;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.reflections.TypeLink;

import java.util.function.Function;
import java.util.stream.Collectors;

import static h08.TestUtils.invokeWrapped;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions3.assertCorrectInterfaces;

@TestForSubmission
public class H8_2 {
    private final TypeLink stringFnLink = Links.classLink("h08.interfaces.MyStringFunction");

    private void assertFunctionality(String[][] input, Function<String, Object> fn) {
        for (String[] pair: input) {
            var expected = pair[1];
            var actual = fn.apply(pair[0]);
            assertEquals(
                expected,
                actual,
                contextBuilder()
                    .add("input", pair[0])
                    .add("expected output", pair[1])
                    .build(),
                r -> "Returned value was incorrect."
            );
        }
    }

    @Nested
    class _1 {
        @Test
        void test() {
            Links.methodLink(stringFnLink, "apply", String.class, String.class);
        }
    }

    @Nested
    class _2 {
        // TODO: add more test cases
        final private String[][] input = {
            {"a", "# a"},
            {"", "# "},
            {"# a", "## a"}
        };

        @Test
        void testClass() {
            final var classLink = Links.classLink("h08.implementations.classes.Heading");
            assertCorrectInterfaces(classLink, stringFnLink);
            var applyLink = Links.methodLink(classLink, "apply", String.class, String.class);
            var constructor = Links.constructorLink(classLink);
            assertFunctionality(input, x -> {
                try {
                    return applyLink.invoke(constructor.invoke(), x);
                } catch (Throwable e) {
                    throw new RuntimeException(e);
                }
            });
        }

        @Test
        void testMethod() {
            assertFunctionality(input, Methods::heading);
        }

        @Test
        void testAnon() {
            var mth = Links.mthFromAnonFactory("heading");
            // compiler should assert everything else such as the anonymous class implementing the interface
            assertEquals(stringFnLink.reflection(), mth.getReturnType(), emptyContext(), r -> "Incorrect return type.");

            var anon = Links.getRetClass(mth);
            var anonMth = anon.getAnonymousClass().getMethod("apply", anon.getFactory().Class().get(String.class).getReference()).getReference().getActualMethod();
            // we get class loader conflicts (?) otherwise
            anonMth.setAccessible(true);
            // if students delete the given method we can't really recover since anonymous classes don't have constructors and we want to obtain an object in a somewhat sensible way
            // so we link against the method stub
            Object instance = AnonymousClassFactory.heading();
            assertFunctionality(input, x -> invokeWrapped(instance, anonMth, x));
        }

        @Test
        void testLambda() throws NoSuchMethodException {
            var mth = Links.mthFromLambdaFactory("heading");
            var actualFnClass = stringFnLink.reflection();

            assertEquals(actualFnClass, mth.getReturnType(), emptyContext(), r -> "Return type is incorrect.");

            Object lambda = LambdaFactory.heading();
            // check should never fail but doesn't hurt
            if (!actualFnClass.isInstance(lambda))
                fail(emptyContext(), r -> "Returned object was not of type " + stringFnLink.name());

            var lMth = actualFnClass.getMethod("apply", String.class);
            assertFunctionality(input, x -> invokeWrapped(lambda, lMth, x));
        }

        @Test
        void testRef() {
            var mth = Links.mthFromMthRef("heading");
            var ref = Links.getRetRef(mth);
            // sheet is currently a bit unclear, assume the ref should be for Methods::heading
            var expected = "Methods::heading";
            var actual = ref.toString().chars().mapToObj(c -> (char) c).filter(c -> !Character.isWhitespace(c)).map(String::valueOf).collect(Collectors.joining());
            // cleaner implementation, but jagr is buggy
            // var actual = ref.getExecutable().getActualMethod();
            // var expected = Methods.class.getMethod("heading", String.class);
            assertEquals(expected, actual, emptyContext(), r -> "Referenced method was incorrect.");
        }

        @Test
        void requirements() {
            var mth = Links.mthFromLambdaFactory("heading");
            var lambda = Links.getReturnedLambda(mth);
            assertTrue(TestUtils.lambdaIsShort(lambda), emptyContext(), r -> "Lambda was not short.");
        }
    }

    @Nested
    class _3 {
        // TODO: add more test cases
        final String[][] input = {
            {"a", "**a**"},
            {"", "****"},
            {"# a", "**# a**"}
        };

        @Test
        void testClass() {
            final var classLink = Links.classLink("h08.implementations.classes.Bold");
            assertCorrectInterfaces(classLink, stringFnLink);
            var applyLink = Links.methodLink(classLink, "apply", String.class, String.class);
            var constructor = Links.constructorLink(classLink);
            assertFunctionality(input, x -> {
                try {
                    return applyLink.invoke(constructor.invoke(), x);
                } catch (Throwable e) {
                    throw new RuntimeException(e);
                }
            });
        }

        @Test
        void testMethod() {
            assertFunctionality(input, Methods::bold);
        }
    }

    @Nested
    class _4 {
        // TODO: add more test cases
        final String[][] input = {
            {"a", "*a*"},
            {"", "**"},
            {"# a", "*# a*"}
        };

        @Test
        void testClass() {
            final var classLink = Links.classLink("h08.implementations.classes.Italic");
            assertCorrectInterfaces(classLink, stringFnLink);
            var applyLink = Links.methodLink(classLink, "apply", String.class, String.class);
            var constructor = Links.constructorLink(classLink);
            assertFunctionality(input, x -> {
                try {
                    return applyLink.invoke(constructor.invoke(), x);
                } catch (Throwable e) {
                    throw new RuntimeException(e);
                }
            });
        }
    }
}
