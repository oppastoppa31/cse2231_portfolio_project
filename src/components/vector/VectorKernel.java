package components.vector;

import java.util.Iterator;

import components.standard.Standard;

/**
 * {@code Vector} primary methods.
 *
 * @author Andrew Langan
 */
public interface VectorKernel extends Standard<Vector>, Iterable<Double> {
    //#region Elements

    /**
     * Gets an element at a specified position within {@code this}.
     *
     * @param pos
     *            The position to get.
     * @return The value at {@code pos}.
     *
     * @requires <pre>
     * - |this| > 0
     * - 0 <= pos < |this|
     * </pre>
     * @ensures get = this[i]
     */
    double get(int pos);

    /**
     * Sets an element at a specified position within {@code this}.
     *
     * @param pos
     *            The position to set.
     * @param value
     *            The new value.
     * @return The old value at {@code pos}.
     *
     * @requires <pre>
     * - |this| > 0
     * - 0 <= pos < |this|
     * </pre>
     * @updates this
     * @ensures get = this[i]
     */
    double set(int pos, double value);

    //#endregion

    //#region Row

    /**
     * Returns whether or not {@code this} is a row-vector.
     *
     * @return Whether {@code this} is a row-vector.
     */
    boolean isRow();

    /**
     * Sets {@code this} to be a row-vector.
     *
     * @param value
     *            Whether ot not {@code this} should be a row-vector.
     *
     * @updates this
     */
    void setRow(boolean value);

    //#endregion

    //#region Sizing

    /**
     * Gets the size of {@code this}.
     *
     * @return |this|
     */
    int size();

    /**
     * Sets {@code this} to be a {@code Vector} of size {@code size}.
     *
     * @param size
     *            New size for {@code this}.
     *
     * @requires <pre>
     * - size > 0
     * </pre>
     * @clears this
     * @ensures |this| = size and this[i] = 0
     */
    void resize(int size);

    //#endregion

    //#region Iterator

    /**
     * Provides an {@code Iterator} over the elements of {@code this}.
     *
     * @see java.lang.Iterable#iterator()
     */
    @Override
    Iterator<Double> iterator();

    //#endregion
}
