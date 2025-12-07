// Q4. Check if two lists have no elements in common using a Set. List1: [1, 2, 3] List2: [4, 5, 6] Output: true
// Q5. Given a string, find the first non-repeating character using a Set. Input: "swiss" Output: "w"

import java.util.*;

public class NoCommon {
    public static void main(String[] args) {
        List<Integer> list1 = new ArrayList<>(Arrays.asList(1, 2, 3));
        List<Integer> list2 = new ArrayList<>(Arrays.asList(4, 5, 6));

        Set<Integer> set1 = new HashSet<>(list1);
        Set<Integer> set2 = new HashSet<>(list2);

        set1.retainAll(set2);
        boolean noCommon = true;
        for (Integer i : set1) {
            noCommon = false;
            break;
        }
        System.out.println("No common elements: " + noCommon);

    }
}
