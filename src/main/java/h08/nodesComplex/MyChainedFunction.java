package h08.nodesComplex;

import h08.implementations.MethodReferences;
import h08.nodesSimple.ChainNode;
import h08.nodesSimple.Node;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * Example usage of ChainNode to chain multiple string formatting operations.
 */
public final class MyChainedFunction {

    @DoNotTouch
    private MyChainedFunction() {
        // do not instantiate helper class
        throw new UnsupportedOperationException("do not instantiate helper class");
    }

    /**
     * Create a ChainNode that applies multiple transformations to a string.
     * The chain applies bold first, then header transformation.
     *
     * @param textNode the initial text node
     * @return a ChainNode that transforms the text through multiple operations
     */
    @StudentImplementationRequired("H8.7.2")
    public static Node boldHeading(Node textNode) {
        return new ChainNode(textNode, MethodReferences.bold(), MethodReferences.heading());
    }
}
