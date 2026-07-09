package h08.interfaces;

import h08.Links;
import org.junit.jupiter.api.Test;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.reflections.MethodLink;
import org.tudalgo.algoutils.tutor.general.reflections.TypeLink;

import java.lang.reflect.Modifier;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

@TestForSubmission
public class MyStringVariadicFunctionTests {

    @Test
    public void testClassDefinition() {
        TypeLink typeLink = assertCallNotNull(Links.MY_DOUBLE_ARRAY_FUNCTION_LINK::get, emptyContext(),
            r -> "Could not find class h08.functions.MyDoubleArrayFunction");
        assertTrue((typeLink.modifiers() & Modifier.INTERFACE) != 0, emptyContext(),
            r -> "MyDoubleArrayFunction is not an interface");
    }

    @Test
    public void testMethodDefinition_apply() {
        MethodLink methodLink = assertCallNotNull(Links.MY_DOUBLE_ARRAY_FUNCTION_APPLY_LINK::get, emptyContext(),
            r -> "Could not find method apply(double[]) in MyDoubleArrayFunction");
        assertTrue((methodLink.modifiers() & Modifier.PUBLIC) != 0, emptyContext(),
            r -> "Method apply(double[]) is not public");
        assertTrue((methodLink.modifiers() & Modifier.ABSTRACT) != 0, emptyContext(),
            r -> "Method apply(double[]) is not abstract (non-default, non-static interface method)");
        assertEquals(double.class, methodLink.returnType().reflection(), emptyContext(),
            r -> "Method apply(double[]) does not return a double");
    }

}
