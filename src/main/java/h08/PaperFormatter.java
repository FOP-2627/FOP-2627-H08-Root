package h08;

import h08.implementations.LambdaFactory;
import h08.implementations.MethodReferences;
import h08.implementations.Methods;
import h08.implementations.classes.Acronym;
import h08.implementations.classes.Italic;
import h08.implementations.classes.JoinWithSpaces;
import h08.nodesSimple.Node;
import h08.nodesSimple.UnaryNode;
import h08.nodesSimple.VariadicNode;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

public class PaperFormatter {

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    @DoNotTouch
    private PaperFormatter() {
        // do not instantiate helper class
        throw new UnsupportedOperationException("do not instantiate helper class");
    }

    /**
     * Formats the title nodes into a single paper title.
     * A title consists of a title case acronym and the full title separated by ": ".
     *
     * @param title the title words as nodes
     * @return a node evaluating to the formatted title
     */
    @StudentImplementationRequired("H8.6.1")
    public static Node formatTitle(
        Node[] title
    ) {
        Node acronym = new VariadicNode(
            new Acronym(),
            // Methods::acronym,
            title
        );
        Node titleString = new VariadicNode(
            new JoinWithSpaces(),
            title
        );
        Node fullTitle = new VariadicNode(
            LambdaFactory.join(""),
            acronym,
            () -> ": ",
            titleString
        );

        return new UnaryNode(MethodReferences.heading(), fullTitle);
    }

    /**
     * Formats a paper from title, author, and section nodes.
     * A title consists of a paper title ({@link PaperFormatter#formatTitle(Node[])}), followed by the authors in
     * italic, and the sections separated by two newlines.
     * Authors are separated by ", " and sections are preceded by "## Section\n".
     *
     * @param title    the title words as nodes
     * @param authors  the author names as nodes
     * @param sections the paper sections as nodes
     * @return a node evaluating to the formatted paper
     */
    @StudentImplementationRequired("H8.6.2")
    public static Node formatPaper(
        Node[] title,
        Node[] authors,
        Node[] sections
    ) {
        Node titleLine = formatTitle(title);

        Node authorSection =
            new UnaryNode(
                new Italic(),
                new VariadicNode(
                    LambdaFactory.join(", "),
                    authors
                )
            );

        Node sectionsText =
            new VariadicNode(
                LambdaFactory.join("\n\n"),
                Node.forEachNode(
                    section -> "## Section\n" + section,
                    sections
                )
            );

        return new VariadicNode(
            LambdaFactory.join("\n\n"),
            titleLine,
            authorSection,
            sectionsText
        );
    }
}
