package edu.gcu.cst239.askarov.chingiz.lab7;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * My methods for the student tasks. They return results and do not print anything.
 */
public class StudentWork {
    private StudentWork() { }

    /**
     * Sorts a copy of the items by category, then highest price first, then ID.
     *
     * @param items the catalog items, not changed
     * @return a new sorted list
     */
    public static List<CatalogItem> orderedByCategoryPriceAndId(List<CatalogItem> items) {
        List<CatalogItem> sorted = new ArrayList<>(items);
        sorted.sort(Comparator.comparing(CatalogItem::category)
                .thenComparing(CatalogItem::unitPrice, Comparator.reverseOrder())
                .thenComparingInt(CatalogItem::id));
        return sorted;
    }

    /**
     * Builds a map from item ID to item with a loop.
     *
     * @param items the catalog items
     * @return the items keyed by ID
     * @throws IllegalStateException when two items share an ID
     */
    public static Map<Integer, CatalogItem> indexByIdUsingLoop(List<CatalogItem> items) {
        Map<Integer, CatalogItem> byId = new HashMap<>();
        for (CatalogItem item : items) {
            if (byId.containsKey(item.id())) {
                throw new IllegalStateException("Duplicate item ID " + item.id());
            }
            byId.put(item.id(), item);
        }
        return byId;
    }
}
