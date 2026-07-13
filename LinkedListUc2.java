package com.bridgeLabz.linkedlist;

// Node class to represent each element in the linked list
class Node1<T> {

    T data;
    Node<T> next;

    // Constructor to initialize the node
    public Node1(T data) {
        this.data = data;
        this.next = null;
    }
}

// Generic Linked List class
class LinkedList1<T> {

    Node<T> head;

    // Method to insert a node at the beginning of the list
    public void addFirst(T data) {

        // Create a new node
        Node<T> newNode = new Node<>(data);

        // Make the new node point to the current head
        newNode.next = head;

        // Update head to the new node
        head = newNode;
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
public class LinkedListUc2 {

    public static void main(String[] args) {

        LinkedList1<Integer> list = new LinkedList1<>();

        // First create node with 70
        list.addFirst(70);

        // Add 30 before 70
        list.addFirst(30);

        // Add 56 before 30
        list.addFirst(56);

        System.out.println("Linked List Sequence:");
        list.display();
    }
}
