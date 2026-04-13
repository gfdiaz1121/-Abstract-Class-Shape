public class ShapeArray {

    public static void main(String[] args) {

        // Create objects
        Shape sphere = new Sphere(5);
        Shape cylinder = new Cylinder(3, 7);
        Shape cone = new Cone(4, 6);

        // Store in array
        Shape[] shapeArray = { sphere, cylinder, cone };

        // Loop and print
        for (Shape shape : shapeArray) {
            System.out.println(shape.toString());
        }
    }
}