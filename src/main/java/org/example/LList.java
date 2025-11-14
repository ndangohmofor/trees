package org.example;

import java.util.NoSuchElementException;

public class LList <T> implements List<T> {
    private static class Node<T> {
        private final T item;
        private Node<T> next;

        private Node(T item, Node<T> next){
            this.item = item;
            this.next = next;
        }
    }

    private final Node<T> head;
    private int length;

    public LList(){
        this.head = new Node<T>(null, null);
        this.length = 0;
    }

    public  LList(T[] initItems){
        this.head = new Node<T>(null, null);

        Node<T> prevNode = head;

        for (int i =0; i < initItems.length; i++){
            Node<T> nextNode = new Node<T>(initItems[i], null);
            prevNode.next = nextNode;
            prevNode = nextNode;
        }

        this.length = initItems.length;
    }

    public  int length(){
        return this.length;
    }

    public boolean isFull(){
        return false;
    }

    private Node<T> getNode(int i){
        Node<T> trav = this.head;
        int travIndex = -1;

        while(travIndex < i){
            travIndex++;
            trav = trav.next;
        }
        return trav;
    }

    public T getItem(int i){
        if (i < 0 || i > this.length){
            throw  new IndexOutOfBoundsException();
        }

        Node<T> n = this.getNode(i);
        return n.item;
    }

    public boolean addItem(T item, int i){
        if (item == null | i < 0 || i > this.length){
            throw new IllegalArgumentException();
        }

        Node<T> newNode = new Node<>(item, null);
        Node<T> prevNode = this.getNode(i -1);
        newNode.next = prevNode.next;
        prevNode.next = newNode;

        this.length++;
        return  true;
    }

    public T removeItem(int i){
        if (i < 0 || i > this.length){
            throw new IllegalArgumentException();
        }

        Node<T> prevNode = this.getNode(i - 1);
        T removed = prevNode.next.item;
        prevNode.next = prevNode.next.next;

        this.length--;
        return removed;
    }

    public boolean removeAll(T item){
        return this.removeAllHelper(item, head) > 0;
    }

    private int removeAllHelper(T item, Node<T> node){
        Node<T> trav = node.next;
        if (trav == null){
            return 0;
        }
        if (trav.item.equals(item)){
            node.next = trav.next;
            int rest = this.removeAllHelper(item, node);
            return 1 + rest;
        } else {
            return this.removeAllHelper(item, trav);
        }
    }

    public String toString(){
        String str = "{";

        Node<T> trav = head.next;
        while (trav != null){
            str = str + trav.item;
            if (trav.next != null){
                str = str + ",";
            }
            trav = trav.next;
        }
        str = str + "}";
        return str;
    }

    public  ListIterator<T> iterator(){
        return new LListIterator();
    }

    private class LListIterator implements ListIterator<T>{
        private Node<T> nextNode;

        public LListIterator(){
            this.nextNode = head.next;
        }

        public  boolean hasNext(){
            return nextNode != null;
        }

        public T next(){
            if (nextNode == null){
                throw new NoSuchElementException();
            }

            T item = nextNode.item;
            nextNode = nextNode.next;
            return item;
        }
    }
}
