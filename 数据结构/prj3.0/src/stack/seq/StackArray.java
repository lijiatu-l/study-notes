package stack.seq;


public class StackArray implements Stack {
    private final int LEN = 10;
    private Object[] stack;
    private int top;

    public StackArray() {
        top = -1;
        stack = new Object[LEN];
    }

    @Override
    public int getSize() {
        return top + 1;
    }

    @Override
    public boolean isEmpty() {
        return top < 0;
    }

    //入栈
    @Override
    public void push(Object e) {
        //判断栈满
        if (top == LEN - 1) {
            System.out.println("栈满，无法入栈");
            return;
        }
        top++;
        stack[top] = e;
        return;
    }

    //出栈
    @Override
    public Object pop() throws StackEmptyException {
        if (isEmpty()) {
            throw new StackEmptyException("栈空，无法出栈");
        }
        Object o = stack[top];
        top--;
        return o;
    }

    //取栈顶元素
    @Override
    public Object peek() throws StackEmptyException {
        if (isEmpty()) {
            throw new StackEmptyException("栈空，无法出栈");
        }
        Object o = stack[top];
        return o;
    }

    //遍历栈
    public void traverse() {
        for (int i = 0; i < top + 1; i++) {
            System.out.print(stack[i] + " ");
        }
        System.out.println();
    }
}
