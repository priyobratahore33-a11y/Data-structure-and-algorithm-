import java.util.Scanner;

public class StackOperations {

    static final int MAX = 5;
    static int[] stack = new int[MAX];
    static int top = -1;

    // Insert an element into the stack
    static void push(Scanner sc) {
        if (top == MAX - 1) {
            System.out.println("Stack Overflow!");
        } else {
            System.out.print("Enter value: ");
            int value = sc.nextInt();
            stack[++top] = value;
            System.out.println("Data inserted successfully.");
        }
    }

    // Remove the top element
    static void pop() {
        if (top == -1) {
            System.out.println("Stack Underflow!");
        } else {
            System.out.println("Deleted element: " + stack[top--]);
        }
    }

    // Display stack elements
    static void display() {
        if (top == -1) {
            System.out.println("Stack is empty.");
        } else {
            System.out.print("Stack elements: ");
            for (int i = top; i >= 0; i--)
                System.out.print(stack[i] + " ");
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. PUSH\n2. POP\n3. DISPLAY\n4. EXIT");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    push(sc);
                    break;
                case 2:
                    pop();
                    break;
                case 3:
                    display();
                    break;
                case 4:
                    System.out.println("Program ended.");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}