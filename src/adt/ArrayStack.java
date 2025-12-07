package adt;

public class ArrayStack {
    private int[] arr;
    private int top;
    private int capacity;

    public ArrayStack(int size) {
        arr = new int[size];
        capacity = size;
        top = -1;
    }

    public void push(int value) {
        if (top == capacity - 1)
            throw new RuntimeException("Stack overflow");
        arr[++top] = value;
    }

    public int pop() {
        if (isEmpty())
            throw new RuntimeException("Stack underflow");
        return arr[top--];
    }

    public int peek() {
        if (isEmpty())
            throw new RuntimeException("Stack is empty");
        return arr[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }
}