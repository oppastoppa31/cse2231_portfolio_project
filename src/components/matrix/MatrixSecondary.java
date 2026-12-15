package components.matrix;

import java.util.Iterator;

import components.vector.Vector;

/**
 * {@code Matrix} kernel component with primary methods.
 *
 * @note By package-wide convention, all references are non-null.
 *
 * @author Andrew Langan
 */
public abstract class MatrixSecondary implements Matrix {
    /**
     * Maximum size of a {@code Matrix} that can have a determinant calculated
     * without co-factor expansion.
     */
    private static final int COFACTOR_SIZE = 3;

    /**
     * Asserts that the size of the rows of {@code this} is expected.
     *
     * @param row
     *            The row index that will be modified.
     *
     * @ensures 0 <= row < |this.rows|
     */
    protected abstract void assertRow(int row);

    /**
     * Asserts that the size of the rows of {@code this} is expected, and that v
     * is valid.
     *
     * @param row
     *            The row index that will be modified.
     * @param v
     *            The row-vector that will be used.
     *
     * @ensures |this| > 0 and 0 <= row < |this.rows| and v is not null and
     *          v.row and |v| == |this.cols|
     */
    protected abstract void assertRow(int row, Vector v);

    /**
     * Asserts that the size of the columns of {@code this} is expected.
     *
     * @param col
     *            The column index that will be modified.
     *
     * @ensures 0 <= col < |this.cols|
     */
    protected abstract void assertCol(int col);

    /**
     * Asserts that the size of the columns of {@code this} is expected, and
     * that v is valid.
     *
     * @param col
     *            The column index that will be modified.
     * @param v
     *            The column-vector that will be used.
     *
     * @ensures |this| > 0 and 0 <= col < |this.cols| and v is not null and
     *          !v.row and |v| == |this.rows|
     */
    protected abstract void assertCol(int col, Vector v);

    /**
     * Asserts that the size of {@code this} is expected.
     *
     * @param row
     *            The row index that will be modified.
     * @param col
     *            The column index that will be modified.
     *
     * @ensures |this| > 0 and 0 <= row < |this.rows| and col < |this.cols|
     */
    protected abstract void assertSize(int row, int col);

    /**
     * Asserts that an operation between {@code this} and {@code m} is valid.
     *
     * @param m
     *            The {@code Matrix} that will modify {@code this}.
     *
     * @ensures m is not null and m != this and |this| > 0 and |m| == |this|
     */
    private void assertValid(final Matrix m) {
        assert this.rowSize() > 0 : "Violation of: |this| > 0";

        assert m != null : "Violation of: m is not null";
        assert m != this : "Violation of: m != this";
        assert m.colSize() == this
                .colSize() : "Violation of: |m.rows| == |this.rows|";
        assert m.rowSize() == this
                .rowSize() : "Violation of: |m.cols| == |this.cols|";
    }

    /**
     * Asserts that {@code this} is a square {@code Matrix}.
     *
     *
     * @ensures |this| > 0 and |this.rows| == |this.cols|
     */
    private void assertSquare() {
        assert this.rowSize() > 0 : "Violation of: |this| > 0";
        assert this.rowSize() == this
                .colSize() : "Violation of: |this.rows| == |this.cols|";
    }

    // #region Row Operators

    @Override
    public final Vector addRow(final int row, final Vector v) {
        this.assertRow(row, v);

        final Vector newRow = this.getRow(row);
        newRow.add(v);

        return this.setRow(row, newRow);

    }

    @Override
    public final Vector subRow(final int row, final Vector v) {
        this.assertRow(row, v);

        final Vector newRow = this.getRow(row);
        newRow.sub(v);

        return this.setRow(row, newRow);
    }

    @Override
    public final Vector mulRow(final int row, final double scalar) {
        this.assertRow(row);

        final Vector newRow = this.getRow(row);
        newRow.mul(scalar);

        return this.setRow(row, newRow);
    }

    @Override
    public final Vector divRow(final int row, final double scalar) {
        this.assertRow(row);
        assert scalar != 0 : "Violation of: scalar != 0";

        final Vector newRow = this.getRow(row);
        newRow.div(scalar);

        return this.setRow(row, newRow);
    }

    // #endregion

    // #region Matrix Operators

    @Override
    public final void add(final Matrix m) {
        this.assertValid(m);

        for (int i = 0; i < m.colSize(); i++) {
            this.addRow(i, m.getRow(i));
        }
    }

    @Override
    public final void sub(final Matrix m) {
        this.assertValid(m);

        for (int i = 0; i < m.colSize(); i++) {
            this.subRow(i, m.getRow(i));
        }
    }

    @Override
    public final void mul(final Matrix m) {
        assert this.rowSize() > 0 : "Violation of: |this| > 0";
        assert m != null : "Violation of: m is not null";
        assert m != this : "Violation of: m != this";
        assert m.colSize() == this
                .rowSize() : "Violation of: |m.rows| == |this.cols|";

        final Matrix newMat = this.newInstance();
        newMat.resize(m.rowSize(), this.colSize());

        for (int i = 0; i < newMat.colSize(); i++) {
            for (int j = 0; j < newMat.rowSize(); j++) {
                final Vector row = this.getRow(i);
                final Vector col = m.getColumn(j);

                newMat.setElement(i, j, row.dot(col));
            }
        }

        this.transferFrom(newMat);
    }

    @Override
    public final void mul(final Vector v) {
        assert this.rowSize() > 0 : "Violation of: |this| > 0";
        assert v != null : "Violation of: v is not null";

        final Matrix newMat = this.newInstance();
        newMat.resize(1, this.colSize());

        if (v.isRow()) {
            assert this.rowSize() == 1 : "Violation of: |this.cols| == 1";

            final Vector col = this.getColumn(0);
            col.outer(v, newMat);
        } else {
            assert this.rowSize() == v
                    .size() : "Violation of: |this.cols| == |v|";

            for (int i = 0; i < newMat.colSize(); i++) {
                for (int j = 0; j < newMat.rowSize(); j++) {
                    final Vector row = this.getRow(i);

                    newMat.setElement(i, j, row.dot(v));
                }
            }
        }

        this.transferFrom(newMat);
    }

    @Override
    public final void mul(final double scalar) {
        assert this.rowSize() > 0 : "Violation of: |this| > 0";

        for (int i = 0; i < this.colSize(); i++) {
            this.mulRow(i, scalar);
        }
    }

    @Override
    public final void div(final double scalar) {
        assert this.rowSize() > 0 : "Violation of: |this| > 0";
        assert scalar != 0 : "Violation of: scalar != 0";

        for (int i = 0; i < this.colSize(); i++) {
            this.divRow(i, scalar);
        }
    }

    @Override
    public final void pow(final int scalar) {
        this.assertSquare();
        assert scalar > 0 : "Violation of: scalar > 0";

        final Matrix base = this.copy();
        final Matrix newMat = this.newInstance();
        newMat.resize(this.rowSize(), this.colSize());

        for (int i = 0; i < newMat.rowSize(); i++) {
            newMat.setElement(i, i, 1);
        }

        int k = scalar;

        while (k > 0) {
            if ((k % 2) == 1) {
                newMat.mul(base);
            }

            base.mul(base.copy());

            k /= 2;
        }

        this.transferFrom(newMat);
    }

    @Override
    public final void augment(final Vector v) {
        this.assertCol(0, v);

        final int rowSize = this.rowSize() + 1;

        final Matrix newMat = this.newInstance();
        newMat.resize(rowSize, this.colSize());

        for (int i = 0; i < this.colSize(); i++) {
            final Vector row = this.getRow(i);
            final Vector newRow = row.newInstance();
            newRow.resize(rowSize);

            for (int j = 0; j < row.size(); j++) {
                newRow.set(j, row.get(j));
            }

            newRow.set(row.size(), v.get(i));
            newMat.setRow(i, newRow);
        }

        this.transferFrom(newMat);
    }

    @Override
    public final void augment(final Matrix m) {
        assert this.rowSize() > 0 : "Violation of: |this| > 0";
        assert m != null : "Violation of: m is not null";
        assert m != this : "Violation of: m != this";
        assert m.colSize() == this
                .colSize() : "Violation of: |m.rows| == |this.rows|";

        final int rowSize = this.rowSize() + m.rowSize();

        final Matrix newMat = this.newInstance();
        newMat.resize(rowSize, this.colSize());

        for (int i = 0; i < this.colSize(); i++) {
            final Vector row = this.getRow(i);
            final Vector newRow = row.newInstance();
            newRow.resize(rowSize);

            for (int j = 0; j < rowSize; j++) {
                double elem = 0;

                if (j < row.size()) {
                    elem = row.get(j);
                } else {
                    elem = m.getElement(i, j - row.size());
                }

                newRow.set(j, elem);
            }

            newMat.setRow(i, newRow);
        }

        this.transferFrom(newMat);
    }

    @Override
    public final Matrix slice(final int rowStart, final int rowEnd,
            final int colStart, final int colEnd) {
        this.assertCol(rowStart);
        this.assertCol(rowEnd - 1);
        this.assertRow(colStart);
        this.assertRow(colEnd - 1);
        assert this.rowSize() > 0 : "Violation of: |this| > 0";
        assert rowStart < rowEnd : "Violation of: rowStart < rowEnd";
        assert colStart < colEnd : "Violation of: colStart < colEnd";

        final int rowSize = rowEnd - rowStart;
        final int colSize = colEnd - colStart;

        final Matrix subMat = this.newInstance();
        subMat.resize(rowSize, colSize);

        for (int i = colStart; i < colEnd; i++) {
            final Vector row = this.getRow(i);
            final Vector newRow = row.newInstance();
            newRow.resize(rowSize);

            for (int j = rowStart; j < rowEnd; j++) {
                newRow.set(j - rowStart, row.get(j));
            }

            subMat.setRow(i - colStart, newRow);
        }

        return subMat;
    }

    // #endregion

    // #region Matrix Properties

    @Override
    public final double determinant() {
        this.assertSquare();

        double det = 0;

        switch (this.rowSize()) {
            case 1: {
                det = this.getElement(0, 0);
                break;
            }
            case 2: {
                final double a = this.getElement(0, 0);
                final double b = this.getElement(0, 1);
                final double c = this.getElement(1, 0);
                final double d = this.getElement(1, 1);

                det = (a * d) - (b * c);
                break;
            }
            case COFACTOR_SIZE: {
                final double a = this.getElement(0, 0);
                final double b = this.getElement(0, 1);
                final double c = this.getElement(0, 2);
                final double d = this.getElement(1, 0);
                final double e = this.getElement(1, 1);
                final double f = this.getElement(1, 2);
                final double g = this.getElement(2, 0);
                final double h = this.getElement(2, 1);
                final double i = this.getElement(2, 2);

                final double det1 = (e * i) - (f * h);
                final double det2 = (d * i) - (f * g);
                final double det3 = (d * h) - (e * g);

                det = (a * det1) - (b * det2) + (c * det3);
                break;
            }
            default: {
                final Vector coeffs = this.getRow(0);

                for (int i = 0; i < coeffs.size(); i++) {
                    if ((i % 2) == 1) {
                        coeffs.set(i, coeffs.get(i) * -1);
                    }
                }

                for (int i = 0; i < this.rowSize(); i++) {
                    final Matrix subMat = this.copy();
                    subMat.delRow(0);
                    subMat.delColumn(i);

                    det += coeffs.get(i) * subMat.determinant();
                }

                break;
            }
        }

        return det;
    }

    @Override
    public final double trace() {
        this.assertSquare();

        double trace = 0;

        for (int i = 0; i < this.rowSize(); i++) {
            trace += this.getElement(i, i);
        }

        return trace;
    }

    @Override
    public final int rank() {
        assert this.rowSize() > 0 : "Violation of: |this| > 0";

        final int colSize = this.colSize();

        int rank = colSize;

        final Matrix red = this.copy();
        red.reduce();

        for (int i = 0; i < colSize; i++) {
            final Vector row = red.getRow(i);

            if (Math.abs(row.dot(row.copy())) < Vector.EPSILON) {
                rank--;
            }
        }

        return rank;
    }

    @Override
    public final Matrix identity(final int size) {
        assert size > 1 : "Violation of: size > 1";

        final Matrix m = this.newInstance();
        m.resize(size, size);

        for (int i = 0; i < size; i++) {
            m.setElement(i, i, 1);
        }

        return m;
    }

    // #endregion

    // #region Matrix Algorithms

    @Override
    public final void reduce() {
        assert this.rowSize() > 0 : "Violation of: |this| > 0";

        final int rowSize = this.rowSize();
        final int colSize = this.colSize();

        double pivot = 0;
        int r = 0;
        int c = 0;
        while ((c < rowSize) && (r < colSize)) {
            int pivotR = -1;

            // Find a pivot (non-0 entry)
            int i = r;
            while ((i < colSize) && (pivotR == -1)) {
                final double elem = this.getElement(i, c);

                if (Math.abs(elem) >= Vector.EPSILON) {
                    pivotR = i;
                } else {
                    i++;
                }
            }

            // Skip if all were 0 in this row
            if (pivotR != -1) {
                if (pivotR != r) {
                    this.swapRows(r, pivotR);
                }

                // Normalize leading entry to 1
                pivot = this.getElement(r, c);
                this.divRow(r, pivot);

                // Eliminate rows above and below
                for (int j = 0; j < colSize; j++) {
                    if (j != r) {
                        final double scalar = this.getElement(j, c);
                        final Vector subRow = this.getRow(r);
                        subRow.mul(scalar);

                        this.subRow(j, subRow);
                    }
                }
            }

            r++;
            c++;
        }

        // Fix near-0 elements.
        for (int i = 0; i < colSize; i++) {
            for (int j = 0; j < rowSize; j++) {
                final double elem = this.getElement(i, j);

                if (Math.abs(elem) < Vector.EPSILON) {
                    this.setElement(i, j, 0);
                }
            }
        }

    }

    @Override
    public final void transpose() {
        assert this.rowSize() > 0 : "Violation of: |this| > 0";

        final Matrix newMat = this.newInstance();
        newMat.resize(this.colSize(), this.rowSize());

        for (int i = 0; i < this.rowSize(); i++) {
            final Vector col = this.getColumn(i);

            newMat.setRow(i, col.asRow());
        }

        this.transferFrom(newMat);
    }

    @Override
    public final void invert() {
        this.assertSquare();
        assert this.rank() == this
                .rowSize() : "Violation of: rank(this) == |this.cols|";
        assert this.determinant() != 0 : "Violation of: det(this) != 0";

        final int size = this.rowSize();

        final Matrix newMat = this.copy();
        newMat.augment(this.identity(size));

        newMat.reduce();

        this.transferFrom(newMat.slice(size, size * 2, 0, size));
    }

    // #endregion

    // #region Matrix Decompositions

    @Override
    public final void qrDecompose(final Matrix q, final Matrix r) {
        assert this.rowSize() > 0 : "Violation of: |this| > 0";
        assert q != null : "Violation of: q is not null";
        assert r != null : "Violation of: r is not null";
        assert q != r : "Violation of: q != r";
        assert q != this : "Violation of: q != this";
        assert r != this : "Violation of: r != this";
        assert this.rank() == this
                .rowSize() : "Violation of: rank(this) == |this.cols|";
        assert this.colSize() >= this
                .rowSize() : "Violation of: |this.cols| >= |this.rows|";

        final int rowSize = this.rowSize();
        final int colSize = this.colSize();

        q.resize(rowSize, colSize);
        r.resize(rowSize, rowSize);

        for (int i = 0; i < rowSize; i++) {
            final Vector v = this.getColumn(i);

            for (int j = 0; j < i; j++) {
                final Vector qCol = q.getColumn(j);
                final double prod = v.dot(qCol);

                r.setElement(j, i, prod);

                qCol.mul(prod);
                v.sub(qCol);
            }

            final double norm = v.magnitude();
            r.setElement(i, i, norm);

            v.div(norm);

            q.setColumn(i, v);
        }
    }

    // #endregion

    // #region Matrix Copying

    @Override
    public final Matrix copy() {
        final Matrix newMat = this.newInstance();

        final int rowSize = this.rowSize();
        final int colSize = this.colSize();

        if (rowSize > 0) {
            newMat.resize(rowSize, colSize);

            for (int i = 0; i < colSize; i++) {
                final Vector row = this.getRow(i);
                newMat.setRow(i, row);
            }
        }

        return newMat;
    }

    // #endregion

    // #region Object Overrides

    @Override
    public final String toString() {
        String str = "Matrix(value=[";

        if (this.colSize() > 0) {
            str += "\n";

            for (int i = 0; i < this.colSize(); i++) {
                str += "[";

                for (int j = 0; j < (this.rowSize() - 1); j++) {
                    str += this.getElement(i, j) + " ";
                }

                str += this.getElement(i, this.rowSize() - 1) + "]\n";
            }
        }

        str += "])";

        return str;
    }

    @Override
    public final boolean equals(final Object o) {
        boolean eq = true;

        if (o == this) {
            eq = true;
        } else if (o == null) {
            eq = false;
        } else if (!(o instanceof Matrix)) {
            eq = false;
        } else {
            final Matrix oL = (Matrix) o;

            final Iterator<Vector> it = this.iterator();
            final Iterator<Vector> oIt = oL.iterator();

            eq = (this.rowSize() == oL.rowSize())
                    && (this.colSize() == oL.colSize());

            while (it.hasNext() && oIt.hasNext() && eq) {
                eq = it.next().equals(oIt.next());
            }

            assert it.hasNext() == oIt.hasNext();
        }

        return eq;
    }

    /**
     * This implementation is based on the Java Array hashCode.
     *
     * @see java.util.Arrays#hashCode()
     * @see java.lang.Object#hashCode()
     */
    @Override
    public final int hashCode() {
        final int primeFactor = 31;
        int hashCode = 1;

        for (final Vector row : this) {
            hashCode *= primeFactor;
            hashCode += row.hashCode();
        }

        return hashCode;
    }

    // #endregion
}
