package seq.list;

public class StuSeqList {
    //一维数组进行多个学生的管理：线性表的顺序存储
    private Student[] students;
    private int maxLength;
    private int length;            //当前线性表的长度
    //基本操作1：初始化,根据用户的需要为一维数组分配空间
    public void initate(int maxLength){
        this.maxLength = maxLength;
        students = new Student[maxLength];
    }
    //基本操作2：Insert(i,x)  插入：在线性表L中的第i个元素之前插入数据元素x。线性表L的长度增加1
    public boolean insert(int index, Student student){
        //确定位置，下标范围必须在0---length之间，不能超过最大长度
        if(index<0 || index>length){
            System.out.println("插入位置不正确！");
            return false;
        }
        if(length>=maxLength){
            System.out.println("线性表已满，无法插入！");
            return false;
        }
        //将最后一个元素后移，再将倒数第二个后移。。。。。直到插入位置的元素后移
       for(int i = length; i>index; i--){
           students[i] = students[i-1];
       }
       students[index] = student;
       length++;
       return true;
    }
    //基本操作7：Traverse()   遍历：依次输出线性表L 中的每一个数据元素。
    public void traverse(){
        for(int i = 0; i<length; i++){
            System.out.println(students[i]);//需要重写Student类的toString方法
        }
    }

}
