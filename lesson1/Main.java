package lesson1;

public class Main {
    public static void main(String[] args) {

        Shape[] shapes = {
                new Rectangle(5, 3),
                new Circle(4)
        };

        for (Shape shape : shapes) {
            shape.displayInfo();
            System.out.println("Diện tích: " + shape.getArea());
            System.out.println("Chu vi: " + shape.getPerimeter());

            ((Drawable) shape).draw();

            System.out.println("-------------------");
        }
    }
}