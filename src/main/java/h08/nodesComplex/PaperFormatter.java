package h08.nodesComplex;

import h08.implementations.*;
import h08.implementations.classes.*;
import h08.nodesSimple.*;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;

public final class PaperFormatter {

    @DoNotTouch
    private PaperFormatter() {
        // do not instantiate helper class
        throw new UnsupportedOperationException("do not instantiate helper class");
    }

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
            new JoinWithSpaces(),
            acronym,
            () -> ": ",
            titleString
        );

        return new UnaryNode(MethodReferences.heading(), fullTitle);
    }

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
                LambdaFactory.join("\n# Section\n"),
                sections
            );

        return new VariadicNode(
            LambdaFactory.join("\n\n"),
            titleLine,
            authorSection,
            sectionsText
        );
    }
}
