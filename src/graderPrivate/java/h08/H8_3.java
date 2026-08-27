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

import static h08.TestUtils.assertLambdaIsLong;
import static h08.TestUtils.assertRef;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.emptyContext;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions3.assertCorrectInterfaces;

@TestForSubmission
@SuppressWarnings("NewClassNamingConvention")
public class H8_3 {
    private final TypeLink strBiFnLink = Links.classLink("h08.interfaces.MyStringBiFunction");

    final String[][] testCases = {
        {"a", "b"},
        {"b", "a"},
        {"# a", "# a"},
        {"**a**", "a# a"},
        {"# a", "baum"},
        {"# a", "76"},
        {"# a", ""},
        {"", "a"},
        {"", ""},
    };

    private void assertFunctionality(BiFunction<String, String, String> oracle, silly<String, silly<String, Object>> fn, Context.Builder<?> b) {
        for (String[] tuple : testCases) {
            var expected = oracle.apply(tuple[0], tuple[1]);
            var actual = fn.apply(tuple[0]).apply(tuple[1]);
            assertEquals(
                expected,
                actual,
                b
                    .add("input 1", tuple[0])
                    .add("input 2", tuple[1])
                    .add("expected output", expected)
                    .build(),
                r -> "Returned value was incorrect."
            );
        }
    }

    // bifunctions are just a comfort feature
    private void assertFunctionality(BiFunction<String, String, String> oracle, BiFunction<String, String, Object> fn) {
        assertFunctionality(oracle, x -> y -> fn.apply(x, y));
    }

    // context boo
    private void assertFunctionality(BiFunction<String, String, String> oracle, silly<String, silly<String, Object>> fn) {
        assertFunctionality(oracle, fn, contextBuilder());
    }

    // closure arg infra
    final String[] closureArgs = {"OLD", "b", "123", "", "ba um"};

    private void assertFunctionality(Function<String, BiFunction<String, String, String>> oracle, silly<String, silly<String, silly<String, Object>>> fn) {
        for (String arg : closureArgs)
            assertFunctionality(oracle.apply(arg), fn.apply(arg), contextBuilder().add("closure argument", arg));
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
        final private BiFunction<String, String, String> oracle = (x, y) -> x + y;

        @Test
        void testClass() {
            final var classLink = Links.classLink("h08.implementations.classes.Concat");
            assertCorrectInterfaces(classLink, strBiFnLink);
            var applyLink = Links.methodLink(classLink, "apply", String.class, String.class, String.class);
            var constructor = Links.constructorLink(classLink);
            assertFunctionality(oracle, x -> y -> applyLink.invoke(constructor.invoke(), x, y));
        }

        @Test
        void testMethod() {
            assertFunctionality(oracle, Methods::concat);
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
            assertFunctionality(oracle, x -> y -> anonMth.invoke(instance, x, y));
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
            assertFunctionality(oracle, x -> y -> lMth.invoke(lambda, x, y));
        }

        @Test
        void testRef() {
            assertRef("concat");
        }

        @Test
        void requirements() {
            assertLambdaIsLong("concat");
        }
    }

    @Nested
    class _3 {
        final private BiFunction<String, String, String> oracle = (x, y) -> x.replace("OLD", y);

        @Test
        void testClass() {
            final var classLink = Links.classLink("h08.implementations.classes.ReplaceOLD");
            assertCorrectInterfaces(classLink, strBiFnLink);
            var applyLink = Links.methodLink(classLink, "apply", String.class, String.class, String.class);
            var constructor = Links.constructorLink(classLink);
            assertFunctionality(oracle, x -> y -> applyLink.invoke(constructor.invoke(), x, y));
        }

        @Test
        void testMethod() {
            assertFunctionality(oracle, Methods::replaceOLD);
        }

        @Test
        void testRef() {
            assertRef("replaceOLD");
        }
    }

    @Nested
    class _4 {
        final private Function<String, BiFunction<String, String, String>> oracle = a -> (x, y) -> x.replace(a, y);

        @Test
        void testAnon() {
            var mth = Links.mthFromAnonFactory("replace", String.class);
            // compiler should assert everything else such as the anonymous class implementing the interface
            assertEquals(strBiFnLink.reflection(), mth.getReturnType(), emptyContext(), r -> "Incorrect return type.");

            var anon = Links.getRetClass(mth);
            var strTypeRef = anon.getFactory().Class().get(String.class).getReference();
            var anonMth = anon.getAnonymousClass().getMethod("apply", strTypeRef, strTypeRef).getReference().getActualMethod();
            anonMth.setAccessible(true);
            assertFunctionality(oracle, a -> x -> y -> anonMth.invoke(AnonymousClassFactory.replace(a), x, y));
        }

        @Test
        void testLambda() throws NoSuchMethodException {
            var mth = Links.mthFromLambdaFactory("replace", String.class);
            var actualFnClass = strBiFnLink.reflection();

            assertEquals(actualFnClass, mth.getReturnType(), emptyContext(), r -> "Return type is incorrect.");

            var lMth = actualFnClass.getMethod("apply", String.class, String.class);
            assertFunctionality(oracle, a -> x -> y -> lMth.invoke(LambdaFactory.replace(a), x, y));
        }

        @Test
        void requirements() {
            assertLambdaIsLong("replace", String.class);
        }
    }
}
