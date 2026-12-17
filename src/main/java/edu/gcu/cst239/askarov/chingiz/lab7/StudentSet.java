package edu.gcu.cst239.askarov.chingiz.lab7;

import java.util.AbstractSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/**
 * A set that stores its elements in an internal HashSet and inherits the
 * rest of the Set behavior from AbstractSet.
 *
 * @param <E> the element type
 */
public final class StudentSet<E> extends AbstractSet<E> {

    private final Set<E> internal = new HashSet<>();

    /**
     * Creates an empty set.
     */
    public StudentSet() { }

    /**
     * Returns the iterator of the internal set.
     *
     * @return an iterator over the elements
     */
    @Override
    public Iterator<E> iterator() {
        return internal.iterator();
    }

    /**
     * Returns the number of elements.
     *
     * @return the size
     */
    @Override
    public int size() {
        return internal.size();
    }

    /**
     * Adds an element if it is not already in the set.
     *
     * @param element the element to add
     * @return true if it was added, false if it was a duplicate
     */
    @Override
    public boolean add(E element) {
        return internal.add(element);
    }

    /**
     * Removes an element.
     *
     * @param target the element to remove
     * @return true if it was removed
     */
    @Override
    public boolean remove(Object target) {
        return internal.remove(target);
    }

    /**
     * Checks if the element is in the set, using the HashSet lookup.
     *
     * @param target the element to look for
     * @return true if the set contains it
     */
    @Override
    public boolean contains(Object target) {
        return internal.contains(target);
    }

    /**
     * Removes every element.
     */
    @Override
    public void clear() {
        internal.clear();
    }
}
