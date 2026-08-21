package h08;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.emptyContext;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.fail;

public class H8_5 {
    @Nested
    class _1 {
        @Test
        void test() {
            fail(emptyContext(), r -> "Something was thrown");
        }
    }

    @Nested
    class _2 {
        @Test
        void test() {
            fail(emptyContext(), r -> "Something was thrown");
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
