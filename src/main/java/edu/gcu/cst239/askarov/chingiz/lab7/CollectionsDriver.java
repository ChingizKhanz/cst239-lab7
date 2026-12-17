package edu.gcu.cst239.askarov.chingiz.lab7;

import java.util.Map;
import java.util.Set;

/**
 * Runs the Part 1 collection demonstrations.
 */
public class CollectionsDriver {
    private CollectionsDriver() { }

    /**
     * Runs the list, set and StudentWork demonstrations.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        Tutorial.demonstrateForwardingList();
        demonstrateDuplicateRejection();
        demonstrateStudentWork();
    }

    /**
     * Adds the same string twice to a StudentSet and prints the results and size.
     */
    public static void demonstrateDuplicateRejection() {
        Set<String> names = new StudentSet<>();
        System.out.println("First add Ada: " + names.add("Ada"));
        System.out.println("Second add Ada: " + names.add("Ada"));
        System.out.println("Set size: " + names.size());
    }

    /**
     * Prints the results of the two Part 1 StudentWork methods.
     */
    public static void demonstrateStudentWork() {
        System.out.println("Ordered by category, price, ID:");
        for (CatalogItem item : StudentWork.orderedByCategoryPriceAndId(SampleData.items())) {
            System.out.println("  " + item.id() + " " + item.name() + " "
                    + item.category() + " " + item.unitPrice());
        }
        Map<Integer, CatalogItem> byId = StudentWork.indexByIdUsingLoop(SampleData.items());
        System.out.println("Index size: " + byId.size() + ", ID 3 = " + byId.get(3).name());
    }
}
