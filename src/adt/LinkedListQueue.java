package adt;

public class LinkedListQueue {
	private static class Node {
        int value;
        Node next;
        Node prev;

        Node(int value) { this.value = value; }
    }

    private Node head; // front
    private Node tail; // rear

    public void enqueue(int value) {
        Node newNode = new Node(value);

        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public int dequeue() {
        if (isEmpty())
            throw new RuntimeException("Queue is empty");

        int value = head.value;
        head = head.next;

        if (head != null)
            head.prev = null;
        else
            tail = null;

        return value;
    }

    public int peek() {
        if (isEmpty())
            throw new RuntimeException("Queue is empty");
        return head.value;
    }

    public boolean isEmpty() {
        return head == null;
    }
}
