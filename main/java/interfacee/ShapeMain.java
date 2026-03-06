package interfacee;

import java.awt.*;

public class ShapeMain {
    public static void main(String[] args) {
       Rectangle area = new Rectangle(23, 34);
//       area.getArea();
       System.out.println("Area of Rectangle:" + area.getArea());

       Circle circle = new Circle(12);
       System.out.println("Area of Circle:" + circle.getArea());


    }
}
