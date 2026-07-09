package h08.implementations.classes;

import h08.interfaces.MyStringFunction;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired("H8.2.4")
public class Bold implements MyStringFunction {

    @Override
    public String apply(String text) {
        return "**" + text + "**";
    }
}
