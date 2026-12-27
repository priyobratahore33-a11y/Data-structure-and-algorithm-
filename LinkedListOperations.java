import java.util.Scanner;

public class LinkedListOperations {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            next = null;
        }
    }

    static Node head = null;

    // Insert a new node at the end
    static void insert(Scanner sc) {
        System.out.print("Enter data: ");
        int value = sc.nextInt();

        Node newNode = new Node(value);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;

            while (temp.next != null)
                temp = temp.next;

            temp.next = newNode;
        }

        System.out.println("Data inserted successfully.");
    }

    // Delete a node by value
    static void delete(Scanner sc) {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }

        System.out.print("Enter value to delete: ");
        int value = sc.nextInt();

        Node temp = head, prev = null;

        // Search for the node
        while (temp != null && temp.data != value) {
            prev = temp;
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Data not found!");
            return;
        }

        // Update the links
        if (prev == null)
            head = temp.next;
        else
            prev.next = temp.next;

        System.out.println("Data deleted successfully.");
    }

    // Display all nodes
    static void display() {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }

        Node temp = head;

        System.out.print("Linked List: ");

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Display");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    insert(sc);
                    break;

                case 2:
                    delete(sc);
                    break;

                case 3:
                    display();
                    break;

                case 4:
                    System.out.println("Program terminated.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}