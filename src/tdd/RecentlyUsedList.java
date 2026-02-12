package tdd;

public class RecentlyUsedList<T> {
    private java.util.LinkedList<T> items = new java.util.LinkedList<>();

    public int getSize() {
        return items.size();
    }
    public void add(T item) {
        items.addFirst(item);
    }

    public T get(int index) {
        return items.get(index);
    }
}