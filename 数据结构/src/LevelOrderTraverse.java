import queue.*;

import java.util.Iterator;
import java.util.LinkedList;

//层次遍历二叉树
public class LevelOrderTraverse {
    public static void levelOrderTraverse(TreeNode rt) {
        if (rt == null) return;
        QueueArray q = new QueueArray();
        LinkedList list=new LinkedList ();
        q.enqueue(rt);   //根结点入队
        while (!q.isEmpty()) {
            TreeNode p = (TreeNode)q.dequeue();
            list.add(p);            //访问队首结点 p
            if (p.left!=null)
                 q.enqueue(p.left);    //非空左右孩子依次入队
            if (p.right!=null)
                q.enqueue(p.right);
        }
        Iterator it= list.iterator();
        while(it.hasNext()){
            TreeNode node = (TreeNode) it.next();
            System.out.print(node.data+"   ");
        }
    }

    public static void main(String[] args) {
        CreatTree ct = new CreatTree();
        char[] arr = "ABD##E##CF#G###".toCharArray();
        TreeNode root = ct.createTree(arr);
        levelOrderTraverse(root);
    }

}
