import java.util.HashMap;
import java.util.Map;

class WordCounter {
    public static void countWords(String text) {
        
        String cleanText = text.toLowerCase().replaceAll("[^a-zA-Z\\s]", "");
        
        
        String[] words = cleanText.split("\\s+");

        Map<String, Integer> wordCounts = new HashMap<>();

        for (String word : words) {
            if (!word.isEmpty()) { 
                wordCounts.put(word, wordCounts.getOrDefault(word, 0) + 1);
            }
        }

        // Print the results
        System.out.println("Word Frequencies:");
        for (Map.Entry<String, Integer> entry : wordCounts.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    public static void main(String[] args) {
        String sentence = "Java is a great language. Is Java hard? No, Java is fun.";
        countWords(sentence);
    }
}