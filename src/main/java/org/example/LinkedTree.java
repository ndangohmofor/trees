package org.example;

public class LinkedTree {
    class Node {
        private int key;
        private LList<Integer> data;
        private Node left;
        private Node right;

        public Node(){}
        public Node(int key, Node left, Node right){
            this.key = key;
            this.left = left;
            this.right = right;
        }
    }

    private Node root;

    public void preorderPrint(){
        if (this.root != null){
            preorderPrintTree(root);
        }
        System.out.println();
    }

    public void postorderPrint(){
        if (this.root != null){
            postorderPrintTree(root);
        }
        System.out.println();
    }

    private static void preorderPrintTree(Node root){
        System.out.print(root.key + " -> ");
        if (root.left != null){
            preorderPrintTree(root.left);
        }
        if (root.right != null){
            preorderPrintTree(root.right);
        }
    }

    private static void postorderPrintTree(Node root){
        if (root.left != null){
            postorderPrintTree(root.left);
        }
        if (root.right != null){
            postorderPrintTree(root.right);
        }
        System.out.print(root.key + " -> ");
    }
}
