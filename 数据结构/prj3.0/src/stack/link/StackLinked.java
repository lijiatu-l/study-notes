package stack.link;

import stack.seq.Stack;
import stack.seq.StackEmptyException;

public class StackLinked implements Stack {
    private SLNode top;
    private int size;
    public StackLinked() {
        top = null;
        size = 0;
    }
    @Override
    public int getSize() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size==0 ;//  top==null
    }
    //入栈
    @Override
    public void push(Object e) {
        SLNode node = new SLNode(e,null);
        node.next = top;  //SLNode node = new SLNode(e,top);
        top = node;
        size++;
    }
    //出栈
    @Override
    public Object pop() throws StackEmptyException {
        if(isEmpty()){
            throw new StackEmptyException("栈空，无法出栈");
        }
        Object o = top.data;
        top = top.next;
        size--;
        return o;
    }

    @Override
    public Object peek() throws StackEmptyException {
        if(isEmpty()){
            throw new StackEmptyException("栈空，无法出栈");
        }
        Object o = top.data;
        return o;
    }
    //遍历
    public void traverse(){
        SLNode p = top;
        while (p!=null){
            System.out.print(p.data+" ");
            p = p.next;
        }
        System.out.println();
    }

}
