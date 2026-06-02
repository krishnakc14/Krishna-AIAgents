public static void main(String[] args) {
    TreeNode root = new TreeNode(1);
    root.right = new TreeNode(2);
    root.right.left = new TreeNode(3);

    List<Integer> result = inorderTraversal(root);
    System.out.println(result); // Output: [1, 3, 2]
}

public static List<Integer> inorderTraversal(TreeNode root) {
    
}