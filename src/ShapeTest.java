// Tiny self-test, no framework: java -cp bin ShapeTest
public class ShapeTest {
    static void close(String name, double got, double want) {
        if (Math.abs(got - want) > 1e-6) throw new AssertionError(name + ": got " + got + " want " + want);
        System.out.println("OK " + name + " = " + got);
    }
    public static void main(String[] args) {
        Circle c = new Circle(); c.setRadius(1); close("circle area", c.Area(), Math.PI);
        close("hexagon area", new RegularPolygon(6, 1).Area(), 2.598076211353316);
        close("pentagon perimeter", new RegularPolygon(5, 2).Parameter(), 10);
        System.out.println("All tests passed");
    }
}
