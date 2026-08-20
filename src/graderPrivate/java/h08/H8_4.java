package h08;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.tudalgo.algoutils.tutor.general.reflections.TypeLink;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.assertTrue;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.emptyContext;

public class H8_4 {
        private final TypeLink strVarFnLink = Links.classLink("h08.interfaces.MyStringVariadicFunction");

    @Nested
    class _1 {
        @Test
        void test() {
            Links.methodLink(strVarFnLink, "apply", String.class, String[].class);
        }
    }

    @Nested
    class _2 {
        @Test
        void testClass() {
            throw new RuntimeException("TODO");
        }

        @Test
        void testLambda() {
            throw new RuntimeException("TODO");
        }

        @Test
        void testMethod() {
            throw new RuntimeException("TODO");
        }

        @Test
        void testRef() {
            throw new RuntimeException("TODO");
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
            throw new RuntimeException("TODO");
        }
    }

    @Nested
    class _4 {
        @Test
        void test() {
            throw new RuntimeException("TODO");
        }
    }
}
