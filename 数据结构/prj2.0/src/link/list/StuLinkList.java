package link.list;
//单链表
public class StuLinkList {
    StuNode head;
    public StuLinkList(){
        head = new StuNode();
    }
    //后插入
    public boolean insertAfter(StuNode p, StuNode s){
        //如果p时head结点，直接在head后边插入
        if(p==head){
            s.setNext(head.getNext());//s.next=head.next
            head.setNext(s);//head.next=s
            return true;
        }
        //1,确定p变量，在链表中数据域相同的结点位置
        StuNode t = head.getNext();
        //循环比较当前指针t所指向的结点和参数p的数据域（学生）是否是同一个
        while(t!=null){
            if(t.equals(p)){  //已经重写了结点StuNode类的equals方法
                p=t;
                break;
            }
            t = t.getNext();
        }
        //如果没找到，t==null
        if(t==null){
            System.out.println("没有找到要插入的位置");
            return false;
        }
        //2.插入
        s.setNext(p.getNext());//s.next=p.next
        p.setNext(s);//p.next=s
        return true;
    }
    //遍历链表
    public void traverse(){
        StuNode p = head.getNext();
        while(p!=null){
            System.out.println(p.getData());//Student的同String重写
            p = p.getNext();//指针后挪  p=p.next
        }
    }
}
