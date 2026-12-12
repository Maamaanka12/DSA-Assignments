package Stacks.ArrayStacks;

import java.util.Arrays;

public class ArrayStack<T> {
    private final static int CAPACITY = 2;
    private int top;
    private T[] stack;

    ArrayStack() {
//        top = 0;
//        stack =(T[]) new Object[CAPACITY];
        this(CAPACITY);
    }

    ArrayStack(int initialCapacity) {
        top = 0;
        stack = (T[]) new Object[initialCapacity];
    }

    //operations
    //push
    void push(T element) {
        if (size() == stack.length)  //full
            expandCapacity();
//        stack[top++] = element;
        stack[top] = element;
        top++;
    }

    //expand Capacity
    private void expandCapacity() {
        stack = Arrays.copyOf(stack, stack.length * 2);
    }

    //pop
    T pop() {
        if (isEmpty()) {
            System.out.println("The stack is Empty");
            return null;
        }
        top--;
        T removedElement = stack[top];
        stack[top] = null;
        return removedElement;
    }

    //peek
    T peek() {
        if (isEmpty()) {
            System.out.println("The stack is Empty");
            return null;
        }
        return stack[top - 1];

    }

    //isEmpty
    boolean isEmpty() {
        return top == 0;
    }

    //size
    int size() {
        return top;
    }

    void displayElements(){
        for(int i =0; i < top; i++){
            System.out.println(stack[i]);
        }
    }
}
