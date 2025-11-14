package org.example;

public class LinkedTree {
    class Node {
        private int key;
        private LList data;
        private Node left;
        private Node right;

        public Node(){}
        public Node(int key, Node left, Node right){
            this.key = key;
            this.left = left;
            this.right = right;
        }
    }
}
