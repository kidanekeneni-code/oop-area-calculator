// Any regular polygon (pentagon, hexagon, ...) from sides + side length.
public class RegularPolygon implements Shapes {
    private final int sides; private final double sideLength;
    public RegularPolygon(int sides, double sideLength) {
        if (sides < 3) throw new IllegalArgumentException("A polygon needs at least 3 sides");
        if (sideLength <= 0) throw new IllegalArgumentException("Side length must be positive");
        this.sides = sides; this.sideLength = sideLength;
    }
    public double Area() { return sides * sideLength * sideLength / (4 * Math.tan(Math.PI / sides)); }
    public double Parameter() { return sides * sideLength; } // perimeter
    public String name() { return switch (sides) { case 3 -> "Triangle"; case 4 -> "Square"; case 5 -> "Pentagon"; case 6 -> "Hexagon"; case 8 -> "Octagon"; default -> sides + "-gon"; }; }
}
