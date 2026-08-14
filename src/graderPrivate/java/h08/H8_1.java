package h08;

import h08.implementations.LambdaFactory;
import h08.interfaces.MyStringSupplier;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.match.MatchingUtils;
import org.tudalgo.algoutils.tutor.general.reflections.BasicMethodLink;
import org.tudalgo.algoutils.tutor.general.reflections.TypeLink;
import spoon.reflect.code.CtLambda;
import spoon.reflect.code.CtReturn;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions3.assertCorrectInterfaces;

@TestForSubmission
public class H8_1 {
    private final TypeLink supp = Links.classLink("h08.interfaces.MyStringSupplier");

    @Nested
    class _1 {
        @Test
        void test() {
            // existence is enough
            Links.methodLink(supp, "get", String.class);
        }
    }

    @Nested
    class _2 {
        @Test
        void testClass() throws Throwable {
            final var helloWorld = Links.classLink("h08.implementations.classes.HelloWorld");
            assertCorrectInterfaces(helloWorld, supp);
            var helloMthLink = Links.methodLink(helloWorld, "get", String.class);
            var constructor = Links.constructorLink(helloWorld);
            var expected = "Hello World!";
            var actual = helloMthLink.invoke(constructor.invoke());
            assertTrue(MatchingUtils.similarity(expected, (String) actual) > 0.8, emptyContext(), r -> "Returned string was not similar enough.");
        }

        @Test
        void testLambda() throws Throwable {
            var mth = Links.mthFromLambdaFactory("helloWorld");
            assertEquals(supp.reflection(), mth.getReturnType(), emptyContext(), r -> "Return type is incorrect.");

            var invocationResult = mth.invoke(null);
            var dynamicSuppClass = supp.reflection();
            if (dynamicSuppClass.isInstance(invocationResult)) {
                var expected = "Hello World!";
                // get the functional interface method and then invoke is on the dynamically cast returned object
                var actual = dynamicSuppClass.getMethod("get").invoke(dynamicSuppClass.cast(invocationResult));
                assertTrue(MatchingUtils.similarity(expected, (String) actual) > 0.8, emptyContext(), r -> "Returned string was not similar enough.");
            } else {
                fail(emptyContext(), r -> "Returned object was not of type " + supp.name());
            }
        }

        @Test
        void requirements() throws Throwable {
            var mth = Links.mthFromLambdaFactory("helloWorld");
            var lambda = Links.getReturnedLambda(mth);
            assertTrue(TestUtils.lambdaIsShort(lambda), emptyContext(), r -> "Lambda was not short.");
        }
    }
}
