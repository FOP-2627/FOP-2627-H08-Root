package h08;

import h08.nodesComplex.PaperFormatter;
import org.apache.commons.lang3.function.TriFunction;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.assertions.Context;

import java.awt.*;

import static h08.TestUtils.assertDoubleEquals;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.contextBuilder;

@TestForSubmission
public class PaperFormatterTests {

    @ParameterizedTest
    @ArgumentsSource(TestUtils.CartesianProductProvider_5x5.class)
    public void testPointDistance1(double ax, double ay) {
        testPointDistance(ax, ay, 10, 10);
    }

    @ParameterizedTest
    @ArgumentsSource(TestUtils.CartesianProductProvider_5x5.class)
    public void testPointDistance2(double ax, double ay) {
        testPointDistance(ax, ay, 0, 0);
    }

    private void testPointDistance(double ax, double ay, double bx, double by) {
        Context context = contextBuilder()
            .add("pointDistance argument 1", "() -> " + ax)
            .add("pointDistance argument 2", "() -> " + ay)
            .add("pointDistance argument 3", "() -> " + bx)
            .add("pointDistance argument 4", "() -> " + by)
            .build();

        assertDoubleEquals(Math.sqrt(Math.pow(ax - bx, 2) + Math.pow(ay - by, 2)),
            PaperFormatter.pointDistance(() -> ax, () -> ay, () -> bx, () -> by).evaluate(),
            1e-6,
            context,
            r -> "The node returned by Heron.pointDistance(Node, Node, Node, Node) did not evaluate to the correct value");
    }

    @Test
    public void testHalfTrianglePerimeter1() {
        testHalfTrianglePerimeter(5, 5, 5);
    }

    @Test
    public void testHalfTrianglePerimeter2() {
        testHalfTrianglePerimeter(3, 3, 5);
    }

    private void testHalfTrianglePerimeter(double a, double b, double c) {
        Context context = contextBuilder()
            .add("halfTrianglePerimeter argument 1", "() -> " + a)
            .add("halfTrianglePerimeter argument 2", "() -> " + b)
            .add("halfTrianglePerimeter argument 3", "() -> " + c)
            .build();

        assertDoubleEquals((a + b + c) / 2,
            PaperFormatter.halfTrianglePerimeter(() -> a, () -> b, () -> c).evaluate(),
            1e-6,
            context,
            r -> "The node returned by Heron.halfTrianglePerimeter(Node, Node, Node) did not evaluate to the correct value");
    }

    @Test
    public void testHeron_same() {
        Point point = new Point(5, 5);
        testHeron(point, point, point);
    }

    @Test
    public void testHeron_flat() {
        testHeron(new Point(0, 0), new Point(0, 5), new Point(0, 10));
    }

    @Test
    public void testHeron_hypoC() {
        testHeron(new Point(0, 5), new Point(5, 0), new Point(0, 0));
    }

    @Test
    public void testHeron_hypoA() {
        testHeron(new Point(0, 0), new Point(0, 5), new Point(5, 0));
    }

    private void testHeron(Point pointA, Point pointB, Point pointC) {
        TriFunction<Point, Point, Point, Double> triangleArea = (a, b, c) -> {
            double distanceA = b.distance(c);
            double distanceB = a.distance(c);
            double distanceC = a.distance(b);
            double s = (distanceA + distanceB + distanceC) / 2;
            return Math.sqrt(s * (s - distanceA) * (s - distanceB) * (s - distanceC));
        };
        Context context = contextBuilder()
            .add("heron argument 1", "() -> " + pointA.x)
            .add("heron argument 2", "() -> " + pointA.y)
            .add("heron argument 3", "() -> " + pointB.x)
            .add("heron argument 4", "() -> " + pointB.y)
            .add("heron argument 5", "() -> " + pointC.x)
            .add("heron argument 6", "() -> " + pointC.y)
            .build();

        assertDoubleEquals(triangleArea.apply(pointA, pointB, pointC),
            PaperFormatter.heron(() -> pointA.x, () -> pointA.y, () -> pointB.x, () -> pointB.y, () -> pointC.x, () -> pointC.y).evaluate(),
            1e-6,
            context,
            r -> "The node returned by Heron.heron(Node, Node, Node, Node, Node, Node) did not evaluate to the correct value");
    }
}
