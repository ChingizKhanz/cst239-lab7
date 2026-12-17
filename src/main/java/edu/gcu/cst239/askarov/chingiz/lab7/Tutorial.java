package edu.gcu.cst239.askarov.chingiz.lab7;

import java.util.List;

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
}
