package com.bridgeLabz.linkedlist;

// Node class to represent each node in the linked list
class Node2<T> {

    T data;
    Node<T> next;

    // Constructor
    public Node2(T data) {
        this.data = data;
        this.next = null;
    }
}

// Generic Linked List class
class LinkedList2<T> {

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

    // Method to insert a node after a given value
    public void insertAfter(T key, T data) {

        Node<T> temp = head;

        // Find the node containing the given key
        while (temp != null && !temp.data.equals(key)) {
            temp = temp.next;
        }

        // If the key is found, insert the new node
        if (temp != null) {
            Node<T> newNode = new Node<>(data);
            newNode.next = temp.next;
            temp.next = newNode;
        }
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
public class LinkedListUc4
{

    public static void main(String[] args) {

        LinkedList2<Integer> list = new LinkedList2<>();

        // First create the linked list: 56 -> 70
        list.append(56);
        list.append(70);

        // Insert 30 between 56 and 70
        list.insertAfter(56, 30);

        System.out.println("Final Linked List:");
        list.display();
    }
}
