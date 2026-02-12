package tdd;

public class RecentlyUsedList<T> {
    private java.util.LinkedList<T> items = new java.util.LinkedList<>();

    public int getSize() {
        return items.size();
    }
}