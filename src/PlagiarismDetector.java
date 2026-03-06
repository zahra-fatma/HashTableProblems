import java.util.*;

public class PlagiarismDetector {

    HashMap<String, Set<String>> index = new HashMap<>();

    public List<String> generateNGrams(String text, int n) {

        String[] words = text.split(" ");
        List<String> grams = new ArrayList<>();

        for (int i = 0; i <= words.length - n; i++) {

            String gram = "";

            for (int j = 0; j < n; j++) {
                gram += words[i + j] + " ";
            }

            grams.add(gram.trim());
        }

        return grams;
    }

    public void addDocument(String id, String text) {

        List<String> grams = generateNGrams(text, 3);

        for (String g : grams) {

            index.putIfAbsent(g, new HashSet<>());
            index.get(g).add(id);
        }
    }

    public static void main(String[] args) {

        PlagiarismDetector detector = new PlagiarismDetector();

        detector.addDocument("doc1", "java is a programming language");
        detector.addDocument("doc2", "java is a powerful programming language");

        System.out.println("Indexed documents");
    }
}