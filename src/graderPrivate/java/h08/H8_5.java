package h08;

import h08.nodesSimple.Node;
import h08.nodesSimple.UnaryNode;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.reflections.TypeLink;

import java.lang.reflect.InvocationTargetException;

import static org.mockito.Mockito.*;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

@TestForSubmission
public class H8_5 {
    private final TypeLink strFnLink = Links.classLink("h08.interfaces.MyStringFunction");
    private final TypeLink unaryLink = Links.classLink("h08.nodesSimple.UnaryNode");

    @Nested
    class _1 {
        @Test
        void test() throws InvocationTargetException, InstantiationException, IllegalAccessException {
            // TODO: more test cases
            // this constructor call is needed to prevent constantly returning the literal
            //noinspection StringOperationCanBeSimplified
            final String input = new String("67");

            // set up mocks
            final var fnMock = mock(strFnLink.reflection(), withSettings().defaultAnswer(invocation -> invocation.getArguments()[0]));
            final var node = mock(Node.class);
            when(node.evaluate()).thenReturn(input);

            // construction
            var constructors = unaryLink.reflection().getConstructors();
            if (constructors.length != 1) fail(contextBuilder().add("constructors", constructors).build(), r -> "Constructors have been altered. This may break tests.");
            var constructor = constructors[0];
            Class<?> fnParamClass = constructor.getParameterTypes()[0];
            assertEquals(strFnLink.reflection(), fnParamClass, emptyContext(), r -> "Parameter class was not adjusted properly.");
            final var unaryNode = (UnaryNode) constructor.newInstance(fnMock, node);

            // assertions
            final var result = unaryNode.evaluate();
            assertSame(input, result, emptyContext(), r -> "Evaluation returned a wrong value.");
            verify(node, times(1)).evaluate();
            final long c = mockingDetails(fnMock)
                .getInvocations()
                .stream()
                .filter(i -> i.getMethod().getName().equals("apply") && i.getArgument(0) == input)
                .count();
            assertEquals(1L, c, emptyContext(), r -> "apply was not called exactly once with the correct argument.");
        }
    }

    @Nested
    class _2 {
        @Test
        void test() {
            fail(emptyContext(), r -> "TODO");
        }
    }

    @Nested
    class _3 {
        @Test
        void test() {
            fail(emptyContext(), r -> "TODO");
        }
    }

    @Nested
    class _4 {
        @Test
        void test() {
            fail(emptyContext(), r -> "TODO");
        }
    }
}
