import java.util.Queue;

public class QueueLesson {

    public static void addToQueue(Queue<Integer> queue, int number) {
        queue.offer(number); // safer than add()
    }

    public static Integer removeFromQueue(Queue<Integer> queue) {
        return queue.poll(); // safe (returns null if empty)
    }

    public static Integer peekQueue(Queue<Integer> queue) {
        return queue.peek();
    }

    public static boolean isQueueEmpty(Queue<Integer> queue) {
        return queue.isEmpty();
    }

    public static void printQueue(Queue<Integer> queue) {
        for (int num : queue) {
            System.out.println(num);
        }
    }
}