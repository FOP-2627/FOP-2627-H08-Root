package h08;

import spoon.reflect.code.CtLambda;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;

public class TestUtils {
    public static boolean lambdaIsShort(CtLambda<?> lambda) {
        return lambda.getExpression() != null
            && lambda.getBody() == null
            // this last one is ugly, but i found no better way to do this in spoon
            && lambda.getParameters().stream().noneMatch(p -> p.toString().chars().mapToObj(c -> (char) c).anyMatch(Character::isWhitespace))
        ;
    }

    public static boolean lambdaIsLong(CtLambda<?> lambda) {
        return lambda.getBody() != null
            && lambda.getExpression() == null
            && lambda.getParameters().stream().allMatch(p -> p.toString().chars().mapToObj(c -> (char) c).anyMatch(Character::isWhitespace))
        ;
    }

    // makes checked exceptions runtime exceptions
    public static Object invokeWrapped(Object instance, Method mth, Object... args) {
        try {
            return mth.invoke(instance, args);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }
}
