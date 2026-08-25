package h08;

import h08.implementations.LambdaFactory;
import h08.implementations.MethodReferences;
import h08.implementations.Methods;
import h08.nodesSimple.Node;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.Answers;
import org.mockito.Mockito;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.match.Matcher;
import org.tudalgo.algoutils.tutor.general.reflections.TypeLink;

import java.lang.reflect.Field;
import java.util.*;

import static org.mockito.Mockito.*;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

@TestForSubmission
public class H8_6 {
    @Nested
    class _1 {
        private final TypeLink strVarFnLink = Links.classLink("h08.interfaces.MyStringVariadicFunction");
        private final TypeLink acronymLink = Links.classLink("h08.implementations.classes.Acronym");

        private Object getField(Node node, String name) {
            return Links
                .classLink("h08.nodesSimple.VariadicNode")
                .getField(Matcher.of(x -> x.name().equals(name)))
                .get(node);
        }

        // recursively gather all nodes that are referenced by this node
        private List<Node> gatherNodes(Node node) {
            var x = node.getClass().getDeclaredFields();
            var fields = Arrays.stream(x).filter(f ->
                    f.getType().equals(Node.class) || f.getType().equals(Node[].class))
                .toList();
            var result = new ArrayList<>(List.of(node));
            for (Field f : fields) {
                f.setAccessible(true);
                try {
                    if (f.getType().equals(Node.class)) {
                        var n = (Node) f.get(node);
                        result.addAll(gatherNodes(n));
                    } else {
                        var nodes = (Node[]) f.get(node);
                        for (Node n : nodes)
                            result.addAll(gatherNodes(n));
                    }
                } catch (IllegalAccessException e) {
                    fail(e, emptyContext(), r -> "how did we get here?");
                }
            }
            return result;
        }

        @Test
        void testAcronym() {
            // given
            try (
                final var acrMock = mockConstruction(acronymLink.reflection());
                final var mthMock = mockStatic(Methods.class, Answers.CALLS_REAL_METHODS);
                final var lambdaMock = mockStatic(LambdaFactory.class, Answers.CALLS_REAL_METHODS);
                final var refMock = mockStatic(MethodReferences.class, Answers.CALLS_REAL_METHODS);
            ) {
                List<InvocationOnMock> invocations = new ArrayList<>();
                Answer<?> recordInvocation = factoryInvocation -> {
                    var ret = factoryInvocation.callRealMethod();
                    return mock(ret, withSettings().defaultAnswer(lambdaInvocation -> {
                        invocations.add(lambdaInvocation);
                        return lambdaInvocation.callRealMethod();
                    }));
                };
                mthMock.when(() -> Methods.acronym(Mockito.any())).thenAnswer(recordInvocation);
                lambdaMock.when(LambdaFactory::acronym).thenAnswer(recordInvocation);
                refMock.when(MethodReferences::acronym).thenAnswer(recordInvocation);
                var node = mock(Node.class);
                when(node.evaluate()).thenReturn("test");

                // when
                var input = new Node[]{node};
                var res = PaperFormatter.formatTitle(input);
                res.evaluate(); // don't care

                // then
                invocations.addAll(acrMock.constructed().stream().map(Mockito::mockingDetails).flatMap(details -> details.getInvocations().stream()).toList());
                assertEquals(1, invocations.size(), emptyContext(), r -> "An acronym was constructed more than once");
                var invocation = invocations.getFirst();
                assertArrayEquals(
                    Arrays.stream(input).map(Node::evaluate).toArray(String[]::new),
                    invocation.getArgument(0),
                    emptyContext(),
                    r -> "Acronym was not called with correct input."
                );
            }
        }

        @Test
        void test() {
            // TODO: more test cases
            final String[][] testCases = {
                {"Light Amplification by Stimulated Emission of Radiation", "# LASER: Light Amplification by Stimulated Emission of Radiation"}
            };

            for (String[] tuple: testCases) {
                final var nodes = Arrays.stream(tuple[0].split(" ")).map(s -> (Node) () -> s).toArray(Node[]::new);
                final var actual = PaperFormatter.formatTitle(nodes).evaluate();
                assertEquals(tuple[1], actual, emptyContext(), r -> "");
            }
        }
    }

    @Nested
    class _2 {
        @Test
        void test() {
            fail(emptyContext(), r -> "TODO");
        }
    }
}
