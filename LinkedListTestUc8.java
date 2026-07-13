package com.bridgeLabz.linkedlist;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class LinkedListTestUc8 {

    @Test
    public void givenLinkedList_WhenInserted40After30_ShouldMatchSequence() {

        LinkedList8<Integer> list = new LinkedList8<>();

        list.append(56);
        list.append(30);
        list.append(70);

        Node<Integer> node = list.search(30);

        list.insertAfter(node, 40);

        // Verify the sequence
        assertEquals(Integer.valueOf(56), list.head.data);
        assertEquals(Integer.valueOf(30), list.head.next.data);
        assertEquals(Integer.valueOf(40), list.head.next.next.data);
        assertEquals(Integer.valueOf(70), list.head.next.next.next.data);
    }
}