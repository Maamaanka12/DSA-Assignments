package Stacks.LinkedStacks;

public class Main {
    static void main() {
        LinkedStack<String> names = new LinkedStack<>();
        names.push("mohamed");
        names.push("omar");
        names.push("gedi");
        names.push("gedi");
        names.push("gedi");
//        names.pop();
        System.out.println("last element: " + names.peek());
        System.out.println("isEmpty: " + names.isEmpty());
        System.out.println("size: " + names.size());

        names.displayElements();
    }
}
