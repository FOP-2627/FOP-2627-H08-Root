package h08;

import h08.interfaces.*;
import h08.implementations.*;
import h08.implementations.classes.*;
import h08.nodes.*;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;
import org.tudalgo.algoutils.student.test.StudentTestUtils;

import static org.tudalgo.algoutils.student.test.StudentTestUtils.testEquals;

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
    @StudentImplementationRequired("H8.7")
    public static void sanityChecks() {
        // example paper result
        final String EXAMPLE_PAPER_STRING = """
            # LASER: Light Amplification by Stimulated Emission of Radiation

            *Charles H. Townes, Arthur L. Schawlow*

            ## Section
            The laser was invented around 1960 by Charles H. Townes and Arthur L. Schawlow.

            ## Section
            The laser was the first device to produce coherent electromagnetic waves.""";

        System.out.println("-----------------------------------");
        System.out.println("EXAMPLE_PAPER_STRING: ");
        System.out.println("-----------------------------------");
        System.out.println(EXAMPLE_PAPER_STRING);

        // test implementations of heading transformation
        MyStringFunction headingMethods = Methods::heading;
        MyStringFunction headingClass = new Heading();
        MyStringFunction headingLambda = LambdaFactory.heading();
        MyStringFunction headingAnonClass = AnonymousClassFactory.heading();

        String expected = "# Hello World!";
        testEquals(expected, headingMethods.apply("Hello World!"));
        testEquals(expected, headingClass.apply("Hello World!"));
        testEquals(expected, headingLambda.apply("Hello World!"));
        testEquals(expected, headingAnonClass.apply("Hello World!"));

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

        String myFormatterResult = paperNode.evaluate();

        System.out.println("-----------------------------------");
        System.out.println("Result of my formatter: ");
        System.out.println("-----------------------------------");
        System.out.println(myFormatterResult);

        testEquals(EXAMPLE_PAPER_STRING, myFormatterResult);
    }

}
