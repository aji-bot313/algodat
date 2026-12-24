package algodat.tree;

import java.util.*;

public class BinaryTree {
    public TreeNode root;

    public void insert(int d) {
        TreeNode n = new TreeNode(d);
        if (root == null) {
            root = n;
            return;
        }
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            TreeNode c = q.poll();
            if (c.left == null) {
                c.left = n;
                return;
            }
            if (c.right == null) {
                c.right = n;
                return;
            }
            q.add(c.left);
            q.add(c.right);
        }
    }

    public void inorder(TreeNode n) {
        if (n != null) {
            inorder(n.left);
            System.out.print(n.data + " ");
            inorder(n.right);
        }
    }

    public void preorder(TreeNode n) {
        if (n != null) {
            System.out.print(n.data + " ");
            preorder(n.left);
            preorder(n.right);
        }
    }

    public void postorder(TreeNode n) {
        if (n != null) {
            postorder(n.left);
            postorder(n.right);
            System.out.print(n.data + " ");
        }
    }

    public void levelOrder() {
        if (root == null) {
            return;
        }
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            TreeNode c = q.poll();
            System.out.print(c.data + " ");
            if (c.left != null) {
                q.add(c.left);
            }
            if (c.right != null) {
                q.add(c.right);
            }
        }
    }
}
