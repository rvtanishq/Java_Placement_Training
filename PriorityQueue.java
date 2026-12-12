public class PriorityQueue {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(5);
        pq.add(1);
        pq.add(3);

        System.out.println("Priority Queue: " + pq);

        // Accessing the smallest element
        int smallest = pq.peek();
        System.out.println("Smallest element: " + smallest);

        // Removing the smallest element
        int removed = pq.poll();
        System.out.println("Removed element: " + removed);
        System.out.println("Priority Queue after removal: " + pq);
    }
}