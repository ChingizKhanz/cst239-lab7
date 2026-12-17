package edu.gcu.cst239.askarov.chingiz.lab7;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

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

    /**
     * Returns the names of in-stock items in a category, most stock first, then by name.
     *
     * @param items    the catalog items, not changed
     * @param category the category to match, case is ignored
     * @return the matching item names
     */
    public static List<String> availableInCategory(List<CatalogItem> items, String category) {
        return items.stream()
                .filter(item -> item.category().equalsIgnoreCase(category))
                .filter(item -> item.stock() > 0)
                .sorted(Comparator.comparingInt(CatalogItem::stock).reversed()
                        .thenComparing(CatalogItem::name))
                .map(CatalogItem::name)
                .toList();
    }

    /**
     * Finds the most expensive item that is in stock.
     *
     * @param items the catalog items
     * @return the item, or an empty Optional when no item is in stock
     */
    public static Optional<CatalogItem> mostExpensiveAvailable(List<CatalogItem> items) {
        return items.stream()
                .filter(item -> item.stock() > 0)
                .max(Comparator.comparing(CatalogItem::unitPrice));
    }

    /**
     * Checks that every item has a price above zero.
     *
     * @param items the catalog items
     * @return true if all prices are positive, also true for an empty list
     */
    public static boolean allPricesPositive(List<CatalogItem> items) {
        return items.stream()
                .allMatch(item -> item.unitPrice().signum() > 0);
    }

    /**
     * Checks whether at least one item has zero stock.
     *
     * @param items the catalog items
     * @return true if any item is out of stock, false for an empty list
     */
    public static boolean hasOutOfStockItem(List<CatalogItem> items) {
        return items.stream()
                .anyMatch(item -> item.stock() == 0);
    }

    /**
     * Adds up the units of all sales.
     *
     * @param sales the sales
     * @return the total units sold
     */
    public static int totalUnitsSold(List<Sale> sales) {
        return sales.stream()
                .mapToInt(Sale::units)
                .sum();
    }

    /**
     * Adds up price times stock for every item.
     *
     * @param items the catalog items
     * @return the total value of the inventory
     */
    public static BigDecimal inventoryValue(List<CatalogItem> items) {
        return items.stream()
                .map(item -> item.unitPrice().multiply(BigDecimal.valueOf(item.stock())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * Averages the unit price of the items that are in stock.
     *
     * @param items the catalog items
     * @return the average, or an empty OptionalDouble when no item is in stock
     */
    public static OptionalDouble averageAvailableUnitPrice(List<CatalogItem> items) {
        return items.stream()
                .filter(item -> item.stock() > 0)
                .mapToDouble(item -> item.unitPrice().doubleValue())
                .average();
    }

    /**
     * Counts the items in each category, sorted by category name.
     *
     * @param items the catalog items
     * @return the number of items per category
     */
    public static Map<String, Long> itemCountByCategory(List<CatalogItem> items) {
        return items.stream()
                .collect(Collectors.groupingBy(
                        CatalogItem::category,
                        TreeMap::new,
                        Collectors.counting()));
    }

    /**
     * Builds a map from item ID to item with a collector.
     *
     * @param items the catalog items
     * @return the items keyed by ID
     * @throws IllegalStateException when two items share an ID
     */
    public static Map<Integer, CatalogItem> indexById(List<CatalogItem> items) {
        return items.stream()
                .collect(Collectors.toMap(
                        CatalogItem::id,
                        Function.identity(),
                        (first, second) -> {
                            throw new IllegalStateException("Duplicate item ID " + first.id());
                        }));
    }

    /**
     * Adds up the units sold for each item ID.
     *
     * @param sales the sales
     * @return the total units per item ID, sorted by ID
     */
    public static Map<Integer, Integer> unitsSoldByItemId(List<Sale> sales) {
        return sales.stream()
                .collect(Collectors.groupingBy(
                        Sale::itemId,
                        TreeMap::new,
                        Collectors.summingInt(Sale::units)));
    }

    /**
     * Returns the names of items that have no sales, in alphabetical order.
     *
     * @param items the catalog items
     * @param sales the sales
     * @return the unsold item names
     */
    public static List<String> unsoldItemNames(List<CatalogItem> items, List<Sale> sales) {
        Set<Integer> soldIds = sales.stream()
                .map(Sale::itemId)
                .collect(Collectors.toSet());
        return items.stream()
                .filter(item -> !soldIds.contains(item.id()))
                .map(CatalogItem::name)
                .sorted()
                .toList();
    }
}
