package h08;

import spoon.reflect.code.CtLambda;

import java.util.stream.Collectors;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

public class TestUtils {
    private static CtLambda<?> getLam(String name, Class<?>... paramTypes) {
        return Links.getReturnedLambda(Links.mthFromLambdaFactory(name, paramTypes));
    }

    public static void assertLambdaIsShort(String name, Class<?>... paramTypes) {
        var lambda = getLam(name, paramTypes);
        var bool = lambda.getExpression() != null
            && lambda.getBody() == null
            // this last one is ugly, but i found no better way to do this in spoon
            && lambda.getParameters().stream().noneMatch(p -> p.toString().chars().mapToObj(c -> (char) c).anyMatch(Character::isWhitespace));
        assertTrue(bool, emptyContext(), r -> "Lambda was not short.");
    }

    public static void assertLambdaIsLong(String name, Class<?>... paramTypes) {
        var lambda = getLam(name, paramTypes);
        var bool = lambda.getBody() != null
            && lambda.getExpression() == null
            && lambda.getParameters().stream().allMatch(p -> p.toString().chars().mapToObj(c -> (char) c).anyMatch(Character::isWhitespace));
        assertTrue(bool, emptyContext(), r -> "Lambda was not long.");
    }

    public static void assertRef(String name) {
        var mth = Links.mthFromMthRef(name);
        var ref = Links.getRetRef(mth);
        var expected = "Methods::" + name;
        var actual = ref.toString().chars().mapToObj(c -> (char) c).filter(c -> !Character.isWhitespace(c)).map(String::valueOf).collect(Collectors.joining());
        assertEquals(expected, actual, emptyContext(), r -> "Referenced method was incorrect.");
    }
}
