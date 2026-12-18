
package circular_array_assignment;

public class Main {

    public static void main(String[] args) {

        circularArray<Print> queue = new circularArray<>();

        System.out.println("Is empty? " + queue.isEmpty());
        queue.Dequeue();


        Print job1 = new Print("J101", "Abdirahman", "Java.pdf", 10);

        Print job2 = new Print("J102", "Omar", "Networking.pdf", 20);

        Print job3 = new Print("J103", "Ahmed", "Database.pdf", 15);

        Print job4 = new Print("J104", "Mohamed", "HTML.pdf", 8);

        queue.Enqueue(job1);
        queue.Enqueue(job2);
        queue.Enqueue(job3);
        queue.Enqueue(job4);

        System.out.println("Queue size: " + queue.size());
        System.out.println("Is full? " + queue.isFull());

        queue.Display();

        queue.Dequeue();
        queue.Dequeue();

        System.out.println("Queue size: " + queue.size());

        queue.Display();






        // Display and dequeue all


        System.out.println("All remaining print jobs:");

        queue.Display();

        System.out.println("\nRemoving all jobs:");

        while (!queue.isEmpty()) {
            queue.Dequeue();
        }

        System.out.println("Queue size: " + queue.size());
        System.out.println("Is empty? " + queue.isEmpty());

        queue.Display();

    }


}
