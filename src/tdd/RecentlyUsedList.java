package tdd;

public class RecentlyUsedList<T> {
    private java.util.LinkedList<T> items = new java.util.LinkedList<>();

    public int getSize() {
        return items.size();
    }

    public T get(int index) {
        return items.get(index);
    }

    public void add(T item) {
        if (items.contains(item)) {
            items.remove(item);
        }
        items.addFirst(item);
    }
}