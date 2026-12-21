package algodat.demo;

import algodat.queue.LinkedQueue;
import algodat.queue.DoublyLinkedQueue;
import algodat.queue.CircularArrayQueue;
import algodat.queue.PriorityQueue;
import algodat.stack.LinkedStack;

public class QueueDemo {
    public static void main(String[] args) {
        run();
    }

    public static void run() {
        System.out.println("\n===== QUEUE DEMO (by Aijiazi) =====");

        LinkedQueue q = new LinkedQueue();
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        System.out.println("LinkedQueue dequeue: " + q.dequeue());
        System.out.println("LinkedQueue size: " + q.size());

        DoublyLinkedQueue dq = new DoublyLinkedQueue();
        dq.enqueue(10);
        dq.enqueue(20);
        System.out.println("DoublyLinkedQueue dequeue: " + dq.dequeue());

        CircularArrayQueue cq = new CircularArrayQueue(3);
        cq.enqueue(100);
        cq.enqueue(200);
        cq.enqueue(300);
        cq.enqueue(400);
        System.out.println("CircularArrayQueue size: " + cq.size());
        System.out.println("CircularArrayQueue dequeue: " + cq.dequeue());

        PriorityQueue pq = new PriorityQueue();
        pq.insert(5, 2);
        pq.insert(10, 5);
        pq.insert(7, 8);
        System.out.println("PriorityQueue peek: " + pq.peek());
        System.out.println("PriorityQueue pop: " + pq.pop());

        System.out.println("Palindrome racecar: " + isPalindrome("racecar"));
        System.out.println("Palindrome hello:   " + isPalindrome("hello"));
    }

    private static boolean isPalindrome(String word) {
        String lower = word.toLowerCase();
        int n = lower.length();
        for (int i = 0; i < n / 2; i++) {
            if (lower.charAt(i) != lower.charAt(n - 1 - i)) {
                return false;
            }
        }
        return true;
    }
}