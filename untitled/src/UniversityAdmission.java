import java.util.PriorityQueue;
import java.util.Collections;

public class UniversityAdmission {
    public static void main(String[] args) {

        PriorityQueue<Integer> meritHeap =
                new PriorityQueue<>(Collections.reverseOrder());

        meritHeap.add(92);
        meritHeap.add(88);
        meritHeap.add(95);
        meritHeap.add(80);
        meritHeap.add(90);

        System.out.println("Seat Allocation Order:");

        while (meritHeap.isEmpty()) {
            int highestScore = meritHeap.poll();
            System.out.println("Seat allocated to student with score: " + highestScore);
        }
    }
}