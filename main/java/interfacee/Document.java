package interfacee;

public class Document implements Searchable {

        String text = "Java is a programming language";

        public void search(String keyword) {
            if (text.contains(keyword)) {
                System.out.println("Keyword found in Document");
            } else {
                System.out.println("Keyword not found in Document");
            }
        }
    }

