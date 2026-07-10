package h08;

import h08.implementations.LambdaFactory;
import h08.implementations.MethodReferences;
import h08.implementations.classes.Acronym;
import h08.implementations.classes.Italic;
import h08.implementations.classes.JoinWithSpaces;
import h08.nodesSimple.Node;
import h08.nodesSimple.UnaryNode;
import h08.nodesSimple.VariadicNode;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

public class PaperFormatter {

    @DoNotTouch
    private PaperFormatter() {
        // do not instantiate helper class
        throw new UnsupportedOperationException("do not instantiate helper class");
    }

    @StudentImplementationRequired("H8.7.1")
    public static Node formatTitle(
        Node[] title
    ) {
        Node acronym = new VariadicNode(
            new Acronym(),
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

    @StudentImplementationRequired("H8.7.2")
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
