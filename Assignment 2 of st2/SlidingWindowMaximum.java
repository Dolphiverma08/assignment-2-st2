import java.util.Deque;
import java.util.LinkedList;

public class SlidingWindowMaximum {

    static void printMax(int[] arr, int k) {
        int n = arr.length;
        Deque<Integer> dq = new LinkedList<>();

        for (int i = 0; i < k; i++) {
            while (!dq.isEmpty() && arr[i] >= arr[dq.peekLast()])
                dq.removeLast();
            dq.addLast(i);
        }

        for (int i = k; i < n; i++) {
            System.out.print(arr[dq.peek()] + " ");

            while (!dq.isEmpty() && dq.peek() <= i - k)
                dq.removeFirst();

            while (!dq.isEmpty() && arr[i] >= arr[dq.peekLast()])
                dq.removeLast();

            dq.addLast(i);
        }

        System.out.println(arr[dq.peek()]);
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        printMax(arr, k);
    }
}
