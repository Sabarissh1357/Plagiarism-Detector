import java.util.*;

public class PlagiarismChecker {

    // Clean text (remove punctuation)
    private static String cleanText(String text) {
        return text.toLowerCase().replaceAll("[^a-zA-Z0-9 ]", "");
    }

    public static double calculateSimilarity(String text1, String text2) {

        text1 = cleanText(text1);
        text2 = cleanText(text2);

        Set<String> words1 = new HashSet<>(Arrays.asList(text1.split("\\s+")));
        Set<String> words2 = new HashSet<>(Arrays.asList(text2.split("\\s+")));

        Set<String> intersection = new HashSet<>(words1);
        intersection.retainAll(words2);

        Set<String> union = new HashSet<>(words1);
        union.addAll(words2);

        if (union.size() == 0) return 0;

        return (double) intersection.size() / union.size();
    }

    public static boolean isPlagiarized(String text1, String text2, double threshold) {
        return calculateSimilarity(text1, text2) >= threshold;
    }

    public static void main(String[] args) {
        String t1 = "Java is a programming language!";
        String t2 = "Java is a powerful programming language";

        double similarity = calculateSimilarity(t1, t2);

        System.out.println("Similarity: " + similarity);
        System.out.println(isPlagiarized(t1, t2, 0.5) ? "Plagiarism Detected" : "No Plagiarism");
    }
}