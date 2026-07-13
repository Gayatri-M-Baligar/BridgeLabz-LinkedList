package com.bridgeLabz.linkedlist;

// Node class
class Node9<T> {

    T data;
    Node<T> next;

    public Node9(T data) {
        this.data = data;
        this.next = null;
    }
}

// Linked List class
class LinkedList9<T> {

    Node<T> head;

    // Append a node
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

    // Delete a node by value
    public void delete(T key) {

        if (head == null) {
            return;
        }

        // If the first node contains the key
        if (head.data.equals(key)) {
            head = head.next;
            return;
        }

        Node<T> temp = head;

        while (temp.next != null && !temp.next.data.equals(key)) {
            temp = temp.next;
        }

        // Delete the node
        if (temp.next != null) {
            temp.next = temp.next.next;
        }
    }

    // Calculate the size of the linked list
    public int size() {

        int count = 0;

        Node<T> temp = head;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        return count;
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
public class LinkedListUc9 {

    public static void main(String[] args) {

        LinkedList9<Integer> list = new LinkedList9<>();

        // Create Linked List
        list.append(56);
        list.append(30);
        list.append(40);
        list.append(70);

        // Search for node 40
        Node<Integer> node = list.search(40);

        if (node != null) {
            System.out.println("Node 40 Found");
        }

        // Delete node 40
        list.delete(40);

        System.out.println("Final Linked List:");
        list.display();

        System.out.println("Size of Linked List: " + list.size());
    }
}