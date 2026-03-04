public class Pair <K,V> {
    private K first;
    private V second;

    //constructor
    public Pair(K first, V second) {
        this.first = first;
        this.second = second;
    }

    //getters
    public K getFirst() {
        return first;
    }
    public V getSecond() {
        return second;
    }

    //setters
    public void setFirst(K first) {
        this.first = first; 
    }
    public void setSecond(V second) {
        this.second = second;
    }

    //toString
    @Override
    public String toString() {
        return "(" + first + ", " + second + ")";
    }

    //equals
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Pair<?, ?> other = (Pair<?, ?>) obj;
        return first.equals(other.first) && second.equals(other.second);
    }

    //hashCode
    @Override
    public int hashCode() {
        if (first == null || second == null) {
            return 0;
        }
        return first.hashCode() + second.hashCode();
    }
}
