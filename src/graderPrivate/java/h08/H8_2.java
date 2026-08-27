package h08;

import h08.implementations.AnonymousClassFactory;
import h08.implementations.LambdaFactory;
import h08.implementations.Methods;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.reflections.TypeLink;

import java.util.function.Function;

import static h08.TestUtils.assertLambdaIsShort;
import static h08.TestUtils.assertRef;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions3.assertCorrectInterfaces;

@TestForSubmission
@SuppressWarnings("NewClassNamingConvention")
public class H8_2 {
    private final TypeLink strFnLink = Links.classLink("h08.interfaces.MyStringFunction");

    final String[] testCases = {"a", "", "# a", "**", "****", "*A*", "*A**A***A**A**A*A*A*A*A", "**A**"};

    private void assertFunctionality(Function<String, String> oracle, silly<String, Object> fn) {
        for (String input : testCases) {
            var expected = oracle.apply(input);
            var actual = fn.apply(input);
            assertEquals(
                expected,
                actual,
                contextBuilder()
                    .add("input", input)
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
            Links.methodLink(strFnLink, "apply", String.class, String.class);
        }
    }

    @Nested
    class _2 {
        final Function<String, String> oracle = x -> (x.startsWith("#") ? "#" : "# ") + x;

        @Test
        void testClass() {
            final var classLink = Links.classLink("h08.implementations.classes.Heading");
            assertCorrectInterfaces(classLink, strFnLink);
            var applyLink = Links.methodLink(classLink, "apply", String.class, String.class);
            var constructor = Links.constructorLink(classLink);
            assertFunctionality(oracle, x -> applyLink.invoke(constructor.invoke(), x));
        }

        @Test
        void testMethod() {
            assertFunctionality(oracle, Methods::heading);
        }

        @Test
        void testAnon() {
            var mth = Links.mthFromAnonFactory("heading");
            // compiler should assert everything else such as the anonymous class implementing the interface
            assertEquals(strFnLink.reflection(), mth.getReturnType(), emptyContext(), r -> "Incorrect return type.");

            var anon = Links.getRetClass(mth);
            var anonMth = anon.getAnonymousClass().getMethod("apply", anon.getFactory().Class().get(String.class).getReference()).getReference().getActualMethod();
            // we get class loader conflicts (?) otherwise
            anonMth.setAccessible(true);
            // if students delete the given method we can't really recover since anonymous classes don't have constructors, and we want to obtain an object in a somewhat sensible way
            // so we link against the method stub
            Object instance = AnonymousClassFactory.heading();
            assertFunctionality(oracle, x -> anonMth.invoke(instance, x));
        }

        @Test
        void testLambda() throws NoSuchMethodException {
            var mth = Links.mthFromLambdaFactory("heading");
            var actualFnClass = strFnLink.reflection();

            assertEquals(actualFnClass, mth.getReturnType(), emptyContext(), r -> "Return type is incorrect.");

            Object lambda = LambdaFactory.heading();
            // check should never fail but doesn't hurt
            if (!actualFnClass.isInstance(lambda))
                fail(emptyContext(), r -> "Returned object was not of type " + strFnLink.name());

            var lMth = actualFnClass.getMethod("apply", String.class);
            assertFunctionality(oracle, x -> lMth.invoke(lambda, x));
        }

        @Test
        void testRef() {
            // cleaner implementation, but jagr is buggy
            // var actual = ref.getExecutable().getActualMethod();
            // var expected = Methods.class.getMethod("heading", String.class);
            assertRef("heading");
        }

        @Test
        void requirements() {
            assertLambdaIsShort("heading");
        }
    }

    @Nested
    class _3 {
        final Function<String, String> oracle = x -> "**" + x + "**";

        @Test
        void testClass() {
            final var classLink = Links.classLink("h08.implementations.classes.Bold");
            assertCorrectInterfaces(classLink, strFnLink);
            var applyLink = Links.methodLink(classLink, "apply", String.class, String.class);
            var constructor = Links.constructorLink(classLink);
            assertFunctionality(oracle, x -> applyLink.invoke(constructor.invoke(), x));
        }

        @Test
        void testMethod() {
            assertFunctionality(oracle, Methods::bold);
        }
    }

    @Nested
    class _4 {
        final Function<String, String> oracle = x -> "*" + x + "*";

        @Test
        void testClass() {
            final var classLink = Links.classLink("h08.implementations.classes.Italic");
            assertCorrectInterfaces(classLink, strFnLink);
            var applyLink = Links.methodLink(classLink, "apply", String.class, String.class);
            var constructor = Links.constructorLink(classLink);
            assertFunctionality(oracle, x -> applyLink.invoke(constructor.invoke(), x));
        }
    }
}
