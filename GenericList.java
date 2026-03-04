import java.util.ArrayList;

public class GenericList<T> {
    private ArrayList<T> items;

    //constructor
    public GenericList() {
        this.items = new ArrayList<>();
    }

    //add item
    public void add(T item) {
        if (item == null) {
            System.out.println("ERROR");
            return;
        }
        items.add(item);
    }   

    //get item
    public T get(int index) {
        if (index < 0 || index >= items.size()) {
            System.out.println("ERROR");
            return null;
        }
        return items.get(index);
    }

    //remove item
    public boolean remove(T index) {
        if (index == null) {
            System.out.println("ERROR");
            return false;
        }
        return items.remove(index);
    }

    //return size
    public int size() {
        return items.size();
    }

    //check if empty
    public boolean isEmpty() {
        return items.isEmpty();
    }

    //clear list
    public void clear() {
        items.clear();
    }

    //checks if contains
    public boolean contains(T item) {
        if (item == null) {
            System.out.println("ERROR");
            return false;
        }
        return items.contains(item);
    }

    //returns copy
    public ArrayList<T> getAll() {
        return new ArrayList<>(items);
    }

    //adds all from other list
    public void addAll(ArrayList<T> other) {
        if (other == null) {
            System.out.println("ERROR");
            return;
        }
        items.addAll(other);
    }
    
    //adds from another generlicList
    public <U extends T> void addAll(GenericList<U> other){
        if (other == null) {
            System.out.println("ERROR");
            return; 
        }
        items.addAll(other.getAll());
    }

    
}
