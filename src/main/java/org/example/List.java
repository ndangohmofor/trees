package org.example;

public interface List<T> {
    T getItem(int i);
    boolean addItem(T item, int i);
    T removeItem(int i);
    int length();
    boolean isFull();
    ListIterator<T> iterator();
}
