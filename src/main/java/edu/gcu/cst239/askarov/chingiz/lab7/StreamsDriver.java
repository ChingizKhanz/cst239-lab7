package edu.gcu.cst239.askarov.chingiz.lab7;

/**
 * Runs the Part 2 Stream demonstrations.
 */
public class StreamsDriver {
    private StreamsDriver() { }

    /**
     * Runs the five worked examples, then prints the StudentWork results.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        Tutorial.demonstrateBasicPipeline();
        Tutorial.demonstrateOptional();
        Tutorial.demonstrateReduction();
        Tutorial.demonstrateGrouping();
        System.out.println(Tutorial.currentPriceRevenue(SampleData.items(), SampleData.sales()));

        System.out.println("Available accessories: "
                + StudentWork.availableInCategory(SampleData.items(), "accessories"));
        System.out.println("Most expensive available: "
                + StudentWork.mostExpensiveAvailable(SampleData.items()).map(CatalogItem::name).orElse("none"));
        System.out.println("All prices positive: " + StudentWork.allPricesPositive(SampleData.items()));
        System.out.println("Has out of stock item: " + StudentWork.hasOutOfStockItem(SampleData.items()));
        System.out.println("Total units sold: " + StudentWork.totalUnitsSold(SampleData.sales()));
        System.out.println("Inventory value: " + StudentWork.inventoryValue(SampleData.items()));
        System.out.println("Average available price: "
                + StudentWork.averageAvailableUnitPrice(SampleData.items()).orElse(0));
        System.out.println("Items per category: " + StudentWork.itemCountByCategory(SampleData.items()));
        System.out.println("Index by ID, ID 3 = " + StudentWork.indexById(SampleData.items()).get(3).name());
        System.out.println("Units sold by item ID: " + StudentWork.unitsSoldByItemId(SampleData.sales()));
        System.out.println("Unsold items: "
                + StudentWork.unsoldItemNames(SampleData.items(), SampleData.sales()));
    }
}
