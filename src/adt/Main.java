package adt;

public class Main {
	public static void main(String[] args) {

        System.out.println("=== Testing ArrayStack ===");
        ArrayStack arrayStack = new ArrayStack(5);
        arrayStack.push(10);
        arrayStack.push(20);
        arrayStack.push(30);
        System.out.println(arrayStack.pop());   // 30
        System.out.println(arrayStack.peek());  // 20

        System.out.println("\n=== Testing LinkedListStack ===");
        LinkedListStack linkedStack = new LinkedListStack();
        linkedStack.push(5);
        linkedStack.push(15);
        linkedStack.push(25);
        System.out.println(linkedStack.pop());  // 25
        System.out.println(linkedStack.peek()); // 15

        System.out.println("\n=== Testing ArrayQueue ===");
        ArrayQueue arrayQueue = new ArrayQueue(5);
        arrayQueue.enqueue(1);
        arrayQueue.enqueue(2);
        arrayQueue.enqueue(3);
        System.out.println(arrayQueue.dequeue()); // 1
        System.out.println(arrayQueue.peek());    // 2

        System.out.println("\n=== Testing LinkedListQueue ===");
        LinkedListQueue linkedQueue = new LinkedListQueue();
        linkedQueue.enqueue(100);
        linkedQueue.enqueue(200);
        linkedQueue.enqueue(300);
        System.out.println(linkedQueue.dequeue()); // 100
        System.out.println(linkedQueue.peek());    // 200
    }
}
