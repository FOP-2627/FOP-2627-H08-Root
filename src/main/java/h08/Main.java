package h08;

import h08.functions.*;
import h08.implementations.*;
import h08.implementations.classes.*;
import h08.nodesSimple.*;
import h08.nodesComplex.*;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;
import org.tudalgo.algoutils.student.test.StudentTestUtils;

/**
 * Main entry point in executing the program.
 */
public class Main {

    /**
     * Main entry point in executing the program.
     *
     * @param args program arguments, currently ignored
     */
    public static void main(String[] args) {
        sanityChecks();
        StudentTestUtils.printTestResults();
    }

    /**
     * Test student's implementation
     */
    @StudentImplementationRequired("H8.8")
    public static void sanityChecks() {
        // test implementations of header transformation
        MyStringFunction headerMethods = Methods::heading;
        MyStringFunction headerClass = new Heading();
        MyStringFunction headerLambda = Lambdas.header();
        MyStringFunction headerAnonClass = AnonymousClasses.heading();

        String expected = "# Hello World";
        testStringEquals(expected, headerMethods.apply("Hello World"));
        testStringEquals(expected, headerClass.apply("Hello World"));
        testStringEquals(expected, headerLambda.apply("Hello World"));
        testStringEquals(expected, headerAnonClass.apply("Hello World"));

        // test implementation of email formatter
        Node titleNode = new UnaryNode(Lambdas.header(), new NullaryNode(Lambdas.hello()));
        String formattedTitle = titleNode.evaluate();
        System.out.println("Formatted Email Title: " + formattedTitle);
        testStringEquals("# Hello World", formattedTitle);

        // test implementation of chain node
        Node chainResult = MyChainedFunction.boldHeading(new NullaryNode(Lambdas.hello()));
        String chainFormatted = chainResult.evaluate();
        System.out.println("Result of the chain function: " + chainFormatted);
        testStringEquals("# **Hello World**", chainFormatted);
    }

    /**
     * Tests if the two supplied strings are equal.
     * If they are, the method returns normally.
     * If they are not equal, the method terminates the program printing the two values.
     *
     * @param expected the string value the result is expected to be
     * @param actual   the actually computed value to be tested
     */
    @DoNotTouch
    private static void testStringEquals(String expected, String actual) {
        StudentTestUtils.testEquals(expected, actual);
    }

}
