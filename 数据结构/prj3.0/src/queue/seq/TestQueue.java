package queue.seq;

import queue.QueueEmptyException;

public class TestQueue {
    public static void main(String[] args) {seqQueue queue = new seqQueue();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        queue.traverse(); // 1 2 3

        try {
            System.out.println("出队:" + queue.dequeue());
        } catch (QueueEmptyException e) {
            e.printStackTrace();
        }
        queue.traverse(); // 2 3

        System.out.println("front:" + queue.front);
        System.out.println("rear:" + queue.rear);

        queue.enqueue(4);
        queue.enqueue(5); // 数组最后一个元素

        queue.traverse();
        System.out.println("front:" + queue.front);
        System.out.println("rear:" + queue.rear);
    }
}