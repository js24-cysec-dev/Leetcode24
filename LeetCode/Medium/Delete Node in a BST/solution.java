class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {
        TreeNode current = root;
        TreeNode parent = null;

        while (current != null && current.val != key) {
            parent = current;
            if (key < current.val) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        if (current == null) {
            return root;
        }

        if (current.left != null && current.right != null) {
            TreeNode successorParent = current;
            TreeNode successor = current.right;

            while (successor.left != null) {
                successorParent = successor;
                successor = successor.left;
            }

            current.val = successor.val;
            current = successor;
            parent = successorParent;
        }

        TreeNode child = (current.left != null) ? current.left : current.right;

        if (parent == null) {
            return child;
        }

        if (current == parent.left) {
            parent.left = child;
        } else {
            parent.right = child;
        }

        return root;
    }
}
