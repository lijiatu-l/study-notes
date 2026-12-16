package linkstack;

//链栈
public class StackLinked implements Stack{
    private SLNode top; //栈顶指针
    private int size;
    public StackLinked() {
        top = null;  //空栈
        size = 0; //栈的大小
    }
    @Override
    public int getSize() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return top==null;
    }
    //入栈
    @Override
    public void push(Object e) {
        //根据参数生成一个结点e
        SLNode node = new SLNode(e, null);
        node.next = top;
        top=node;
        System.out.println(e+"成功入栈");
    }
    //出栈
    @Override
    public Object pop() throws StackEmptyException {
        if(isEmpty()){
            throw new StackEmptyException("栈为空,无元素可取");
        }
        Object e = top.data;
        top = top.next;
        size--;
        System.out.println(e+"成功出栈");
        return e;
    }

    @Override
    public Object peek() throws StackEmptyException {
        if(isEmpty()){
            throw new StackEmptyException("栈为空,无元素可取");
        }
        Object e = top.data;
        System.out.println(e+"成功取出");
        return e;
    }
    //从栈顶到栈底
    public void traverse(){
        SLNode p = top;
        while (p!=null){
            System.out.print(p.data+" ");
            p = p.next;
        }
        System.out.println();
    }
}
