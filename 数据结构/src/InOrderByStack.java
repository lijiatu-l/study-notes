import linkstack.Stack;
import linkstack.StackLinked;

import java.util.Iterator;
import java.util.LinkedList;

public class InOrderByStack {
    public static void main(String[] args) {
        CreatTree ct = new CreatTree();
        char[] arr = "ABD##E##CF#G### ".toCharArray();  //  ABD##E##CF#G###      AB#D##C##
        TreeNode root = ct.createTree(arr);
        System.out.print("中序遍历结果：");
        inOrderTraverse(root);

    }

    public static  void inOrderTraverse(TreeNode rt) {
        if (rt==null) return;
        TreeNode p=rt;
        Stack s= new StackLinked() ;
        LinkedList list=new LinkedList ();
        while (p!=null  || !s.isEmpty()) {
            while (p != null) {//向左走到尽头
                s.push(p);  //根入栈
                p = p.left;
            }
            if (!s.isEmpty()) {
                p = (TreeNode) s.pop();  //取出栈顶根结点
                list.add(p);//将栈顶根放入list
                p = p.right;    //转向右子树进行遍历
            }
        }
        Iterator it= list.iterator();
        while(it.hasNext()){
            TreeNode node = (TreeNode) it.next();
            System.out.print(node.data+"   ");
        }
    }

}
