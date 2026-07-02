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
        // test implementations of heading transformation
        MyStringFunction headingMethods = Methods::heading;
        MyStringFunction headingClass = new Heading();
        MyStringFunction headingLambda = LambdaFactory.heading();
        MyStringFunction headingAnonClass = AnonymousClassFactory.heading();

        String expected = "# Hello World";
        testStringEquals(expected, headingMethods.apply("Hello World"));
        testStringEquals(expected, headingClass.apply("Hello World"));
        testStringEquals(expected, headingLambda.apply("Hello World"));
        testStringEquals(expected, headingAnonClass.apply("Hello World"));

        // test implementation of email formatter
        Node[] title = {
            () -> "Light",
            () -> "Amplification",
            () -> "by",
            () -> "Stimulated",
            () -> "Emission",
            () -> "of",
            () -> "Radiation"
        };
        Node[] authors = {
            () -> "Charles H. Townes",
            () -> "Arthur L. Schawlow"
        };
        Node[] sections = {
            () -> "The laser was invented around 1960 by Charles H. Townes and Arthur L. Schawlow.",
            () -> "The laser was the first device to produce coherent electromagnetic waves."
        };
        Node paperNode = PaperFormatter.formatPaper(title, authors, sections);
        System.out.println("Result of the formatter: ");
        System.out.println(paperNode.evaluate());

        // test implementation of chain node
        Node chainResult = MyChainedFunction.boldHeading(new NullaryNode(LambdaFactory.hello()));
        String chainFormatted = chainResult.evaluate();
        System.out.println("Result of the chain function: " + chainFormatted);
        testStringEquals("# **Hello**", chainFormatted);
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
