package interfacee;

public class FlyMain {
    public static void main(String[] args) {
        Flyable fly = new Airplane();
        fly.fly_obj();

        Flyable fly2 = new Spasecraft();
        fly2.fly_obj();

        Flyable fly3 = new Helicopter();
        fly3.fly_obj();
    }
}
