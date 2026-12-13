package Stacks.LinkedStacks;

public class LinkedStack<T> {
    private int count;
    private Node<T> top; //head // front

    LinkedStack() {
        count = 0;
        top = null;
    }

    //operations
    //push
    public void push(T element) {
        //1.create new node , set element
        Node<T> temp = new Node<>(element);
        //2.set next
        temp.setNext(top);
        //3. update top
        top = temp;
        //4. increment count
        count++;
    }

    //pop
    public T pop() {
        if (isEmpty()) {
            System.out.println("The stack is Empty!");
            return null;
        }
        T removedElement = top.getElement();
        top = top.getNext();
        count--;
        return removedElement;
    }

    //peek
    public T peek() {
        if (isEmpty()) {
            System.out.println("The stack is Empty!");
            return null;
        }
        return top.getElement();
    }

    //isEmpty
    public boolean isEmpty() {
        return count == 0;  // top == null
    }

    //size
    public int size() {
        return count;
    }

    //displayElements
    public void displayElements() {
        Node<T> currentAddress = top;
        while (currentAddress != null) {
            System.out.println(currentAddress.getElement());
            currentAddress = currentAddress.getNext();
        }
    }

    // search element in the linkedStack
    //a - found or not found
    //b - found (how many times)
    //your code.......
}
