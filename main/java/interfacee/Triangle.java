package interfacee;

import java.awt.*;

public class Triangle implements Shape {
   private double length;
   private double width;
   private double height;

   public Triangle(double length, double width, double height){
       this.length = length;
       this.width = width;
       this.height = height;
   }
   public double getArea(){
       return length*width*height;
   }
}
