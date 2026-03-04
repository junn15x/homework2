import java.util.ArrayList;

public class GenericStack<T> {
    private ArrayList<T> stack;

    //constructor
    public GenericStack() {
        this.stack = new ArrayList<>();
    }

    //adds to top
    public void push(T item) {
        if (item == null) {
            System.out.println("ERROR");
            return;
        }
        stack.add(item);
    }

    //removes and returns top
    public T pop() {
        if (stack.isEmpty()) {
            System.out.println("ERROR");
            return null;
        }
        return stack.remove(stack.size() - 1);
    }

    //returns top without removing
    public T peek() {
        if (stack.isEmpty()) {
            System.out.println("ERROR");
            return null;
        }
        return stack.get(stack.size() - 1);
    }


    //check if empty
    public boolean isEmpty() {
        return stack.isEmpty();
    }

    //return size
    public int size() {
        return stack.size();
    }

    //clears stack
    public void clear() {
        stack.clear();
    }
}
