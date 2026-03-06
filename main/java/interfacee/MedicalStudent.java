package interfacee;

public class MedicalStudent extends Student implements Treating {
    @Override
    public void study() {
        System.out.println("Future doctors");
    }
   public void treat() {
        System.out.println("they can treat");
    }
}
