package com.bridgeLabz.linkedlist;

// Node class
class Node8<T> {

    T data;
    Node<T> next;

    public Node8(T data) {
        this.data = data;
        this.next = null;
    }
}

// Linked List class
class LinkedList8<T> {

    Node<T> head;

    // Append node at the end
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

    // Search node by key
    public Node<T> search(T key) {

        Node<T> temp = head;

        while (temp != null) {

            if (temp.data.equals(key)) {
                return temp;
            }

            temp = temp.next;
        }

        return null;
    }

    // Insert a node after the given node
    public void insertAfter(Node<T> previousNode, T data) {

        if (previousNode == null) {
            return;
        }

        Node<T> newNode = new Node<>(data);

        newNode.next = previousNode.next;
        previousNode.next = newNode;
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
public class LinkedListUc8 {

    public static void main(String[] args) {

        LinkedList8<Integer> list = new LinkedList8<>();

        // Create the linked list
        list.append(56);
        list.append(30);
        list.append(70);

        // Search node with value 30
        Node<Integer> node = list.search(30);

        // Insert 40 after 30
        list.insertAfter(node, 40);

        System.out.println("Final Linked List:");
        list.display();
    }
}