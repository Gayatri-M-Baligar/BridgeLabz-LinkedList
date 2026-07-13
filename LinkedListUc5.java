package com.bridgeLabz.linkedlist;

// Node class
class Node3<T> {

    T data;
    Node<T> next;

    // Constructor
    public Node3(T data) {
        this.data = data;
        this.next = null;
    }
}

// Generic Linked List class
class LinkedList3<T> {

    Node<T> head;

    // Method to append a node at the end
    public void append(T data) {

        Node<T> newNode = new Node<>(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node<T> temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    // Method to delete the first node (Pop)
    public void pop() {

        // Check if the list is empty
        if (head == null) {
            System.out.println("Linked List is empty.");
            return;
        }

        // Move head to the next node
        head = head.next;
    }

    // Method to display the linked list
    public void display() {

        Node<T> temp = head;

        while (temp != null) {
            System.out.print(temp.data);

            if (temp.next != null) {
                System.out.print(" -> ");
            }

            temp = temp.next;
        }

        System.out.println();
    }
}

// Main class
public class LinkedListUc5 {

    public static void main(String[] args) {

        LinkedList3<Integer> list = new LinkedList3<>();

        // Create the linked list
        list.append(56);
        list.append(30);
        list.append(70);

        System.out.println("Before Pop:");
        list.display();

        // Delete the first element
        list.pop();

        System.out.println("After Pop:");
        list.display();
    }
}
