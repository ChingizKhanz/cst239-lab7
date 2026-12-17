package edu.gcu.cst239.askarov.chingiz.lab7;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Worked examples supplied by the lab guide.
 */
public class Tutorial {
    private Tutorial() { }

    /**
     * Shows which list operations ForwardingList supplies and which it inherits.
     */
    public static void demonstrateForwardingList() {
        // Use the List interface: the caller needs no ForwardingList-specific methods.
        List<String> names = new ForwardingList<>();

        // ForwardingList does not implement add(E). AbstractList supplies it
        // by calling add(size(), element), which ForwardingList DOES implement.
        names.add("Ada");
        names.add("Grace");
        names.add("Ada"); // A List permits duplicates.
        names.add(1, "James"); // Call our positional add directly.
        System.out.println("After additions: " + names);
        // [Ada, James, Grace, Ada]

        // ForwardingList supplies no search methods. The inherited searches
        // can traverse the list without knowing it is backed by an ArrayList.
        System.out.println("Contains Grace? " + names.contains("Grace")); // true
        System.out.println("First Ada: " + names.indexOf("Ada")); // 0
        System.out.println("Last Ada: " + names.lastIndexOf("Ada")); // 3

        // Predict which Ada disappears. We supplied remove(int), not
        // remove(Object). The inherited method finds the first match,
        // then its iterator delegates removal to our remove(int).
        boolean removed = names.remove("Ada");
        System.out.println("Removed Ada? " + removed); // true
        System.out.println("After removal: " + names); // [James, Grace, Ada]

        // Replacing an element does not shift positions or change the size.
        String previous = names.set(1, "Linus");
        System.out.println("Replaced " + previous + ": " + names); // [James, Linus, Ada]

        // We did not implement clear(), either. The inherited implementation
        // removes the elements through the iterator and our positional remove.
        names.clear();
        System.out.println("After clear: size = " + names.size()); // 0
    }

    /**
     * Prints the names of the three cheapest available items.
     */
    public static void demonstrateBasicPipeline() {
        List<String> names = SampleData.items().stream()
                .filter(item -> item.stock() > 0)
                .sorted(Comparator
                        .comparing(CatalogItem::unitPrice)
                        .thenComparingInt(CatalogItem::id))
                .map(CatalogItem::name)
                .limit(3)
                .toList();

        System.out.println(names); // [Cable, Keyboard, Stand]
    }

    /**
     * Prints the most expensive available item and whether any item is out of stock.
     */
    public static void demonstrateOptional() {
        Optional<CatalogItem> result = SampleData.items().stream()
                .filter(item -> item.stock() > 0)
                .max(Comparator.comparing(CatalogItem::unitPrice));

        result.ifPresent(item ->
                System.out.println("Highest available price: " + item.name()));

        boolean anyOutOfStock = SampleData.items().stream()
                .anyMatch(item -> item.stock() == 0);
        System.out.println(anyOutOfStock); // true
    }

    /**
     * Prints the total units sold and the total inventory value.
     */
    public static void demonstrateReduction() {
        int unitsSold = SampleData.sales().stream()
                .mapToInt(Sale::units)
                .sum();

        BigDecimal inventoryValue = SampleData.items().stream()
                .map(item -> item.unitPrice()
                        .multiply(BigDecimal.valueOf(item.stock())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println(unitsSold); // 17
        System.out.println(inventoryValue); // 2420.00
    }

    /**
     * Prints the stock per category and looks up item 3 by ID.
     */
    public static void demonstrateGrouping() {
        Map<String, Integer> stockByCategory = SampleData.items().stream()
                .collect(Collectors.groupingBy(
                        CatalogItem::category,
                        TreeMap::new,
                        Collectors.summingInt(CatalogItem::stock)));

        Map<Integer, CatalogItem> byId = SampleData.items().stream()
                .collect(Collectors.toMap(
                        CatalogItem::id,
                        Function.identity()));

        System.out.println(stockByCategory);
        System.out.println(byId.get(3).name());
    }

    /**
     * Adds up the revenue of all sales at the current item prices.
     *
     * @param items the catalog items
     * @param sales the sales to price
     * @return the total revenue
     * @throws IllegalArgumentException when a sale refers to an unknown item ID
     */
    public static BigDecimal currentPriceRevenue(
            List<CatalogItem> items, List<Sale> sales) {
        Map<Integer, CatalogItem> byId = items.stream()
                .collect(Collectors.toMap(
                        CatalogItem::id,
                        Function.identity()));

        return sales.stream()
                .map(sale -> {
                    CatalogItem item = byId.get(sale.itemId());
                    if (item == null) {
                        throw new IllegalArgumentException(
                                "Unknown item ID " + sale.itemId());
                    }
                    return item.unitPrice()
                            .multiply(BigDecimal.valueOf(sale.units()));
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
