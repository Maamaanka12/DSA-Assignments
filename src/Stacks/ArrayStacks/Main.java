package Stacks.ArrayStacks;

public class Main {
    static void main() {
        ArrayStack<String > names = new ArrayStack<>(6);
        names.push("Ali");
        names.push("osman");
        names.push("gedi");

        names.displayElements();
        System.out.println("size: " + names.size());
    }
}
