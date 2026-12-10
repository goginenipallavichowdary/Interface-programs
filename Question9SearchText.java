// Question 9: Write a Java program to create an interface Searchable with a method search(String
// keyword) that searches for a given keyword in a text document. Create two classes Document and
// WebPage that implement the Searchable interface and provide their own implementations of the
// search() method.

import java.util.Locale;

public class Question9SearchText {
    interface Searchable {
        boolean search(String keyword);
    }

    static class Document implements Searchable {
        private final String text;

        Document(String text) {
            this.text = text;
        }

        @Override
        public boolean search(String keyword) {
            // Lowercase both sides so "java" also matches "Java".
            return text.toLowerCase(Locale.ROOT).contains(keyword.toLowerCase(Locale.ROOT));
        }
    }

    static class WebPage implements Searchable {
        private final String title;
        private final String body;

        WebPage(String title, String body) {
            this.title = title;
            this.body = body;
        }

        @Override
        public boolean search(String keyword) {
            String term = keyword.toLowerCase(Locale.ROOT);
            // A word can appear in the page title or the body.
            return title.toLowerCase(Locale.ROOT).contains(term)
                    || body.toLowerCase(Locale.ROOT).contains(term);
        }
    }

    public static void main(String[] args) {
        Searchable notes = new Document("Today we practiced Java interfaces.");
        Searchable page = new WebPage("Java Study Guide", "Learn how to sort numbers.");
        System.out.println("Document contains 'java': " + notes.search("java"));
        System.out.println("Page contains 'sort': " + page.search("sort"));
        System.out.println("Page contains 'python': " + page.search("python"));
    }
}
