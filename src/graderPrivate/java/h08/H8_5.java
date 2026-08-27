package h08;

import h08.nodesSimple.BinaryNode;
import h08.nodesSimple.Node;
import h08.nodesSimple.UnaryNode;
import h08.nodesSimple.VariadicNode;
import kotlin.Triple;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.invocation.Invocation;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.match.Matcher;
import org.tudalgo.algoutils.tutor.general.reflections.TypeLink;

import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static org.mockito.Mockito.*;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

@TestForSubmission
@SuppressWarnings("NewClassNamingConvention")
public class H8_5 {
    private final TypeLink strFnLink = Links.classLink("h08.interfaces.MyStringFunction");

    private Node mockNode(String returnValue) {
        final var node = mock(Node.class);
        when(node.evaluate()).thenReturn(returnValue);
        return node;
    }

    private <T extends Node> T constructNode(Class<T> nodeClass, Class<?> expected1stArg, Object... args) {
        final var constructors = nodeClass.getConstructors();
        if (constructors.length != 1)
            fail(contextBuilder().add("constructors", constructors).build(), r -> "Constructors have been altered. This may break tests.");
        final var constructor = constructors[0];
        final Class<?> fnParamClass = constructor.getParameterTypes()[0];
        assertEquals(expected1stArg, fnParamClass, emptyContext(), r -> "Parameter class was not adjusted properly.");
        try {
            return nodeClass.cast(constructor.newInstance(args));
        } catch (InvocationTargetException | InstantiationException | IllegalAccessException e) {
            return fail(e, emptyContext(), r -> "Something was thrown");
        }
    }

    private void assertSingleCalls(Object fn, Node[] nodes, Object... args) {
        for (Node node : nodes)
            verify(node, times(1)).evaluate();
        final long c = mockingDetails(fn)
            .getInvocations()
            .stream()
            .filter(i -> i.getMethod().getName().equals("apply") && assertArgs(i, args))
            .count();
        assertEquals(1L, c, emptyContext(), r -> "apply was not called exactly once with the correct arguments.");
    }

    // args of invocation[i] == args[i]
    private boolean assertArgs(Invocation invocation, Object[] args) {
        assertEquals(args.length, invocation.getArguments().length, emptyContext(), r -> "apply was called with a wrong number of arguments");
        for (int i = 0; i < args.length; ++i) {
            var arg = args[i];
            if (arg.getClass().isArray())
                assertArrayEquals((Object[]) arg, invocation.getArgument(i), emptyContext(), r -> "Argument to apply was incorrect.");
            else
                assertSame(arg, invocation.getArgument(i), emptyContext(), r -> "Argument to apply was incorrect.");
        }
        return true;
    }

    @Nested
    class _1 {
        @Test
        void test() {
            // this constructor call is needed to prevent constantly returning the literal
            //noinspection StringOperationCanBeSimplified
            final String input = new String("67");

            // given
            final var fnMock = mock(strFnLink.reflection(), withSettings().defaultAnswer(invocation -> invocation.getArguments()[0]));
            final var node = mockNode(input);
            final var unaryNode = constructNode(UnaryNode.class, strFnLink.reflection(), fnMock, node);

            // when
            final var result = unaryNode.evaluate();

            // then
            assertSame(input, result, emptyContext(), r -> "evaluate returned a wrong value.");
            assertSingleCalls(fnMock, new Node[]{node}, input);
        }
    }

    @Nested
    class _2 {
        private final TypeLink strBiFnLink = Links.classLink("h08.interfaces.MyStringBiFunction");

        private void test(String lhs, String rhs) {
            // given
            final var biFnMock = mock(strBiFnLink.reflection(), withSettings().defaultAnswer(invocation -> Arrays.stream(invocation.getArguments()).map(String.class::cast).collect(Collectors.joining())));
            final var lNode = mockNode(lhs);
            final var rNode = mockNode(rhs);
            final var binaryNode = constructNode(BinaryNode.class, strBiFnLink.reflection(), biFnMock, lNode, rNode);

            // when
            final var result = binaryNode.evaluate();

            // then
            final var expected = lhs + rhs;
            assertEquals(expected, result, emptyContext(), r -> "evaluate returned a wrong value.");
            assertSingleCalls(biFnMock, new Node[]{lNode, rNode}, lhs, rhs);
        }

        @Test
        void testSame() {
            var input = "67";
            test(input, input);
        }

        @Test
        void testDiff() {
            test("foo", "bar");
        }
    }

    @Nested
    class _3 {
        private final TypeLink strVarFnLink = Links.classLink("h08.interfaces.MyStringVariadicFunction");

        private final List<Function<String[], String>> fns = List.of(
            arr -> String.join("", arr),
            arr -> String.join("foobar", arr),
            arr -> "constant string"
        );

        private void test(String[] input) {
            for (var fn : fns) {
                // given
                final var varFnMock = mock(strVarFnLink.reflection(), withSettings().defaultAnswer(invocation -> fn.apply((String[]) invocation.getArguments()[0])));
                final Node[] nodes = Arrays.stream(input).map(H8_5.this::mockNode).toArray(Node[]::new);
                final var varNode = constructNode(VariadicNode.class, strVarFnLink.reflection(), varFnMock, nodes);

                // when
                final var result = varNode.evaluate();

                // then
                final var expected = fn.apply(input);
                assertEquals(expected, result, emptyContext(), r -> "evaluate returned a wrong value.");
                assertSingleCalls(varFnMock, nodes, (Object) input);
            }
        }

        @Test
        void testSame() {
            var input = "67";
            test(new String[]{input, input, input, input, input});
        }

        @Test
        void testDiff() {
            test(new String[]{"foo", "bar", "lorem", "ipsum", "67"});
        }
    }

    @Nested
    class _4 {
        private final String name = "forEachNode";

        // returns fn, input, output
        private Triple<Object, Node[], Node[]> invoke() {
            final var input = IntStream.range(0, 67).mapToObj(x -> mockNode("test" + x)).toArray(Node[]::new);
            final var fn = mock(strFnLink.reflection());
            try {
                final var methodOpt = Arrays.stream(Node.class.getMethods())
                    .filter(m -> m.getName().equals(name) && Arrays.equals(m.getParameterTypes(), new Class[]{strFnLink.reflection(), Node[].class}))
                    .findFirst();
                assertTrue(methodOpt.isPresent(), emptyContext(), r -> "forEachNode was not adjusted correctly.");
                //noinspection OptionalGetWithoutIsPresent // has been checked above
                final var output = (Node[]) methodOpt.get().invoke(null, fn, input);
                return new Triple<>(fn, input, output);
            } catch (InvocationTargetException | IllegalAccessException e) {
                return fail(e, emptyContext(), r -> "Something was thrown");
            }
        }

        private Object getField(Node node, String name) {
            return Links
                .classLink("h08.nodesSimple.UnaryNode")
                .getField(Matcher.of(x -> x.name().equals(name)))
                .get(node);
        }

        @Test
        void testLen() {
            final var tuple = invoke();
            assertEquals(tuple.component2().length, tuple.component3().length, emptyContext(), r -> "Returned array has incorrect length.");
        }

        @Test
        void testFn() {
            final var tuple = invoke();
            final var fn = tuple.component1();
            for (final Node node : tuple.component3())
                assertSame(fn, getField(node, "function"), emptyContext(), r -> "Returned array has incorrect length.");
        }

        @Test
        void testNodes() {
            final var tuple = invoke();
            final var input = tuple.component2();
            final var output = tuple.component3();
            for (int i = 0; i < input.length; ++i) {
                int finalI = i;
                assertSame(input[i], getField(output[i], "operand"), emptyContext(), r -> "Nodes were not equal at position " + finalI);
            }
        }
    }
}
