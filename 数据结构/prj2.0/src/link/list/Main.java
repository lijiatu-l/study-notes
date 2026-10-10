package link.list;

public class Main {
    public static void main(String[] args) {
        //构造方法中new了head
        StuLinkList sll = new StuLinkList();
        //先准备一个学生信息
        Student st = new Student("1","zhangsan");
        //再准备一个结点
        StuNode s=new StuNode(st);
        //将结点插入到头指针的后边
        //链表的指针是封装的，所以需要get
        sll.insertAfter(sll.head,s);
        //将上面的操作综合起来写代码
        sll.insertAfter(sll.head,new StuNode(new Student("2","lisi")));
        sll.insertAfter(sll.head,new StuNode(new Student("3","wangwu")));
        sll.insertAfter(new StuNode(new Student("6","lisi")),
                new StuNode(new Student("4","zhaoliu")));
        sll.traverse();

    }
}
