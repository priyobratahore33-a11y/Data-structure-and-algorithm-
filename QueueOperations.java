public class QueueOperations {

    static final int SIZE = 5;
    static int[] queue = new int[SIZE];
    static int front = -1, rear = -1;

    // Insert an element into the queue
    static void enqueue(int value) {
        if (rear == SIZE - 1) {
            System.out.println("Queue is Full!");
        } else {
            if (front == -1)
                front = 0;

            queue[++rear] = value;
            System.out.println(value + " inserted.");
        }
    }

    // Delete an element from the queue
    static void dequeue() {
        if (front == -1 || front > rear) {
            System.out.println("Queue is Empty!");
        } else {
            System.out.println(queue[front++] + " deleted.");

            if (front > rear)
                front = rear = -1;
        }
    }

    // Display queue elements
    static void display() {
        if (front == -1) {
            System.out.println("Queue is Empty!");
        } else {
            System.out.print("Queue: ");

            for (int i = front; i <= rear; i++)
                System.out.print(queue[i] + " ");

            System.out.println();
        }
    }

    public static void main(String[] args) {

        enqueue(10);
        enqueue(20);
        enqueue(30);

        display();

        dequeue();

        display();
    }
}