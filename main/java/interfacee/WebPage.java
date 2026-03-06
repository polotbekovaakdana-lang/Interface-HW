package interfacee;

public class WebPage implements Searchable {
    String text = "Welcome to Java website";

    public void search(String keyword) {
        if (text.contains(keyword)) {
            System.out.println("Keyword found in WebPage");
        } else {
            System.out.println("Keyword not found in WebPage");
        }
    }
}
