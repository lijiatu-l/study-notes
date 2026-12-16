package linkstack;

public class TestStackLinked {
    public static void main(String[] args) {
        StackLinked stackLinked = new StackLinked();
        stackLinked.push(1);
        stackLinked.push(2);
        stackLinked.push(3);
        stackLinked.traverse(); //3 2 1
        System.out.println(stackLinked.pop());
        System.out.println(stackLinked.pop());
    }
}
