import linkstack.Stack;
import linkstack.StackLinked;

import java.util.Iterator;
import java.util.LinkedList;

public class PreOrderByStack {
    public static void main(String[] args) {
        CreatTree ct = new CreatTree();
        char[] arr = "AB#D##C##".toCharArray();
        TreeNode root = ct.createTree(arr);
        preOrderTraverse(root);

    }

    public static  void preOrderTraverse(TreeNode rt) {
        if (rt==null) return;
        TreeNode p=rt;
        Stack s= new StackLinked() ;
        LinkedList list=new LinkedList ();
        while (p!=null) {
            while (p != null) {//向左走到尽头
                 list.add(p);//访问根
                 if (p.right != null) {
                    s.push(p.right);    //右子树根结点入栈
                }
                p = p.left;
            }
            if (!s.isEmpty()) {
                p = (TreeNode) s.pop();
            }
        }
        Iterator it= list.iterator();
        while(it.hasNext()){
            TreeNode node = (TreeNode) it.next();
            System.out.println(node.data+"   ");
        }
    }

}
