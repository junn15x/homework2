import java.util.ArrayList;


public class GenericQueue <T> {
    private ArrayList<T> queue;

    //constructor
    public GenericQueue() {
        this.queue = new ArrayList<>();
    }

    //adds to back
    public void enqueue(T item) {
        if (item == null) {
            System.out.println("ERROR");
            return;
        }
        queue.add(item);
    }

    //removes and returns front
    public T dequeue() {
        if (queue.isEmpty()) {
            System.out.println("ERROR");
            return null;
        }
        return queue.remove(0);
    }

    //returns front wihtout removing
    public T peek() {
        if (queue.isEmpty()) {
            System.out.println("ERROR");
            return null;
        }
        return queue.get(0);
    }

    //checks if empty
    public boolean isEmpty() {
        return queue.isEmpty();
    }
    
    //returns size
    public int size() {
        return queue.size();
    }
}
