package algodat.tree;

public class BinarySearchTree {
    public TreeNode root;

    public void insert(int d) {
        root = ins(root, d);
    }

    TreeNode ins(TreeNode n, int d) {
        if (n == null) {
            return new TreeNode(d);
        }
        if (d < n.data) {
            n.left = ins(n.left, d);
        } else if (d > n.data) {
            n.right = ins(n.right, d);
        }
        return n;
    }

    public boolean search(int d) {
        TreeNode c = root;
        while (c != null) {
            if (d == c.data) {
                return true;
            }
            c = d < c.data ? c.left : c.right;
        }
        return false;
    }

    public int findMin() {
        if (root == null) {
            throw new IllegalStateException("Tree is empty");
        }
        TreeNode c = root;
        while (c.left != null) {
            c = c.left;
        }
        return c.data;
    }

    public int findMax() {
        if (root == null) {
            throw new IllegalStateException("Tree is empty");
        }
        TreeNode c = root;
        while (c.right != null) {
            c = c.right;
        }
        return c.data;
    }

    public void delete(int d) {
        root = del(root, d);
    }

    TreeNode del(TreeNode n, int d) {
        if (n == null) {
            return null;
        }
        if (d < n.data) {
            n.left = del(n.left, d);
        } else if (d > n.data) {
            n.right = del(n.right, d);
        } else {
            if (n.left == null) {
                return n.right;
            }
            if (n.right == null) {
                return n.left;
            }
            TreeNode m = n.right;
            while (m.left != null) {
                m = m.left;
            }
            n.data = m.data;
            n.right = del(n.right, m.data);
        }
        return n;
    }

    public void inorder(TreeNode n) {
        if (n != null) {
            inorder(n.left);
            System.out.print(n.data + " ");
            inorder(n.right);
        }
    }
}
