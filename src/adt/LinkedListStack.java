package adt;

public class LinkedListStack {
	private static class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    private Node head;  // top of the stack

    public void push(int value) {
        Node newNode = new Node(value);
        newNode.next = head;
        head = newNode;
    }

    public int pop() {
        if (isEmpty())
            throw new RuntimeException("Stack underflow");

        int value = head.value;
        head = head.next;
        return value;
    }

    public int peek() {
        if (isEmpty())
            throw new RuntimeException("Stack is empty");
        return head.value;
    }

    public boolean isEmpty() {
        return head == null;
    }
}
