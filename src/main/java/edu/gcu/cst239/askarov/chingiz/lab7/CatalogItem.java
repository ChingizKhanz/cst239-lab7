package edu.gcu.cst239.askarov.chingiz.lab7;

import java.math.BigDecimal;

/**
 * One product in the sample catalog.
 *
 * @param id        the item ID
 * @param name      the item name
 * @param category  the item category
 * @param unitPrice the price of one unit
 * @param stock     the number of units in stock
 */
public record CatalogItem(
        int id,
        String name,
        String category,
        BigDecimal unitPrice,
        int stock) {
}
