package Iterators;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private List<Item> items = new ArrayList<>();

    public void addItem(Item item) {
        items.add(item);
    }

    public Iterator getIterator() {
        return new InventoryIterator();
    }

    private class InventoryIterator implements Iterator {
        private int index = 0;

        @Override
        public boolean hasNext() {
            return index < items.size();
        }

        @Override
        public Object next() {
            if (this.hasNext()) {
                return items.get(index++);
            }
            return null;
        }
    }
}
