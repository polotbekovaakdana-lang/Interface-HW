package interfacee;

public class ReactangleR implements Resizable {
    @Override
    public void resizeHeight(int height) {
        System.out.println("Resizing height to " + height);
    }
    @Override
    public void resizeWidth(int width) {
        System.out.println("Resizing width to " + width);
    }
}
