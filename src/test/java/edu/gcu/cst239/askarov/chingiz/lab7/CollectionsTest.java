package edu.gcu.cst239.askarov.chingiz.lab7;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

class CollectionsTest {

    @Test
    void removeByValueRemovesOnlyTheFirstMatch() {
        List<String> names = new ForwardingList<>();
        names.add("Ada");
        names.add("Grace");
        names.add("Ada");
        boolean removed = names.remove("Ada");
        assertTrue(removed);
        assertEquals(List.of("Grace", "Ada"), names);
    }

    @Test
    void positionalAddPreservesIterationOrder() {
        List<String> names = new ForwardingList<>();
        names.add("Ada");
        names.add("Grace");
        names.add(1, "James");
        List<String> visited = new ArrayList<>();
        for (String name : names) {
            visited.add(name);
        }
        assertEquals(List.of("Ada", "James", "Grace"), visited);
    }

    @Test
    void searchDistinguishesFirstAndLastMatch() {
        List<String> names = new ForwardingList<>(List.of("Ada", "Grace", "Ada"));
        assertTrue(names.contains("Ada"));
        assertEquals(0, names.indexOf("Ada"));
        assertEquals(2, names.lastIndexOf("Ada"));
        assertEquals(-1, names.indexOf("Linus"));
    }

    @Test
    void setReplacesWithoutChangingSize() {
        List<String> names = new ForwardingList<>(List.of("Ada", "Grace", "James"));
        String previous = names.set(1, "Linus");
        assertEquals("Grace", previous);
        assertEquals("Linus", names.get(1));
        assertEquals(3, names.size());
    }

    @Test
    void iteratorRemovalUpdatesTheList() {
        List<String> names = new ForwardingList<>(List.of("Ada", "Grace", "James"));
        Iterator<String> it = names.iterator();
        assertEquals("Ada", it.next());
        it.remove();
        assertEquals(List.of("Grace", "James"), names);
        assertTrue(it.hasNext());
        assertEquals("Grace", it.next());
    }

    @Test
    void studentSetRejectsEqualRecords() {
        Set<CatalogItem> items = new StudentSet<>();
        CatalogItem first = new CatalogItem(1, "Keyboard", "Accessories", new BigDecimal("45.00"), 12);
        CatalogItem second = new CatalogItem(1, "Keyboard", "Accessories", new BigDecimal("45.00"), 12);
        assertTrue(items.add(first));
        assertFalse(items.add(second));
        assertEquals(1, items.size());
    }

    @Test
    void studentSetEqualityIgnoresInsertionOrder() {
        Set<String> first = new StudentSet<>();
        first.add("Ada");
        first.add("Grace");
        first.add("James");
        Set<String> second = new StudentSet<>();
        second.add("James");
        second.add("Grace");
        second.add("Ada");
        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void studentSetSupportsIteratorRemovalAndClear() {
        Set<String> names = new StudentSet<>();
        names.add("Ada");
        names.add("Grace");
        Iterator<String> it = names.iterator();
        String removed = it.next();
        it.remove();
        assertFalse(names.contains(removed));
        assertEquals(1, names.size());
        names.clear();
        assertTrue(names.isEmpty());
    }

    @Test
    void sortingUsesCategoryThenDescendingPriceThenId() {
        List<Integer> ids = new ArrayList<>();
        for (CatalogItem item : StudentWork.orderedByCategoryPriceAndId(SampleData.items())) {
            ids.add(item.id());
        }
        assertEquals(List.of(7, 1, 2, 4, 3, 6, 5), ids);
    }

    @Test
    void sortingUsesIdWhenPricesTie() {
        List<CatalogItem> items = List.of(
                new CatalogItem(9, "Hub", "Accessories", new BigDecimal("30.00"), 4),
                new CatalogItem(8, "Dock", "Accessories", new BigDecimal("30.00"), 2));
        List<CatalogItem> sorted = StudentWork.orderedByCategoryPriceAndId(items);
        assertEquals(8, sorted.get(0).id());
        assertEquals(9, sorted.get(1).id());
    }

    @Test
    void loopIndexRejectsDuplicateIds() {
        List<CatalogItem> items = SampleData.items();
        items.add(new CatalogItem(1, "Copy", "Accessories", new BigDecimal("1.00"), 1));
        IllegalStateException ex = assertThrows(IllegalStateException.class,
                () -> StudentWork.indexByIdUsingLoop(items));
        assertTrue(ex.getMessage().contains("1"));
    }
}
