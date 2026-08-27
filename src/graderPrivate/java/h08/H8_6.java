package h08;

import h08.implementations.LambdaFactory;
import h08.implementations.MethodReferences;
import h08.implementations.Methods;
import h08.nodesSimple.Node;
import h08.nodesSimple.UnaryNode;
import h08.nodesSimple.VariadicNode;
import kotlin.Pair;
import kotlin.Triple;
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
@SuppressWarnings("NewClassNamingConvention")
public class H8_6 {
    @Nested
    class _1 {
        private final TypeLink acronymLink = Links.classLink("h08.implementations.classes.Acronym");

        @Test
        void testAcronym() {
            // given
            try (
                final var acrMock = mockConstruction(acronymLink.reflection());
                final var mthMock = mockStatic(Methods.class, Answers.CALLS_REAL_METHODS);
                final var lambdaMock = mockStatic(LambdaFactory.class, Answers.CALLS_REAL_METHODS);
                final var refMock = mockStatic(MethodReferences.class, Answers.CALLS_REAL_METHODS)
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
            final String[][] testCases = {
                {"Light Amplification by Stimulated Emission of Radiation", "# LASER: Light Amplification by Stimulated Emission of Radiation"},
                {"abc", "# : abc"},
                {"a b c", "# : a b c"},
                {"a Bc cc", "# B: a Bc cc"},
                {"", "# : "},
            };

            for (String[] tuple : testCases) {
                final var nodes = Arrays.stream(tuple[0].split(" ")).map(s -> (Node) () -> s).toArray(Node[]::new);
                final var actual = PaperFormatter.formatTitle(nodes).evaluate();
                assertEquals(tuple[1], actual, emptyContext(), r -> "");
            }
        }
    }

    @Nested
    class _2 {
        private final TypeLink italicLink = Links.classLink("h08.implementations.classes.Italic");

        private Object getVarOps(Node node) {
            return Links
                .classLink("h08.nodesSimple.VariadicNode")
                .getField(Matcher.of(x -> x.name().equals("operands")))
                .get(node);
        }

        private Object getUnFn(Node node) {
            return Links
                .classLink("h08.nodesSimple.UnaryNode")
                .getField(Matcher.of(x -> x.name().equals("function")))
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

        private final String[][][] testcases = {
            {
                {"Light", "Amplification", "by", "Stimulated", "Emission", "of", "Radiation"},
                {"Charles H. Townes", "Charles Townes", "Arthur L. Schawlow"},
                {"The laser was invented around 1960 by Charles H. Townes and Arthur L. Schawlow.", "The laser was the first device to produce coherent electromagnetic waves."},
            },
            {
                {},
                {},
                {},
            },
            {
                {"a", "b", "c"},
                {"me"},
                {"lorem", "ipsum", "dolor", "sit", "amet"},
            },
            {
                {"a", "B", "c"},
                {"me"},
                {"lorem", "ipsum", "dolor", "sit", "amet"},
            },
        };

        private Node[] convArr(String[] strings) {
            return Arrays.stream(strings).map(s -> (Node) () -> s).toArray(Node[]::new);
        }

        private String paper(String[][] input) {
            var result = new StringBuilder();
            var heading = input[0];
            var authors = input[1];
            var sections = input[2];
            // heading
            result.append("# ");
            // taken from solution
            for (String word : heading) {
                if (word.isEmpty()) continue;
                char c = word.charAt(0);
                if (c >= 'A' && c <= 'Z') result.append(c);
            }
            result.append(":");
            if (heading.length == 0) result.append(" ");
            for (String word : heading) {
                result.append(" ");
                result.append(word);
            }
            result.append("\n\n");
            // authors
            result.append("*");
            result.append(String.join(", ", authors));
            result.append("*");
            result.append("\n\n");
            // sections
            for (var section : sections) {
                result.append("## Section\n");
                result.append(section);
                result.append("\n\n");
            }
            // drop final newlines
            result.setLength(result.length() - 2);
            return result.toString();
        }

        // [title, authors, sections], output
        private Pair<Node[][], Node> invoke() {
            var title = convArr(testcases[0][0]);
            var authors = convArr(testcases[0][1]);
            var sections = convArr(testcases[0][2]);
            var node = PaperFormatter.formatPaper(
                title,
                authors,
                sections
            );
            return new Pair<>(new Node[][]{title, authors, sections}, node);
        }

        // [title, authors, sections], output, eval output
        private Triple<Node[][], Node, String> evaluate() {
            var tuple = invoke();
            var node = tuple.component2();
            return new Triple<>(tuple.component1(), node, node.evaluate());
        }

        @Test
        void testTitle() {
            try (final var fMock = mockStatic(PaperFormatter.class, Answers.CALLS_REAL_METHODS)) {
                evaluate();
                fMock.verify(() -> PaperFormatter.formatTitle(any()), times(1));
            }
        }

        @Test
        void testAuthors() {
            // given
            try (final var iMock = mockConstruction(italicLink.reflection())) {
                // Set<Object> mocks = new HashSet<>();
                // when
                var tuple = invoke();

                // then
                // find the italic node, must be exactly one (our tests don't contain one)
                var nodes = gatherNodes(tuple.component2());
                var mocks = iMock.constructed();
                var italNodes = nodes.stream()
                    .filter(UnaryNode.class::isInstance)
                    .map(UnaryNode.class::cast)
                    .filter(n -> mocks.contains(getUnFn(n)))
                    .toList();
                assertEquals(1, italNodes.size(), emptyContext(), r -> "Returned tree contains not exactly one node referencing " + italicLink.name() + " objects.");
                var italNode = italNodes.getFirst();
                // check whether italic subtree contains a node referencing authors
                var authors = tuple.component1()[1];
                var authorNodes = gatherNodes(italNode).stream()
                    .filter(VariadicNode.class::isInstance)
                    .map(VariadicNode.class::cast)
                    .filter(n -> getVarOps(n) == authors)
                    .toList();
                assertEquals(1, authorNodes.size(), emptyContext(), r -> italicLink.name() + " subtree does not reference authors exactly once.");
                // assume that these checks are enough, the final test checks the entire string
            }
        }

        @Test
        void testText() {
            final var sectionHead = "## Section";

            var tuple = evaluate();
            var res = tuple.component3();
            var lines = res.lines().toList();
            var iter = lines.iterator();
            boolean foundSectionStart = false;
            while (iter.hasNext()) {
                var s = iter.next();
                if (s.equals(sectionHead)) {
                    foundSectionStart = true;
                    break;
                }
            }
            assertTrue(foundSectionStart, emptyContext(), r -> "No section headers found");
            assertTrue(iter.hasNext(), emptyContext(), r -> "No text following first header");
            // this doesn't work for more test cases
            var sections = testcases[0][2];
            int indexInSec = 0;
            while (iter.hasNext()) {
                // text
                var s = iter.next();
                assertEquals(sections[indexInSec++], s, emptyContext(), r -> "Section text is incorrect.");
                if (iter.hasNext()) {
                    // now, empty line
                    s = iter.next();
                    assertEquals("", s, emptyContext(), r -> "Empty line is missing between sections.");
                    s = iter.next();
                    assertEquals(sectionHead, s, emptyContext(), r -> "Section head is incorrect.");
                }
            }
            // final check
            assertEquals(sections.length, indexInSec, emptyContext(), r -> "Not all sections appeared in the final text");
        }

        @Test
        void testCombination() {
            var actual = evaluate().component3();
            var expected = paper(testcases[0]);
            assertEquals(expected, actual, emptyContext(), r -> "Node evaluated to incorrect string.");
        }
    }
}
