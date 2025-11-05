import java.util.LinkedList;

public class Cache<T> {
    private final int n;
    private final LinkedList<T> items;

    public Cache(int n) {
        this.n = n;
        this.items = new LinkedList<>();

    }

    public void add(T item) {
        if (items.size() >= n){
            items.removeFirst(); 
        items.addLast(item);
        }
    }

    public boolean remove(T item) {
        return items.remove(item);
    }

    public boolean exists(T item) {
        return items.contains(item);
    }

    public T GetFirst() {
        return items.isEmpty() ? null :
    items.getFirst();
    }

    public T GetLast() {
        return items.isEmpty() ? null : items.getLast();
    }
    public T getItemByIndex(int i) {
        if(i < 0 || i >= items.size()){
            return null;
        }
        return items.get(i);
    }

}