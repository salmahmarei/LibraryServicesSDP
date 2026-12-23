package library.facade;

import java.util.ArrayList;
import java.util.List;
import library.state.LibraryItem;

/** FACADE - Subsystem. Stores the items. */
class Catalog {

    private final List<LibraryItem> items = new ArrayList<>();

    void add(LibraryItem item) {
        if (items.stream().anyMatch(i -> i.getId().equals(item.getId()))) {
            throw new IllegalStateException("Item " + item.getId() + " already exists");
        }
        items.add(item);
    }

    LibraryItem find(String id) {
        return items.stream().filter(i -> i.getId().equals(id)).findFirst()
                .orElseThrow(() -> new IllegalStateException("No item with ID " + id));
    }

    /** An empty word finds everything. */
    List<LibraryItem> search(String word) {
        return items.stream()
                .filter(i -> i.getTitle().toLowerCase().contains(word.toLowerCase())).toList();
    }
}
