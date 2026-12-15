package components.vector;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Implementation of {@code Vector} primary methods.
 *
 * @author Andrew Langan
 */
public final class Vector1 extends VectorSecondary {
    /**
     * Whether or not {@code this} is a row-vector.
     */
    private boolean row;

    /**
     * The elements contained in {@code this}.
     */
    private double[] elements;

    /**
     * Clears the data within {@code this}.
     */
    private void createNewRep() {
        this.row = true;
        this.elements = new double[0];
    }

    @Override
    protected void assertSize(final int pos) {
        final int size = this.elements.length;

        assert size > 0 : "Violation of: |this| > 0";
        assert pos >= 0 : "Violation of: pos >= 0";
        assert pos < size : "Violation of: pos < |this|";
    }

    //#region Constructors

    /**
     * Creates a new instance of {@code Vector1}.
     *
     * @ensures |this| == 0 and this = [] and this.row == true
     */
    public Vector1() {
        this.createNewRep();
    }

    /**
     * Creates a new instance of {@code Vector1}.
     *
     * @param elements
     *            The elements for the entries of {@code this}.
     * @param row
     *            Whether this is a row-vector or column-vector.
     *
     * @requires <pre>
     * - |elements| > 0
     * </pre>
     * @ensures |this| = |elements| and this[i] = elements[i] and this.row = row
     */
    public Vector1(final double[] elements, final boolean row) {
        final int size = elements.length;

        assert size > 0 : "Violation of: |elements| > 0";

        this.createNewRep();

        this.row = row;
        this.elements = new double[size];

        for (int i = 0; i < size; i++) {
            this.elements[i] = elements[i];
        }
    }

    /**
     * Creates a new instance of {@code Vector1}.
     *
     * @param size
     *            The size of {@code this}.
     * @param row
     *            Whether this is a row-vector or column-vector.
     *
     * @requires <pre>
     * - size > 0
     * </pre>
     * @ensures |this| = size and this[i] = 0 and this.row = row
     */
    public Vector1(final int size, final boolean row) {
        assert size > 0 : "Violation of: size > 0";

        this.createNewRep();

        this.row = row;
        this.elements = new double[size];
    }

    //#endregion

    //#region Primary methods

    //#region Elements

    @Override
    public double get(final int pos) {
        this.assertSize(pos);

        return this.elements[pos];
    }

    @Override
    public double set(final int pos, final double value) {
        this.assertSize(pos);

        final double elem = this.elements[pos];

        this.elements[pos] = value;

        return elem;
    }

    //#endregion

    //#region Row

    @Override
    public boolean isRow() {
        return this.row;
    }

    @Override
    public void setRow(final boolean value) {
        this.row = value;
    }

    //#endregion

    //#region Sizing

    @Override
    public int size() {
        return this.elements.length;
    }

    @Override
    public void resize(final int size) {
        assert size > 0 : "Violation of: size > 0";

        this.elements = new double[size];
    }

    //#endregion

    //#endregion

    //#region Standard

    @Override
    public void clear() {
        this.createNewRep();
    }

    @Override
    public Vector newInstance() {
        try {
            return this.getClass().getConstructor().newInstance();
        } catch (final ReflectiveOperationException e) {
            throw new AssertionError(
                    "Cannot construct object of type " + this.getClass());
        }
    }

    @Override
    public void transferFrom(final Vector source) {
        assert source != null : "Violation of: source is not null";
        assert source != this : "Violation of: source is not this";
        assert source instanceof Vector1 : ""
                + "Violation of: source is of dynamic type Vector1";

        /**
         * This cast cannot fail since the assert above would have stopped
         * execution in that case: source must be of dynamic type Vector1 or the
         * call would not have compiled.
         */
        final Vector1 sourceL = (Vector1) source;

        this.row = sourceL.row;
        this.elements = sourceL.elements;

        sourceL.createNewRep();
    }

    //#endregion

    //#region Iterator

    @Override
    public Iterator<Double> iterator() {
        return new Vector1Iterator();
    }

    /**
     * Implementation of {@code Iterator} interface for {@code Vector1}.
     */
    private final class Vector1Iterator implements Iterator<Double> {

        /**
         * Current index of the {@code Iterator} represented by {@code this}.
         */
        private int current;

        /**
         * Maximum element number that the {@code Iterator} will go up to.
         */
        private final int max;

        /**
         * No-argument constructor.
         */
        private Vector1Iterator() {
            this.current = 0;
            this.max = Vector1.this.elements.length;
        }

        @Override
        public boolean hasNext() {
            return this.current < this.max;
        }

        @Override
        public Double next() {
            assert this.hasNext() : "Violation of: this.hasNext()";

            if (!this.hasNext()) {
                /**
                 * Exception is supposed to be thrown in this case, but with
                 * assertion-checking enabled it cannot happen because of assert
                 * above.
                 */
                throw new NoSuchElementException();
            }

            final double next = Vector1.this.elements[this.current];

            this.current++;

            return next;
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException(
                    "remove operation not supported");
        }
    }

    //#endregion
}
