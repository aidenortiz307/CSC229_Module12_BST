package com.mycompany.csc229_bst_example;
/**
 *
 * @author MoaathAlrajab
 */
import java.util.LinkedList;
import java.util.Queue;

public class BinarySearchTree {
    private BstNode root;

    public boolean isEmpty() {
        return (this.root == null);
    }

    public void insert(Integer data) {

        System.out.print("[input: " + data + "]");
        if (root == null) {
            this.root = new BstNode(data);
            System.out.println(" -> inserted: " + data);
            return;
        }
        insertNode(this.root, data);
        System.out.print(" -> inserted: " + data);
        System.out.println();
    }

    private BstNode insertNode(BstNode root, Integer data) {

        BstNode tmpNode = null;
        System.out.print(" ->" + root.getData());
        if (root.getData() >= data) {
            System.out.print(" [L]");
            if (root.getLeft() == null) {
                root.setLeft(new BstNode(data));
                return root.getLeft();
            } else {
                tmpNode = root.getLeft();
            }
        } else {
            System.out.print(" [R]");
            if (root.getRight() == null) {
                root.setRight(new BstNode(data));
                return root.getRight();
            } else {
                tmpNode = root.getRight();
            }
        }
        return insertNode(tmpNode, data);
    }

    public void inOrderTraversal() {
        doInOrder(this.root);
    }

    private void doInOrder(BstNode root) {

        // Print left, node, then right.
        if (root == null) return;
        doInOrder(root.getLeft());
        System.out.print(root.getData() + " ");
        doInOrder(root.getRight()); 
    }
        public void preOrderTraversal() {
        doPreOrder(this.root);
         
    }

    private void doPreOrder(BstNode node) {
        // Print node, left, then right.
        if (node == null) return;
        System.out.print(node.getData() + " ");
        doPreOrder(node.getLeft());
        doPreOrder(node.getRight());
    }

    public Integer findHeight() {

        return height(root);
    }

    

    private int height(BstNode node) {
        // Count edges. Empty tree is -1; a leaf is 0.
        if (node == null) return -1;
        return 1 + Math.max(height(node.getLeft()), height(node.getRight()));
    }

    public int getDepth(BstNode node) {
        if (node == null) return -1;
        BstNode current = root;
        int depth = 0;
        // Count steps from the root to this node.
        while (current != null) {
            if (current == node) return depth;
            if (node.getData() <= current.getData()) {
                current = current.getLeft();
            } else {
                current = current.getRight();
            }
            depth++;
        }
        return -1;
    }
    
   public void print() {
       System.out.println("\n==== BST Print ===== \n");
        print("", root, false);
        
    }


    private void print(String prefix, BstNode node, boolean isLeft) {
        // Print the tree sideways.
        if (node == null) return;
        print(prefix + (isLeft ? "|   " : "    "), node.getRight(), false);
        System.out.println(prefix + (isLeft ? "\\-- " : "/-- ") + node.getData());
        print(prefix + (isLeft ? "    " : "|   "), node.getLeft(), true);
    }
}
