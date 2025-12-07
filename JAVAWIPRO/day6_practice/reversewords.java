import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class reversewords {
    
        public static List<String> revWord(List<String> words) {
        Collections.reverse(words);
        List<String> rev = new ArrayList<>();
        for (String word : words) {
            StringBuilder sb = new StringBuilder(word);
            String reversedWord = sb.reverse().toString();
            rev.add(reversedWord);
        }
        return rev;
    }
    
}
