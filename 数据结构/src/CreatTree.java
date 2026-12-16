public class CreatTree {
     int index = 0; // 全局指针index，指向当前读到的字符

     TreeNode createTree(char[] arr) {
        char ch = arr[index++];
        if (ch == '#') {
            return null;
        } // 空，递归终止
        TreeNode node = new TreeNode(ch);
        node.left = createTree(arr);  // 递归建左
        node.right = createTree(arr); // 递归建右
        return node;
    }
    public void preOrder(TreeNode root){
        if(root == null){    return; }
        System.out.print(root.data+"    ");
        preOrder(root.left);
        preOrder(root.right);
    }

    public void inOrder(TreeNode root){
       //利用递归中序遍历二叉树
        if(root == null){    return; }
        inOrder(root.left);
        System.out.print(root.data+"    ");
        inOrder(root.right);
    }

    public void postOrder(TreeNode root){
        if(root == null){    return; }
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data+"    ");
    }

    public static void main(String[] args) {
        CreatTree ct = new CreatTree();
        char[] arr = "ABD##E##CF#G### ".toCharArray();   //ABD##E##CF#G###      "AB#D##C##".
        TreeNode root = ct.createTree(arr);
        System.out.print("先序遍历结果：");
        ct.preOrder(root);
        System.out.print("中序遍历结果：");
        ct.inOrder(root);
        System.out.print("后序遍历结果：");
        ct.postOrder(root);
    }
}
