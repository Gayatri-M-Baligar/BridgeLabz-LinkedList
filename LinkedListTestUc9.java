package com.bridgeLabz.linkedlist;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class LinkedListTestUc9 {

    @Test
    public void givenLinkedList_WhenDeleted40_ShouldReturnCorrectSequenceAndSize() {

        LinkedList9<Integer> list = new LinkedList9<>();

        list.append(56);
        list.append(30);
        list.append(40);
        list.append(70);

        // Search node
        Node<Integer> node = list.search(40);

        // Verify node is found
        assertEquals(Integer.valueOf(40), node.data);

        // Delete node
        list.delete(40);

        // Verify final sequence
        assertEquals(Integer.valueOf(56), list.head.data);
        assertEquals(Integer.valueOf(30), list.head.next.data);
        assertEquals(Integer.valueOf(70), list.head.next.next.data);

        // Verify size
        assertEquals(3, list.size());
    }
}