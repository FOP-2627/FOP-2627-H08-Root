package h08;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.match.MatchingUtils;
import org.tudalgo.algoutils.tutor.general.reflections.TypeLink;

import static h08.TestUtils.assertLambdaIsShort;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions3.assertCorrectInterfaces;

@TestForSubmission
@SuppressWarnings("NewClassNamingConvention")
public class H8_1 {
    private final TypeLink stringSuppLink = Links.classLink("h08.interfaces.MyStringSupplier");

    final String expected = "Hello World!";

    private void assertFunctionality(silly<Void, Object> fn) {
        Object actual = fn.apply(null);
        assertTrue(
            MatchingUtils.similarity(expected, (String) actual) > 0.8,
            emptyContext(),
            r -> "Returned string was not similar enough."
        );
    }

    @Nested
    class _1 {
        @Test
        void test() {
            // existence is enough
            Links.methodLink(stringSuppLink, "get", String.class);
        }
    }

    @Nested
    class _2 {
        @Test
        void testClass() {
            final var helloWorld = Links.classLink("h08.implementations.classes.HelloWorld");
            assertCorrectInterfaces(helloWorld, stringSuppLink);
            var helloMthLink = Links.methodLink(helloWorld, "get", String.class);
            var constructor = Links.constructorLink(helloWorld);
            assertFunctionality(v -> helloMthLink.invoke(constructor.invoke()));
        }

        @Test
        void testLambda() throws Throwable {
            var suppClass = stringSuppLink.reflection();
            var mth = Links.mthFromLambdaFactory("helloWorld");
            assertEquals(suppClass, mth.getReturnType(), emptyContext(), r -> "Return type is incorrect.");

            var invocationResult = mth.invoke(null);
            if (suppClass.isInstance(invocationResult))
                assertFunctionality(v -> suppClass.getMethod("get").invoke(invocationResult));
            else fail(emptyContext(), r -> "Returned object was not of type " + stringSuppLink.name());
        }

        @Test
        void requirements() {
            assertLambdaIsShort("helloWorld");
        }
    }
}
