package queue.link;

import queue.QueueEmptyException;

public class TestLinkedQueue {
    public static void main(String[] args) {
        QueueLinked queue = new QueueLinked();

        // 入队
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        System.out.println("入队10,20,30后队列：");
        queue.traverse();

        System.out.println("队列长度：" + queue.getsize());
        System.out.println("队首元素peek：" + queue.peek());

        // 出队
        try {
            System.out.println("出队元素：" + queue.dequeue());
        } catch (QueueEmptyException e) {
            e.printStackTrace();
        }
        System.out.println("出队一个之后队列：");
        queue.traverse();

        System.out.println("队列长度：" + queue.getsize());
        System.out.println("队首元素peek：" + queue.peek());

        // 继续入队
        queue.enqueue(40);
        System.out.println("入队40后队列：");
        queue.traverse();

        // 连续出队直到清空
        try {
            queue.dequeue();
            queue.dequeue();
            queue.dequeue();
        } catch (QueueEmptyException e) {
            System.out.println("异常：" + e.getMessage());
        }
        System.out.println("清空后队列：");
        queue.traverse();
        System.out.println("是否为空：" + queue.isEmpty());
    }
}