package com.bridgeLabz.linkedlist;

// Node class
class Node5<T> {
    T data;
    Node<T> next;

    public Node5(T data) {
        this.data = data;
        this.next = null;
    }
}

// Linked List class
class LinkedList5<T> {

    Node<T> head;

    // Append a node at the end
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

    // Search for a node
    public boolean search(T key) {

        Node<T> temp = head;

        while (temp != null) {

            if (temp.data.equals(key)) {
                return true;
            }

            temp = temp.next;
        }

        return false;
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
public class LinkedListUc7 {

    public static void main(String[] args) {

        LinkedList5<Integer> list = new LinkedList5<>();

        // Create the linked list
        list.append(56);
        list.append(30);
        list.append(70);

        System.out.println("Linked List:");
        list.display();

        // Search for node 30
        if (list.search(30)) {
            System.out.println("Node with value 30 is found.");
        } else {
            System.out.println("Node with value 30 is not found.");
        }
    }
}