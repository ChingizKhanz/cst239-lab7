package edu.gcu.cst239.askarov.chingiz.lab7;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;

import org.junit.jupiter.api.Test;

class StreamsTest {

    @Test
    void categorySearchIgnoresCaseAndExcludesZeroStock() {
        assertEquals(java.util.List.of("Cable", "Keyboard"),
                StudentWork.availableInCategory(SampleData.items(), "accessories"));
    }

    @Test
    void mostExpensiveAvailableIsDesk() {
        assertEquals("Desk", StudentWork.mostExpensiveAvailable(SampleData.items()).get().name());
    }

    @Test
    void matchingOnSampleData() {
        assertTrue(StudentWork.allPricesPositive(SampleData.items()));
        assertTrue(StudentWork.hasOutOfStockItem(SampleData.items()));
    }

    @Test
    void emptyListGivesEmptyOptionalAndMatchResults() {
        List<CatalogItem> empty = List.of();
        assertEquals(Optional.empty(), StudentWork.mostExpensiveAvailable(empty));
        assertTrue(StudentWork.allPricesPositive(empty));
        assertFalse(StudentWork.hasOutOfStockItem(empty));
    }

    @Test
    void totalsMatchSampleData() {
        assertEquals(17, StudentWork.totalUnitsSold(SampleData.sales()));
        assertEquals(0, new BigDecimal("2420.00").compareTo(StudentWork.inventoryValue(SampleData.items())));
    }

    @Test
    void averageAvailablePriceOfSampleData() {
        assertEquals(109.0, StudentWork.averageAvailableUnitPrice(SampleData.items()).getAsDouble(), 0.001);
    }

    @Test
    void noAvailableItemsGivesEmptyAverage() {
        List<CatalogItem> soldOut = List.of(
                new CatalogItem(2, "Mouse", "Accessories", new BigDecimal("20.00"), 0));
        assertEquals(OptionalDouble.empty(), StudentWork.averageAvailableUnitPrice(soldOut));
    }

    @Test
    void itemCountsPerCategory() {
        assertEquals(Map.of("Accessories", 4L, "Displays", 1L, "Furniture", 2L),
                StudentWork.itemCountByCategory(SampleData.items()));
    }

    @Test
    void indexByIdWithUniqueIds() {
        Map<Integer, CatalogItem> byId = StudentWork.indexById(SampleData.items());
        assertEquals(7, byId.size());
        assertEquals("Monitor", byId.get(3).name());
    }

    @Test
    void indexByIdRejectsDuplicateId() {
        List<CatalogItem> items = SampleData.items();
        items.add(new CatalogItem(3, "Copy", "Displays", new BigDecimal("1.00"), 1));
        IllegalStateException ex = assertThrows(IllegalStateException.class,
                () -> StudentWork.indexById(items));
        assertEquals("Duplicate item ID 3", ex.getMessage());
    }

    @Test
    void unitsAddUpForItemWithSeveralSales() {
        Map<Integer, Integer> units = StudentWork.unitsSoldByItemId(SampleData.sales());
        assertEquals(3, units.get(1));
        assertEquals(6, units.get(4));
    }

    @Test
    void unsoldItemsAreDeskAndWebcam() {
        assertEquals(List.of("Desk", "Webcam"),
                StudentWork.unsoldItemNames(SampleData.items(), SampleData.sales()));
    }

    @Test
    void currentPriceRevenueOfSampleData() {
        BigDecimal revenue = Tutorial.currentPriceRevenue(SampleData.items(), SampleData.sales());
        assertEquals(0, new BigDecimal("595.00").compareTo(revenue));
    }

    @Test
    void currentPriceRevenueRejectsUnknownItemId() {
        List<Sale> sales = List.of(new Sale(201, 99, 1, "Bad ID"));
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Tutorial.currentPriceRevenue(SampleData.items(), sales));
        assertEquals("Unknown item ID 99", ex.getMessage());
    }

    @Test
    void emptySalesGiveZeroRevenueAndNoUnits() {
        assertEquals(0, BigDecimal.ZERO.compareTo(Tutorial.currentPriceRevenue(SampleData.items(), List.of())));
        assertEquals(0, StudentWork.totalUnitsSold(List.of()));
        assertTrue(StudentWork.unitsSoldByItemId(List.of()).isEmpty());
    }
}
