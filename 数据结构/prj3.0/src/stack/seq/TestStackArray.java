package stack.seq;

public class TestStackArray {
    public static void main(String[] args) {
        StackArray stackArray = new StackArray();
        stackArray.push(1);
        stackArray.push(2);
        stackArray.push(3);
        stackArray.traverse();
        System.out.println("出栈"+stackArray.pop());
        stackArray.traverse();
        System.out.println("栈顶元素"+stackArray.peek());
    }
}
