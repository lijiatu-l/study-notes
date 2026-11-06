package queue.seq;

import queue.QueueEmptyException;

public class seqQueue {
    // 数组容量
    private final int MAXSIZE = 5;
    private int[] data;
    // front 队头下标，rear队尾下标
    public int front;
    public int rear;

    // 构造方法，初始化队列
    public seqQueue() {
        data = new int[MAXSIZE];
        front = 0;
        rear = 0;
    }

    // 判断队列是否为空
    public boolean isEmpty() {
        return front == rear;
    }

    // 判断队列是否满
    public boolean isFull() {
        return rear == MAXSIZE;
    }

    // 入队
    public boolean enqueue(int e) {
        if (isFull()) {
            System.out.println("队列已满，无法入队");
            return false;
        }
        data[rear] = e;
        rear++;
        return true;
    }

    // 出队，返回出队元素
    public int dequeue() throws QueueEmptyException {
        if (isEmpty()) {
            throw new QueueEmptyException("队列为空，不能出队");
        }
        int val = data[front];
        front++;
        return val;
    }

    // 遍历输出队列所有元素
    public void traverse() {
        if (isEmpty()) {
            System.out.println("队列为空");
            return;
        }
        for (int i = front; i < rear; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }
}