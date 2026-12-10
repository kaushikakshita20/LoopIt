
package utility;

import java.util.ArrayList;
import java.util.List;

public class CollectionManager<T> {

    private final List<T> items = new ArrayList<>();

    // Adds an item of the specified type
    public void addItem(T item) {
        items.add(item);
    }

    // Returns a copy of the stored collection
    public List<T> getItems() {
        return new ArrayList<>(items);
    }

    // Displays a collection of any type
    public static <E> void displayItems(List<E> items) {
        for (E item : items) {
            System.out.println(item);
        }
    }
    public static <E extends Comparable<E>> List<E> sortItems(List<E> items) {
        List<E> sortedItems = new ArrayList<>(items);
        sortedItems.sort(null);
        return sortedItems;
    }
}
