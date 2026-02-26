package com.thealgorithms.datastructures.lists;



/**
 * MidLinkedList is an optimized doubly linked list that maintains
 * head, mid, and tail pointers.
 *
 * <p>This allows faster access to the middle element and optimized
 * traversal by choosing the nearest pointer (head, mid, or tail).
 *
 * @param <T> the type of elements stored in the list
 */
public class MidLinkedList<T> {

    /**
     * Node of a doubly linked list
     */
    private static class Node<T> {
        T data;
        Node<T> prev;
        Node<T> next;

        Node(T data) {
            this.data = data;
        }
    }

    /** Head (first node) */
    private Node<T> head;

    /** Middle node */
    private Node<T> mid;

    /** Tail (last node) */
    private Node<T> tail;

    /** Number of elements */
    private int size;

    /**
     * Constructs an empty MidLinkedList
     */
    public MidLinkedList() {
        head = null;
        mid = null;
        tail = null;
        size = 0;
    }

    /**
     * Returns number of elements in the list
     *
     * @return size of list
     */
    public int size() {
        return size;
    }

    /**
     * Returns true if list is empty
     *
     * @return true if empty
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Adds an element at the beginning of the list
     *
     * @param data element to add
     */
    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);

        if (isEmpty()) {
            head = mid = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;

            // If size was even, mid moves backward
            if (size % 2 == 0) {
                mid = mid.prev;
            }
        }
        size++;
    }

    /**
     * Adds an element at the end of the list
     *
     * @param data element to add
     */
    public void addLast(T data) {
        Node<T> newNode = new Node<>(data);

        if (isEmpty()) {
            head = mid = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;

            // If size was odd, mid moves forward
            if (size % 2 == 1) {
                mid = mid.next;
            }
        }
        size++;
    }

    /**
     * Returns the middle element of the list
     *
     * @return middle element
     */
    public T getMid() {
        if (mid == null) {
            return null;
        }
        return mid.data;
    }

    /**
     * Returns element at a specific index
     *
     * @param index position
     * @return element at index
     */
    public T get(int index) {
        checkIndex(index);

        Node<T> current;

        // Optimized traversal
        if (index < size / 2) {
            current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
        } else {
            current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.prev;
            }
        }
        return current.data;
    }

    /**
     * Removes the first element
     *
     * @return removed element
     */
    public T removeFirst() {
    if (head == null) {
        return null;
    }

    T data = head.data;
    int oldSize = size;

    head = head.next;
    size--;

    if (size == 0) {
        head = null;
        tail = null;
        mid = null;
        return data;
    }

    if (oldSize % 2 == 0) {
        // old even → new odd → move mid forward
        mid = mid.next;
    }
    // old odd → new even → mid stays (lower middle)

    return data;
}

    /**
     * Removes the last element
     *
     * @return removed element
     */
    public T removeLast() {
        if (isEmpty()) {
            throw new IllegalStateException("List is empty");
        }

        T data = tail.data;

        if (size == 1) {
            head = mid = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;

            // If size was even, mid moves backward
            if (size % 2 == 0) {
                mid = mid.prev;
            }
        }
        size--;
        return data;
    }

    /**
     * Removes element at a specific index
     *
     * @param index position
     * @return removed element
     */
    public T removeAt(int index) {
    if (index < 0 || index >= size) {
        throw new IndexOutOfBoundsException();
    }

    if (index == 0) {
        return removeFirst();
    }

    Node<T> current = head;
    for (int i = 0; i < index; i++) {
        current = current.next;
    }

    T data = current.data;

    if (current.prev != null) {
        current.prev.next = current.next;
    }
    if (current.next != null) {
        current.next.prev = current.prev;
    }

    if (current == tail) {
        tail = current.prev;
    }

    if (index < size / 2) {
        mid = mid.next;
    } else if (index == size / 2) {
        mid = mid.next;
    }

    size--;

    return data;
}

    /**
     * Validates index
     *
     * @param index position
     */
    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(
                "Index: " + index + ", Size: " + size
            );
        }
    }
}