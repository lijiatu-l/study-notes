import linkstack.Stack;
import linkstack.StackLinked;

import java.util.Iterator;
import java.util.LinkedList;

public class PostOrderByStack {
    public static void main(String[] args) {
        CreatTree ct = new CreatTree();
        char[] arr = "ABD##E##CF#G### ".toCharArray();  //  ABD##E##CF#G###      AB#D##C##
        TreeNode root = ct.createTree(arr);
        System.out.print("后序遍历结果：");
        postOrderTraverse(root);

    }

    public static  void postOrderTraverse(TreeNode rt) {
        if (rt==null) return;
        TreeNode p=rt;
        Stack s= new StackLinked() ;
        LinkedList list=new LinkedList ();
        while (p!=null  || !s.isEmpty()) {
            while (p != null) {//先左后右不断深入走到尽头
                s.push(p);  //根入栈
                if( p.left!=null ) p = p.left;
                else p = p.right;
            }
            if (!s.isEmpty()) {
                p = (TreeNode) s.pop();  //取出栈顶根结点
                list.add(p);//将栈顶根放入list
            }
            //满足条件：栈顶根结点右子树已经访问完毕，应出栈访问根结点
            while (!s.isEmpty() && ((TreeNode)s.peek()).right==p) {
                p = (TreeNode) s.pop();  //取出栈顶根结点
                list.add(p);//将栈顶根放入list
            }
            //转向栈顶根结点的右子树继续后序遍历
            if (!s.isEmpty())
                p = ((TreeNode) s.peek()).right;  //转向栈顶根结点的右子树继续后序遍历
            else p=null;
        }
        Iterator it= list.iterator();
        while(it.hasNext()){
            TreeNode node = (TreeNode) it.next();
            System.out.print(node.data+"   ");
        }
    }

}
