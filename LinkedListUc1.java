// Node class
// This class represents a single node in the linked list.
class Node<T> {

    T data;
    Node<T> next;

    // Constructor to store the data in the node
    public Node(T data) {
        this.data = data;
        this.next = null;
    }
}

// Linked List class
class LinkedList<T> {

    Node<T> head;

    // Method to add a new element at the end of the list
    public void add(T data) {

        Node<T> newNode = new Node<>(data);

        // If the list is empty, make the new node as head
        if (head == null) {
            head = newNode;
            return;
        }

        // Move till the last node
        Node<T> temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        // Connect the last node with the new node
        temp.next = newNode;
    }

    // Method to display all elements in the linked list
    public void display() {

        Node<T> temp = head;

        while (temp != null) {
            System.out.print(temp.data);

            if (temp.next != null) {
                System.out.print(" -> ");
            }

            temp = temp.next;
        }

        System.out.println(" -> null");
    }
}

// Main class
public class LinkedListUc1 {

    public static void main(String[] args) {

        // Creating a linked list of Integer type
        LinkedList<Integer> list = new LinkedList<>();

        // Adding the given values
        list.add(56);
        list.add(30);
        list.add(70);

        // Printing the linked list
        System.out.println("Linked List:");
        list.display();
    }
}