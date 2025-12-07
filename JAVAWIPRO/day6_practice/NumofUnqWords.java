import java.util.*;
public class NumofUnqWords {
    public static void main(String[] args) {
        String sentence = "java is fun and Java is powerfull";
        String[] words = sentence.split(" ");
       
        Set<String> uniquewords= new HashSet<>(Arrays.asList(words));
        System.out.println("Number of unique words: " + uniquewords.size());
        System.out.println("Unique words: " + uniquewords);

    }
    
}
