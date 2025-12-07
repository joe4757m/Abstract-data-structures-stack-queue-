package adt;

public class ArrayQueue {
	 private int[] arr;
	    private int front; 
	    private int rear;
	    private int size;
	    private int capacity;

	    public ArrayQueue(int capacity) {
	        this.capacity = capacity;
	        arr = new int[capacity];
	        front = 0;
	        rear = -1;
	        size = 0;
	    }

	    public void enqueue(int value) {
	        if (size == capacity)
	            throw new RuntimeException("Queue is full");

	        rear = (rear + 1) % capacity;
	        arr[rear] = value;
	        size++;
	    }

	    public int dequeue() {
	        if (isEmpty())
	            throw new RuntimeException("Queue is empty");

	        int value = arr[front];
	        front = (front + 1) % capacity;
	        size--;
	        return value;
	    }

	    public int peek() {
	        if (isEmpty())
	            throw new RuntimeException("Queue is empty");
	        return arr[front];
	    }

	    public boolean isEmpty() {
	        return size == 0;
	    }
}
