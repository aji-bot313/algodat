package algodat.demo;

import algodat.stack.*;

public class StackDemo {
    public static void main(String[] a) {
        run();
    }

    public static void run() {
        System.out.println("\n===== STACK DEMO (by Aijiazi) =====");
        LinkedStack s = new LinkedStack();
        s.push(10);
        s.push(20);
        System.out.println("Pop: " + s.pop());
        System.out.println("Infix A+B*(C-D) -> " + InfixToPostfix.convert("A+B*(C-D)"));
    }
}
