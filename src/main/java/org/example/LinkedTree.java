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

    public  void inorderPrint(){
        if (root != null){
            inorderPrintTree(root);
        }
        System.out.println();
    }

    private static void preorderPrintTree(Node node){
        System.out.print(node.key + " -> ");
        if (node.left != null){
            preorderPrintTree(node.left);
        }
        if (node.right != null){
            preorderPrintTree(node.right);
        }
    }

    private static void postorderPrintTree(Node node){
        if (node.left != null){
            postorderPrintTree(node.left);
        }
        if (node.right != null){
            postorderPrintTree(node.right);
        }
        System.out.print(node.key + " -> ");
    }

    private static void inorderPrintTree(Node node){
        if (node.left != null){
            System.out.print(node.key + " -> ");
        }
        System.out.print(node.key + " -> ");

        if (node.right != null){
            System.out.print(node.key + " -> ");
        }
    }
}
