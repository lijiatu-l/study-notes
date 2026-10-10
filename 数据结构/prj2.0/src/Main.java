import seq.list.*;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
        //TIP 当文本光标位于高亮显示的文本处时按 <shortcut actionId="ShowIntentionActions"/>
        // 查看 IntelliJ IDEA 建议如何修正。
        StuSeqList list =new StuSeqList();
        list.initate(20);
        list.insert(0,new Student("001","张三"));
        list.insert(8,new Student("002","李四"));
        list.insert(1,new Student("003","王五"));
        list.insert(0,new Student("004","赵六"));
        list.insert(3,new Student("005","钱七"));
        list.traverse();

    }
}
/**
 * 1.新建项目prj2.0(注意工作空间）
 * 2.src新建文件夹（软件包）seq.list
 * 3.文件夹下新建类  Student
 * 4.基于Student建立线性表类StuSeqList，在此类中实现线性表的基本操作
 * 5.一起完成线性表的初始化、插入、遍历功能
 * 6.课后作业：1.智能课堂测试题  2.完成课上编码  3.自己实现删除功能
 */