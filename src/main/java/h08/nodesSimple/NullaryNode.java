package h08.nodesSimple;

import h08.interfaces.MyStringSupplier;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * A node that supplies a string value without any operands (nullary operation): {@link MyStringSupplier}.
 */
public class NullaryNode implements Node {

    private final MyStringSupplier supplier;

    /**
     * @param supplier the supplier to be invoked to produce the result
     */
    public NullaryNode(MyStringSupplier supplier) {
        this.supplier = supplier;
    }

    /**
     * Invokes the supplier and returns its value.
     *
     * @return the supplied string
     */
    @StudentImplementationRequired("H8.5.4")
    @Override
    public String evaluate() {
        return supplier.get();
    }
}
