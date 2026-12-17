package edu.gcu.cst239.askarov.chingiz.lab7;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/**
 * A list that stores its elements in an internal ArrayList and inherits
 * everything else from AbstractList.
 *
 * @param <E> the element type
 */
public final class ForwardingList<E>
        extends AbstractList<E> implements RandomAccess {
    private final List<E> internal;

    /**
     * Creates an empty list.
     */
    public ForwardingList() {
        internal = new ArrayList<>();
    }

    /**
     * Creates a list holding the elements of another collection.
     *
     * @param source the elements to copy
     */
    public ForwardingList(Collection<? extends E> source) {
        internal = new ArrayList<>(source);
    }

    /**
     * Returns the element at a position.
     *
     * @param index the position
     * @return the element
     */
    @Override
    public E get(int index) {
        return internal.get(index);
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
     * Replaces the element at a position.
     *
     * @param index   the position
     * @param element the new element
     * @return the element that was replaced
     */
    @Override
    public E set(int index, E element) {
        return internal.set(index, element);
    }

    /**
     * Inserts an element at a position.
     *
     * @param index   the position
     * @param element the element to insert
     */
    @Override
    public void add(int index, E element) {
        internal.add(index, element);
        modCount++;
    }

    /**
     * Removes the element at a position.
     *
     * @param index the position
     * @return the removed element
     */
    @Override
    public E remove(int index) {
        E removed = internal.remove(index);
        modCount++;
        return removed;
    }
}
