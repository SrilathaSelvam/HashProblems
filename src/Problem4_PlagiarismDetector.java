import java.util.*;

public class Problem4_PlagiarismDetector {

    HashMap<String, Set<String>> ngramMap = new HashMap<>();

    public void indexDocument(String docId, String text) {

        String[] words = text.split(" ");

        for (int i = 0; i < words.length - 2; i++) {

            String gram = words[i] + " " + words[i+1] + " " + words[i+2];

            ngramMap.putIfAbsent(gram, new HashSet<>());
            ngramMap.get(gram).add(docId);
        }
    }

    public static void main(String[] args) {

        Problem4_PlagiarismDetector pd = new Problem4_PlagiarismDetector();

        pd.indexDocument("doc1", "java is a programming language");
        pd.indexDocument("doc2", "java is a powerful programming language");

        System.out.println("Indexed documents successfully");
    }
}