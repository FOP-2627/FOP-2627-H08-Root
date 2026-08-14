package h08;

import spoon.reflect.code.CtLambda;

public class TestUtils {
    public static boolean lambdaIsShort(CtLambda<?> lambda) {
        return lambda.getExpression() != null
            && lambda.getBody() == null
            && lambda.getParameters().stream().noneMatch(p -> p.toString().contains(" "))
        ;
    }

    public static boolean lambdaIsLong(CtLambda<?> lambda) {
        return lambda.getBody() != null
            && lambda.getExpression() == null
            && lambda.getParameters().stream().allMatch(p -> p.toString().contains(" "))
            ;
    }
}
