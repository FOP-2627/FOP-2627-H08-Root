package h08.implementations.classes;

import h08.interfaces.MyStringSupplier;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired("H8.1.3")
public class HelloWorld implements MyStringSupplier {

    /**
     * Returns the greeting string.
     *
     * @return {@code "Hello World!"}
     */
    @Override
    public String get() {
        return "Hello World!";
    }
}
