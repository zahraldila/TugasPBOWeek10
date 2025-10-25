import java.util.ArrayList;

public class ArrayStack<T> {  
    private ArrayList<T> items; 

    public ArrayStack() {
        items = new ArrayList<>();
    }

    // Push: add an item to the top of the stack
    public void push(T item) {
        items.add(item);
    }

    // Pop: remove and return the top item
    public T pop() {
        if (isEmpty()) {
            throw new RuntimeException("Underflow Error - Stack is empty");
        }
        return items.remove(items.size() - 1);
    }

    // isEmpty: check if the stack is empty
    public boolean isEmpty() {
        return items.isEmpty();
    }

    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return items.get(items.size() - 1);
    }

    // Main method to test
    public static void main(String[] args) {
        ArrayStack<Integer> stack = new ArrayStack<>(); // Integer stack example

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Pop: " + stack.pop());
        System.out.println("Pop: " + stack.pop());
        System.out.println("Is empty? " + stack.isEmpty());
    }
}
