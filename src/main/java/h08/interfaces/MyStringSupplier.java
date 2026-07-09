package h08.interfaces;

import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

/**
 * A functional interface that supplies String values without parameters (nullary operation).
 */
@StudentCreationRequired("H8.1.1")
@FunctionalInterface
public interface MyStringSupplier {

    /**
     * Supplies a String value independent of any parameters.
     *
     * @return a String value
     */
    String get();

}
