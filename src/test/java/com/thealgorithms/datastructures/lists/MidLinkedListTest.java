package com.thealgorithms.datastructures.lists;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MidLinkedListTest {

    private static MidLinkedList<Integer> listOf(int firstValue, int... remainingValues) {
        MidLinkedList<Integer> list = new MidLinkedList<>();
        list.addLast(firstValue);

        for (int value : remainingValues) {
            list.addLast(value);
        }
        return list;
    }

    @Test
    void middleElementOddLength() {
        MidLinkedList<Integer> list = listOf(1, 2, 3, 4, 5);
        assertEquals(3, list.getMid());
    }

    @Test
    void middleElementEvenLengthReturnsSecondMiddle() {
        MidLinkedList<Integer> list = listOf(1, 2, 3, 4, 5, 6);
        assertEquals(4, list.getMid());
    }

    @Test
    void middleElementSingleElement() {
        MidLinkedList<Integer> list = listOf(42);
        assertEquals(42, list.getMid());
    }

    @Test
    void middleElementAfterAddFirst() {
        MidLinkedList<Integer> list = new MidLinkedList<>();
        list.addFirst(3);
        list.addFirst(2);
        list.addFirst(1);

        assertEquals(2, list.getMid());
    }

    @Test
    void middleElementAfterRemoveFirst() {
        MidLinkedList<Integer> list = listOf(1, 2, 3, 4, 5);
        list.removeFirst();
        assertEquals(3, list.getMid());
    }

    @Test
    void middleElementAfterRemoveLast() {
        MidLinkedList<Integer> list = listOf(1, 2, 3, 4, 5);
        list.removeLast();
        assertEquals(3, list.getMid());
    }

    @Test
    void middleElementAfterRemoveAt() {
        MidLinkedList<Integer> list = listOf(1, 2, 3, 4, 5);
        list.removeAt(2);
        assertEquals(4, list.getMid());
    }

    @Test
    void emptyListHasNoMiddle() {
        MidLinkedList<Integer> list = new MidLinkedList<>();
        assertTrue(list.isEmpty());
        assertNull(list.getMid());
    }

    @Test
    void listStructureIntegrityAfterOperations() {
        MidLinkedList<Integer> list = listOf(1, 2, 3, 4);

        assertEquals(1, list.get(0));
        assertEquals(2, list.get(1));
        assertEquals(3, list.get(2));
        assertEquals(4, list.get(3));
    }
}