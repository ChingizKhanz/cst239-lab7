package edu.gcu.cst239.askarov.chingiz.lab7;

/**
 * One sale of a catalog item.
 *
 * @param id     the sale ID
 * @param itemId the ID of the item that was sold
 * @param units  the number of units sold
 * @param note   a free-text note
 */
public record Sale(
        int id,
        int itemId,
        int units,
        String note) {
}
