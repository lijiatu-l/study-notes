package link.list;

import java.util.Objects;

public class StuNode {
    private Student data;
    private StuNode next;//注意地址域的数据类型是结点
    public StuNode() {
        //两个属性值默认为null
    }
    //注意，结点的地址，是等着插入等操作时赋值为指向的后一个结点，所以这里默认为null
    public StuNode(Student data) {
        this.data = data;
    }

    public Student getData() {
        return data;
    }

    public void setData(Student data) {
        this.data = data;
    }

    public StuNode getNext() {
        return next;
    }

    public void setNext(StuNode next) {
        this.next = next;
    }
    //考虑，单链表插入中需要查找和参数p内容相同的结点，两个结点判断是否是同一个结点

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof StuNode stuNode)) return false;
        return Objects.equals(data, stuNode.data);
    }
}
