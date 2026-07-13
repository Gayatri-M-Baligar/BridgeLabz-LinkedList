package com.bridgeLabz.linkedlist;

// Node class represents each node in the linked list
class Node<T> {

    T data;
    Node<T> next;

    // Constructor to initialize the node
    public Node(T data) {
        this.data = data;
        this.next = null;
    }
}

// Generic Linked List class
class LinkedList<T> {

    Node<T> head;

    // Method to append a node at the end of the list
    public void append(T data) {

        Node<T> newNode = new Node<>(data);

        // If the list is empty, make the new node as head
        if (head == null) {
            head = newNode;
            return;
        }

        // Traverse till the last node
        Node<T> temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        // Attach the new node at the end
        temp.next = newNode;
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
public class LinkedListUc3 {

    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        // First create node with 56
        list.append(56);

        // Append 30 after 56
        list.append(30);

        // Append 70 after 30
        list.append(70);

        System.out.println("Linked List Sequence:");
        list.display();
    }
}
