package com.bridgeLabz.linkedlist;
// Node class
class Node10<T extends Comparable<T>> {

    T data;
    Node<T> next;

    // Constructor
    public Node10(T data) {
        this.data = data;
        this.next = null;
    }
}

// Sorted Linked List class
class SortedLinkedList<T extends Comparable<T>> {

    Node<T> head;

    // Method to insert nodes in ascending order
    public void add(T data) {

        Node<T> newNode = new Node<>(data);

        // If list is empty or new data is smaller than head
        if (head == null || data.compareTo(head.data) < 0) {
            newNode.next = head;
            head = newNode;
            return;
        }

        Node<T> temp = head;

        // Find the correct position to insert
        while (temp.next != null && data.compareTo(temp.next.data) > 0) {
            temp = temp.next;
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }

    // Display the linked list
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
public class SortedLinkedListUc10 {

    public static void main(String[] args) {

        SortedLinkedList<Integer> list = new SortedLinkedList<>();

        // Add elements in the given order
        list.add(56);
        list.add(30);
        list.add(40);
        list.add(70);

        System.out.println("Sorted Linked List:");
        list.display();
    }
}