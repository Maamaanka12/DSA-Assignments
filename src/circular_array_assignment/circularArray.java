package circular_array_assignment;

public class circularArray<T> {
 T[] Array;
 static final int ORIGINAL_CAPACITY = 4;
 private int head, tail,count;

    public circularArray() {
        this(ORIGINAL_CAPACITY);
    }

    public circularArray(int initial_capacity) {
        if(initial_capacity<=0){
            throw new IllegalArgumentException("Array size must be positive.");
            //System.out.println("wrong Array size ");
        }
        Array = (T[]) new Object [initial_capacity];
        head = tail = count = 0;
    }

//hand made operations
    //enqueue
    public void Enqueue(T element){
        if(element == null){
            System.out.println("please enter an element to add to the array");
            return;
            }
        if(isFull())
            Expand();

        Array[tail] = element;
        tail = (tail+1) % Array.length;
        count++;
        System.out.println(element+" added successfully!");
    }

    //Dequeue
    public T Dequeue(){
        if(isEmpty()) {
            System.out.println("queueu is already empty!!");
            return null;
        }

        T result = Array[head];

        Array[head] = null;

        head = (head + 1) % Array.length;
        count--;

        System.out.println(result+" removed successfully!");

        return result;
    }

    //first
    public void first(){
        if(isEmpty()) {
            System.out.println("queueu is already empty!!");
            return;
        }
        int current = head;
        System.out.println("First element is: " + Array[current]);
    }

    //size
    public int size(){
        return count;
    }

    //isEMpty
    public boolean isEmpty(){
        return count==0;
    }

    //isFull
    public boolean isFull(){
        return count == Array.length;
    }


    //reset all
    public void Reset() {
        for (int i = 0; i < Array.length; i++) {
            Array[i] = null;
        }

        head = tail = count = 0;
    }


    //expand
//    public void Expand(){
//        if(isFull()){
//            T[] newArray = (T[]) new Object[Array.length * 2];
//            for (int i = 0; i < Array.length; i++) {
//                newArray = (T[]) Array[i];
//            }

    // by me

    public void Expand() {
        T[] newArray = (T[]) new Object[Array.length * 2];

        for (int i = 0; i < count; i++) {
            int index = (head + i) % Array.length;
            newArray[i] = Array[index];
        }

        Array = newArray;
        head = 0;
        tail = count;
    }


    //display
    public void Display() {
        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        for (int i = 0; i < count; i++) {
            int index = (head + i) % Array.length;
            System.out.println("Element " + (i + 1) + " = " + Array[index]);
        }
    }


}
