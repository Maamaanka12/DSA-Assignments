
package circular_array_assignment;

public class Main {

    public static void main(String[] args) {

        circularArray<Print> queue = new circularArray<>();

        Print job1 = new Print("J101", "Abdirahman", "Java.pdf", 10);

        Print job2 = new Print("J102", "Omar", "Networking.pdf", 20);

        Print job3 = new Print("J103", "Ahmed", "Database.pdf", 15);

        queue.Enqueue(job1);
        queue.Enqueue(job2);
        queue.Enqueue(job3);
        queue.Enqueue(new Print("J104", "Mohamed", "HTML.pdf", 8));

        queue.Display();









    }


}
