package tasks;

import java.awt.*;

public class MainSh {
    public static void main(String[] args) {
        Shape shape = new Circle();
        shape.calculateArea();

        Shape shape1 = new Triangle();
        shape1.calculatePerimeter();
    }
}
