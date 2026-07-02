package h08.nodesComplex;

import h08.implementations.AnonymousClasses;
import h08.implementations.MethodReferences;
import h08.nodesSimple.BinaryNode;
import h08.nodesSimple.Node;
import h08.nodesSimple.UnaryNode;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

public final class Email {

    @DoNotTouch
    private Email() {
        // do not instantiate helper class
    }

    /**
     * Creates a formatter that produces a Markdown formatted email.
     * The tree structure processes an email title by making it a header.
     *
     * @param emailTitle the title of the email
     * @return a node that evaluates to the formatted email title
     */
    @StudentImplementationRequired("H8.6.1")
    public static Node formatEmailTitle(Node emailTitle) {
        return new UnaryNode(MethodReferences.heading(), emailTitle);
    }

    /**
     * Creates a formatter that produces a Markdown formatted subject with bold emphasis.
     * The tree structure processes a subject by making it bold.
     *
     * @param subject the email subject
     * @return a node that evaluates to the formatted subject
     */
    @StudentImplementationRequired("H8.6.2")
    public static Node formatEmailSubject(Node subject) {
        return new UnaryNode(MethodReferences.bold(), subject);
    }

    /**
     * Creates a complete formatter for an email with title, subject, and body.
     * Combines multiple string operations using a tree structure.
     *
     * @param titleNode the node for the email title
     * @param subjectNode the node for the email subject
     * @param bodyNode the node for the email body
     * @return a node that evaluates to the complete formatted email
     */
    @StudentImplementationRequired("H8.6.3")
    public static Node formatEmail(Node titleNode, Node subjectNode, Node bodyNode) {
        Node formattedTitle = formatEmailTitle(titleNode);
        Node formattedSubject = formatEmailSubject(subjectNode);
        Node combined = new BinaryNode(AnonymousClasses.concat(), formattedTitle, formattedSubject);
        return new BinaryNode(AnonymousClasses.concat(), combined, bodyNode);
    }
}
