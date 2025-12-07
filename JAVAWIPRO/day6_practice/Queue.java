import java.util.*;
class queue {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(10);
        queue.add(20);
        queue.add(30);
        System.err.println( queue);
        queue.remove();
        System.err.println( queue);
        System.out.println(queue.peek());
    }
}