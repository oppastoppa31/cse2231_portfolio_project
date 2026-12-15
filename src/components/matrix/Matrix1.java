package components.matrix;

import java.util.Iterator;
import java.util.NoSuchElementException;

import components.sequence.Sequence;
import components.sequence.Sequence1L;
import components.vector.Vector;
import components.vector.Vector1;

/**
 * Implementation of {@code Matrix} primary methods.
 *
 * @author Andrew Langan
 */
public final class Matrix1 extends MatrixSecondary {
    /**
     * A {@code Sequence} of rows that form the {@code Matrix} represented by
     * {@code this}.
     */
    private Sequence<Vector> rows;

    /**
     * Clears the data within {@code this}.
     */
    private void createNewRep() {
        this.rows = new Sequence1L<>();
    }

    @Override
    protected void assertRow(final int row) {
        final int colSize = this.rows.length();

        assert row >= 0 : "Violation of: row >= 0";
        assert row < colSize : "Violation of: row < |this.rows|";
    }

    @Override
    protected void assertRow(final int row, final Vector v) {
        int rowSize = 0;

        if (this.rows.length() > 0) {
            rowSize = this.rows.entry(0).size();
        }

        assert rowSize > 0 : "Violation of: |this| > 0";

        this.assertRow(row);

        assert v != null : "Violation of: v is not null";
        assert v.isRow() : "Violation of: v is a row-vector";
        assert v.size() == rowSize : "Violation of: |v| == |this.rows|";
    }

    @Override
    protected void assertCol(final int col) {
        int rowSize = 0;

        if (this.rows.length() > 0) {
            rowSize = this.rows.entry(0).size();
        }

        assert col >= 0 : "Violation of: col >= 0";
        assert col < rowSize : "Violation of: col < |this.cols|";
    }

    @Override
    protected void assertCol(final int col, final Vector v) {
        final int colSize = this.rows.length();
        assert colSize > 0 : "Violation of: |this| > 0";

        this.assertCol(col);

        assert v != null : "Violation of: v is not null";
        assert !v.isRow() : "Violation of: v is a column-vector";
        assert v.size() == colSize : "Violation of: |v| == |this.rows|";
    }

    @Override
    protected void assertSize(final int row, final int col) {
        final int colSize = this.rows.length();
        assert colSize > 0 : "Violation of: |this| > 0";

        this.assertRow(row);
        this.assertCol(col);
    }

    //#region Constructors

    /**
     * Creates a new instance of {@code Matrix1}.
     *
     * @ensures |this| = 0 and this.rows = []
     */
    public Matrix1() {
        this.createNewRep();
    }

    /**
     * Creates a new instance of {@code Matrix1}.
     *
     * @param elements
     *            The elements for the entries of {@code this}.
     *
     * @requires <pre>
     * - |elements| > 0
     * </pre>
     * @ensures |this| == |elements| and this[i][j] = elements[i][j]
     */
    public Matrix1(final double[][] elements) {
        final int rowSize = elements[0].length;
        final int colSize = elements.length;

        assert rowSize > 0 : "Violation of: |elements.cols| > 0";
        assert colSize > 0 : "Violation of: |elements.rows| > 0";

        this.createNewRep();

        for (int i = 0; i < colSize; i++) {
            this.rows.add(i, new Vector1(elements[i], true));
        }
    }

    /**
     * Creates a new instance of {@code Matrix1}.
     *
     * @param rowSize
     *            The width of a row in {@code this}.
     * @param colSize
     *            The height of a column in {@code this}.
     *
     * @requires <pre>
     * - rowSize > 0
     * - colSize > 0
     * </pre>
     * @ensures |this.rows| = rowSize and |this.cols| = colSize and this[i][j] =
     *          0
     */
    public Matrix1(final int rowSize, final int colSize) {
        assert rowSize > 0 : "Violation of: rowSize > 0";
        assert colSize > 0 : "Violation of: colSize > 0";

        this.createNewRep();

        for (int i = 0; i < colSize; i++) {
            this.rows.add(i, new Vector1(rowSize, true));
        }
    }

    /**
     * Creates a new instance of {@code Matrix1}.
     *
     * @param coeffs
     *            An array of coefficients for the linear combination.
     * @param cols
     *            The column-vectors for the linear combination.
     *
     * @requires <pre>
     * - cols != null
     * - |cols| > 0
     * - |cols[i]| > 0
     * - cols[i] is a column-vector
     * - |coeffs| > 0
     * - |coeffs| == |cols|
     * </pre>
     * @clears cols
     * @ensures this.cols[i] = coeffs[i] * cols[i]
     */
    public Matrix1(final double[] coeffs, final Sequence<Vector> cols) {
        assert cols != null : "Violation of: cols is not null";
        assert coeffs.length > 0 : "Violation of: |coeffs| > 0";
        assert coeffs.length == cols
                .length() : "Violation of: |coeffs| == |cols|";

        final int rowSize = cols.length();
        final int colSize = cols.entry(0).size();

        this.createNewRep();

        for (int i = 0; i < colSize; i++) {
            this.rows.add(i, new Vector1(rowSize, true));
        }

        for (int i = 0; i < rowSize; i++) {
            cols.entry(i).mul(coeffs[i]);
        }

        for (int i = 0; i < colSize; i++) {
            final Vector row = cols.entry(0).newInstance();
            row.resize(rowSize);

            for (int j = 0; j < rowSize; j++) {
                row.set(j, cols.entry(j).get(i));
            }

            this.rows.entry(i).transferFrom(row);
        }

        cols.clear();
    }

    //#endregion

    //#region Primary Methods

    //#region Elements

    @Override
    public double getElement(final int row, final int col) {
        this.assertSize(row, col);

        return this.rows.entry(row).get(col);
    }

    @Override
    public double setElement(final int row, final int col, final double value) {
        this.assertSize(row, col);

        return this.rows.entry(row).set(col, value);
    }

    //#endregion

    //#region Rows

    @Override
    public Vector getRow(final int row) {
        this.assertRow(row);

        return this.rows.entry(row).copy();
    }

    @Override
    public Vector setRow(final int row, final Vector v) {
        this.assertRow(row, v);

        return this.rows.replaceEntry(row, v.copy());
    }

    @Override
    public Vector delRow(final int row) {
        this.assertRow(row);

        return this.rows.remove(row);
    }

    @Override
    public void swapRows(final int row1, final int row2) {
        assert row1 != row2 : "Violation of: row1 != row2";
        this.assertRow(row1);
        this.assertRow(row2);

        final Vector r1 = this.rows.entry(row1);
        final Vector r2 = this.rows.replaceEntry(row2, r1.copy());

        this.rows.replaceEntry(row1, r2);
    }

    //#endregion

    //#region Columns

    @Override
    public Vector getColumn(final int col) {
        this.assertCol(col);

        final int colSize = this.rows.length();

        final Vector column = this.rows.entry(0).newInstance().asCol();
        column.resize(colSize);

        for (int i = 0; i < colSize; i++) {
            final Vector row = this.rows.entry(i);
            final double elem = row.get(col);

            column.set(i, elem);
        }

        return column;
    }

    @Override
    public Vector setColumn(final int col, final Vector v) {
        this.assertCol(col, v);

        final int colSize = this.rows.length();

        final Vector oldCol = v.newInstance().asCol();
        oldCol.resize(colSize);

        for (int i = 0; i < colSize; i++) {
            final Vector row = this.rows.entry(i);

            final double oldElem = row.set(col, v.get(i));

            oldCol.set(i, oldElem);
        }

        return oldCol;
    }

    @Override
    public Vector delColumn(final int col) {
        this.assertCol(col);

        final Vector row = this.rows.entry(0);

        final int rowSize = row.size();
        final int colSize = this.rows.length();

        final Vector oldCol = row.newInstance().asCol();
        oldCol.resize(colSize);

        for (int i = 0; i < colSize; i++) {
            final Vector oldRow = this.rows.entry(i);
            final Vector newRow = oldRow.newInstance();

            oldCol.set(i, oldRow.get(col));

            if (rowSize > 1) {
                newRow.resize(rowSize - 1);

                for (int j = 0; j < rowSize; j++) {
                    final double elem = oldRow.get(j);

                    if (j > col) {
                        newRow.set(j - 1, elem);
                    } else if (j < col) {
                        newRow.set(j, elem);
                    }
                }

                this.rows.replaceEntry(i, newRow);
            }
        }

        if (rowSize == 1) {
            this.createNewRep();
        }

        return oldCol;
    }

    @Override
    public void swapCols(final int col1, final int col2) {
        assert col1 != col2 : "Violation of: col1 != col2";
        this.assertCol(col1);
        this.assertCol(col2);

        final int colSize = this.rows.length();

        for (int i = 0; i < colSize; i++) {
            final Vector row = this.rows.entry(i);

            final double c1 = row.get(col1);
            final double c2 = row.set(col2, c1);

            row.set(col1, c2);
        }
    }

    //#endregion

    //#region Sizing

    @Override
    public int rowSize() {
        int rowSize = 0;

        if (this.rows.length() > 0) {
            rowSize = this.rows.entry(0).size();
        }

        return rowSize;
    }

    @Override
    public int colSize() {
        return this.rows.length();
    }

    @Override
    public void resize(final int rowSize, final int colSize) {
        assert rowSize > 0 : "Violation of: rowSize > 0";
        assert colSize > 0 : "Violation of: colSize > 0";

        this.createNewRep();

        for (int i = 0; i < colSize; i++) {
            this.rows.add(i, new Vector1(rowSize, true));
        }
    }

    //#endregion

    //#endregion

    //#region Standard

    @Override
    public void clear() {
        this.createNewRep();
    }

    @Override
    public Matrix newInstance() {
        try {
            return this.getClass().getConstructor().newInstance();
        } catch (final ReflectiveOperationException e) {
            throw new AssertionError(
                    "Cannot construct object of type " + this.getClass());
        }
    }

    @Override
    public void transferFrom(final Matrix source) {
        assert source != null : "Violation of: source is not null";
        assert source != this : "Violation of: source is not this";
        assert source instanceof Matrix1 : ""
                + "Violation of: source is of dynamic type Matrix1";

        /**
         * This cast cannot fail since the assert above would have stopped
         * execution in that case: source must be of dynamic type Vector1 or the
         * call would not have compiled.
         */
        final Matrix1 sourceL = (Matrix1) source;

        this.rows = sourceL.rows;

        sourceL.createNewRep();
    }

    //#endregion

    //#region Iterator

    @Override
    public Iterator<Vector> iterator() {
        return new Matrix1Iterator();
    }

    /**
     * Implementation of {@code Iterator} interface for {@code Matrix1}.
     */
    private final class Matrix1Iterator implements Iterator<Vector> {

        /**
         * Current row index of the {@code Iterator} represented by
         * {@code this}.
         */
        private int current;

        /**
         * Maximum row number that the {@code Iterator} will go up to.
         */
        private final int max;

        /**
         * No-argument constructor.
         */
        private Matrix1Iterator() {
            this.current = 0;
            this.max = Matrix1.this.rows.length();
        }

        @Override
        public boolean hasNext() {
            return this.current < this.max;
        }

        @Override
        public Vector next() {
            assert this.hasNext() : "Violation of: this.hasNext()";

            if (!this.hasNext()) {
                /**
                 * Exception is supposed to be thrown in this case, but with
                 * assertion-checking enabled it cannot happen because of assert
                 * above.
                 */
                throw new NoSuchElementException();
            }

            final Vector next = Matrix1.this.rows.entry(this.current);

            this.current++;

            return next.copy();
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException(
                    "remove operation not supported");
        }
    }

    //#endregion
}
