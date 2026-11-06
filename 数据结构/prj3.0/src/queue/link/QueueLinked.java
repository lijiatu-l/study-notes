package queue.link;

import queue.Queue;
import queue.QueueEmptyException;

public class QueueLinked implements Queue {
    private LQNode front;
    private LQNode rear;
    private int size;
    public QueueLinked() {
        front = new LQNode();
        rear = front;
        size = 0;
    }

    @Override
    public int getsize() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size==0;
    }

    @Override
    public void enqueue(Object e) {
        LQNode p=new LQNode(e);
        rear.next=p;
        rear=p;
        size++;
    }

    @Override
    public Object dequeue() throws QueueEmptyException {
        if (isEmpty()) {
            throw new QueueEmptyException("队列为空，无法出队");
        }
        LQNode p = front.next;
        Object e = p.data;
        front.next = p.next;
        if (size == 1) {
            rear = front;
        }
        size--;
        return e;
    }

    @Override
    public Object peek() throws QueueEmptyException {
        return null;
    }
    //遍历
    public void traverse() {
        LQNode p = front.next;
        while (p != null) {
            System.out.print(p.data + " ");
            p = p.next;
        }
        System.out.println();
    }
}