package com.bridgeLabz.linkedlist;

// Node class
class Node4<T> {

    T data;
    Node<T> next;

    // Constructor
    public Node4(T data) {
        this.data = data;
        this.next = null;
    }
}

// Generic Linked List class
class LinkedList4<T> {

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

    // Method to delete the last node
    public void popLast() {

        // Check if the list is empty
        if (head == null) {
            System.out.println("Linked List is empty.");
            return;
        }

        // If there is only one node
        if (head.next == null) {
            head = null;
            return;
        }

        // Traverse to the second last node
        Node<T> temp = head;

        while (temp.next.next != null) {
            temp = temp.next;
        }

        // Remove the last node
        temp.next = null;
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
public class LinkedListUc6 {

    public static void main(String[] args) {

        LinkedList4<Integer> list = new LinkedList4<>();

        // Create the linked list
        list.append(56);
        list.append(30);
        list.append(70);

        System.out.println("Before Pop Last:");
        list.display();

        // Delete the last element
        list.popLast();

        System.out.println("After Pop Last:");
        list.display();
    }
}
