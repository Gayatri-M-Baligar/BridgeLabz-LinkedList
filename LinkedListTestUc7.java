package com.bridgeLabz.linkedlist;

import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class LinkedListTestUc7 {

    @Test
    public void givenLinkedList_WhenSearching30_ShouldReturnTrue() {

        // Arrange
        LinkedList5<Integer> list = new LinkedList5<>();

        list.append(56);
        list.append(30);
        list.append(70);

        // Act & Assert
        assertTrue(list.search(30));
    }
}