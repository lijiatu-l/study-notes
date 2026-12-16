package linkstack;

public interface Stack {
    public  int  getSize();   //返回栈的大小
    public boolean isEmpty();   //判断栈是否为空
    public   void  push(Object  e);//数据元素e 入栈
    public  Object pop() throws StackEmptyException;//栈顶元素出栈
    public  Object peek() throws  StackEmptyException;//取栈顶元素
}
