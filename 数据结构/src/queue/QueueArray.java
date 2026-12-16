package queue;
import queue.*;
//通过数组实现一个循环的队列
public class QueueArray implements Queue {
    private final int MAXSIZE=50;
    private Object[] data;
    int front;
    int rear;
    //初始化队列
    public QueueArray() {
        data=new Object[MAXSIZE];
        front=-1;
        rear=-1;
    }
    @Override
    public int getSize() {
        //循环队列.如果不空，1.front<=rear;  rear-front+1
        // 2.front>rear   rear-front+1+MAXSIZE
        if(isEmpty()) return 0;
        else {
            if(front<=rear) return rear-front+1;
            else  return rear-front+1+MAXSIZE;
        }
       //     return (rear-front+1+MAXSIZE)%MAXSIZE;//bug
    }
    @Override
    public boolean isEmpty() {
        return front==-1;
    }
    //入队：1.考虑满队，2.考虑空队，3.一般情况，判断是否假溢出
    @Override
    public void enqueue(Object e) {
        //判断是否满队

        if(getSize()>=MAXSIZE){
            System.out.println("队已满，无法入队");
            return;
        }
        //判断是否空队
        if(isEmpty()){
            front=0;
            rear=0;
        }else{
            rear=(rear+1)%MAXSIZE;//如果有假溢出，rear==MAXSIZE，但队列未满
        }
        data[rear]=e;
        System.out.println(e+"入队成功");
    }
    @Override
    public Object dequeue() throws QueueEmptyException {
        //1.考虑空队  2.如果只有一个元素，出对后恢复空队  3.一般情况，考虑假溢出问题
        if(isEmpty()){
            throw new QueueEmptyException("队为空，无法出队");
        }
        //一般情况，先保存队头元素e
        Object e = data[front];
        //如果只有一个元素，恢复空队front=rear=-1
        if(getSize()==1){
            front=-1;
            rear=-1;
        }else  front=(front+1)%MAXSIZE;  //考虑假溢出，循环队列
        System.out.println(e+"出队成功");
        return e;
    }

    @Override
    public Object peek() throws QueueEmptyException {
        return null;
    }
    //遍历
    public void traverse(){
        if(isEmpty()){
            System.out.println("队为空，无法遍历");
            return;
        }
        //利用一个变量i控制循环次数，由getSize决定
        //j控制从队头到队尾的下标
        for(int i=0,j=front;i<getSize();i++,j++){
            if(j>=MAXSIZE) j=j%MAXSIZE;
            System.out.print(data[j]+" ");
        }
        System.out.println();
    }
}
