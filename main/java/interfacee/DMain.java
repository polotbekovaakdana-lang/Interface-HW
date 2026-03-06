package interfacee;

public class DMain {
    public static void main(String[] args) {
        Drawable obj =  new DCircle();
        obj.draw();

        Drawable obj2 =  new DRectangle();
        obj2.draw();

        Drawable obj3 =  new DTriangle();
        obj3.draw();
    }
}
