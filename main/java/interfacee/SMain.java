package interfacee;

public class SMain {
    public static void main(String[] args) {
        Student student1=new ItStudent();
        student1.study();

        Student student2=new MedicalStudent();
        student2.study();
    }
}
