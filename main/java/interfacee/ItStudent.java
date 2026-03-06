package interfacee;

public class ItStudent extends Student implements Programmers {
    @Override
    public void study() {
        System.out.println("Programmers");
    }
    @Override
    public void code() {
        System.out.println("they can program code");
    }
}
