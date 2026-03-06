package tasks;

public class Circle extends Shape {
    @Override
    public void calculateArea() {
        System.out.println("Area of Circle");
    }
    @Override
    public void calculatePerimeter() {
        System.out.println("Perimeter of Circle");
    }
}
