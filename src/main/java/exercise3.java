public class exercise3 {
    public static void main(String[] args) {

        double circleRadius = 5.5;
        double rectangleLength = 8.2;
        double rectangleWidth = 3.7;
        double triangleBase = 6.0;
        double triangleHeight = 4.5;

        double circleArea = Math.PI * Math.pow(circleRadius, 2);
        double circleCircumference = 2 * Math.PI * circleRadius;
        double rectangleArea = rectangleLength * rectangleWidth;
        double rectanglePerimeter = 2 * (rectangleLength + rectangleWidth);
        double triangleArea = 0.5 * triangleBase * triangleHeight;
        double hypotenuse = Math.sqrt(Math.pow(triangleBase,2) + Math.pow(triangleHeight, 2));

        double totalArea = circleArea + rectangleArea + triangleArea;

        System.out.println("=== Geometry Calculator ===\n");

        System.out.printf("Circle (radius: %.1f):%n", circleRadius);
        System.out.printf("Area: %.2f square units%n", circleArea);
        System.out.printf("Circumference: %.2f units%n%n", circleCircumference);

        System.out.printf("Rectangle (%.1f x %.1f):%n", rectangleLength, rectangleWidth);
        System.out.printf("Area: %.2f square units%n", rectangleArea);
        System.out.printf("Perimeter: %.2f units%n%n", rectanglePerimeter);

        System.out.printf("Right Triangle (base: %.1f, height: %.1f):%n", triangleBase, triangleHeight);
        System.out.printf("Area: %.2f square units%n", triangleArea);
        System.out.printf("Hypotenuse: %.2f units%n%n", hypotenuse);

        System.out.println("=== Summary ===");
        System.out.printf("Total area calculated: %.2f square units%n", totalArea);
    }
}
