package com.bridgeLabz.linkedlist;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class SortedLinkedListTestUc10 {

    @Test
    public void givenNumbers_WhenAdded_ShouldBeSorted() {

        SortedLinkedList<Integer> list = new SortedLinkedList<>();

        list.add(56);
        list.add(30);
        list.add(40);
        list.add(70);

        // Verify the sorted sequence
        assertEquals(Integer.valueOf(30), list.head.data);
        assertEquals(Integer.valueOf(40), list.head.next.data);
        assertEquals(Integer.valueOf(56), list.head.next.next.data);
        assertEquals(Integer.valueOf(70), list.head.next.next.next.data);
    }
}