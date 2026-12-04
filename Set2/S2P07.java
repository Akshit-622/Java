import java.util.Comparator;
import java.util.PriorityQueue;

class Patient {
    int id, priority;
    String name;
    long arrival;

    Patient(int id, String name, int priority, long arrival) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.arrival = arrival;
    }

    void display() {
        System.out.println(name + " (ID " + id + ") - Priority " + priority);
    }
}

void main() {
    Comparator<Patient> order = Comparator.comparingInt((Patient p) -> p.priority)
            .thenComparingLong(p -> p.arrival);
    PriorityQueue<Patient> queue = new PriorityQueue<>(order);

    queue.add(new Patient(1, "A", 1, 1));
    queue.add(new Patient(2, "B", 2, 2));
    queue.add(new Patient(3, "C", 1, 3));
    queue.add(new Patient(4, "D", 3, 4));

    while (!queue.isEmpty())
        queue.poll().display();
}
