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
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.contextBuilder;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions3.assertCorrectInterfaces;

@TestForSubmission
@SuppressWarnings("NewClassNamingConvention")
public class H8_4 {
    private final TypeLink strVarFnLink = Links.classLink("h08.interfaces.MyStringVariadicFunction");

    private final String[][] testCases = {
        {"Light", "Amplification", "by", "Stimulated", "Emission", "of", "Radiation"},
        {"Light"},
        {""},
        {},
        {"a", "b", "c", "d"},
    };

    private void assertFunctionality(Function<String[], String> oracle, silly<String[], Object> fn, Context.Builder<?> b) {
        for (var input : testCases) {
            var expected = oracle.apply(input);
            var actual = fn.apply(input);
            assertEquals(
                expected,
                actual,
                b
                    .add("input", input)
                    .add("expected output", expected)
                    .build(),
                r -> "Returned value was incorrect."
            );
        }
    }

    private void assertFunctionality(Function<String[], String> oracle, silly<String[], Object> fn) {
        assertFunctionality(oracle, fn, contextBuilder());
    }

    private final String[] closureArgs = {" ", "a", "testtest 12234 baum", ""};

    private void assertFunctionality(BiFunction<String, String[], String> oracle, silly<String, silly<String[], Object>> fn) {
        for (String arg : closureArgs)
            assertFunctionality(x -> oracle.apply(arg, x), fn.apply(arg), contextBuilder().add("closure argument", arg));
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
        private final Function<String[], String> oracle = (String[] words) -> {
            StringBuilder sb = new StringBuilder();
            for (String word : words) {
                if (word.isEmpty()) continue;
                char c = word.charAt(0);
                if (c >= 'A' && c <= 'Z') sb.append(c);
            }
            return sb.toString();
        };

        @Test
        void testClass() {
            final var classLink = Links.classLink("h08.implementations.classes.Acronym");
            assertCorrectInterfaces(classLink, strVarFnLink);
            var applyLink = Links.methodLink(classLink, "apply", String.class, String[].class);
            var constructor = Links.constructorLink(classLink);
            assertFunctionality(oracle, x -> applyLink.invoke(constructor.invoke(), (Object) x));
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
            assertFunctionality(oracle, x -> lMth.invoke(lambda, (Object) x));
        }

        @Test
        void testMethod() {
            assertFunctionality(oracle, Methods::acronym);
        }

        @Test
        void testRef() {
            assertRef("acronym");
        }

        @Test
        void requirements() {
            assertLambdaIsLong("acronym");
        }
    }

    @Nested
    class _3 {
        private final Function<String[], String> oracle = x -> String.join(" ", x);

        @Test
        void testClass() {
            final var classLink = Links.classLink("h08.implementations.classes.JoinWithSpaces");
            assertCorrectInterfaces(classLink, strVarFnLink);
            var applyLink = Links.methodLink(classLink, "apply", String.class, String[].class);
            var constructor = Links.constructorLink(classLink);
            assertFunctionality(oracle, x -> applyLink.invoke(constructor.invoke(), (Object) x));
        }

        @Test
        void testMethod() {
            assertFunctionality(oracle, Methods::joinWithSpaces);
        }

        @Test
        void testRef() {
            assertRef("joinWithSpaces");
        }
    }

    @Nested
    class _4 {
        private final BiFunction<String, String[], String> oracle = String::join;

        @Test
        void testAnon() {
            var mth = Links.mthFromAnonFactory("join", String.class);
            // compiler should assert everything else such as the anonymous class implementing the interface
            assertEquals(strVarFnLink.reflection(), mth.getReturnType(), emptyContext(), r -> "Incorrect return type.");

            var anon = Links.getRetClass(mth);
            var strArrTypeRef = anon.getFactory().Class().get(String[].class).getReference();
            var anonMth = anon.getAnonymousClass().getMethod("apply", strArrTypeRef).getReference().getActualMethod();
            anonMth.setAccessible(true);
            assertFunctionality(oracle, a -> x -> anonMth.invoke(AnonymousClassFactory.join(a), (Object) x));
        }

        @Test
        void testLambda() throws NoSuchMethodException {
            var mth = Links.mthFromLambdaFactory("join", String.class);
            var actualFnClass = strVarFnLink.reflection();

            assertEquals(actualFnClass, mth.getReturnType(), emptyContext(), r -> "Return type is incorrect.");

            var lMth = actualFnClass.getMethod("apply", String[].class);
            assertFunctionality(oracle, a -> x -> lMth.invoke(LambdaFactory.join(a), (Object) x));
        }

        @Test
        void requirements() {
            assertLambdaIsLong("join", String.class);
        }
    }
}
