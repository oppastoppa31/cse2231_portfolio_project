package components.vector;

import java.util.Iterator;

import components.map.Map;
import components.map.Map1L;
import components.matrix.Matrix;

/**
 * {@code Vector} secondary-method implementations.
 *
 * @note By package-wide convention, all references are non-null.
 *
 * @author Andrew Langan
 */
public abstract class VectorSecondary implements Vector {
    /**
     * How many {@code Vector} elements are needed to compute a cross-product.
     */
    private static final int CROSS_LEN = 3;

    /**
     * Asserts that {@code pos} is a valid index within {@code this}.
     *
     * @param pos
     *            The position that will be modified.
     *
     * @ensures |this| > 0 and 0 <= pos < |this|
     */
    protected abstract void assertSize(int pos);

    /**
     * Asserts that an operation between {@code this} and {@code v} is valid.
     *
     * @param row
     *            Whether {@code this} and {@code v} need to be both have the
     *            same value for {@code row}.
     * @param v
     *            The {@code Vector} that will modify {@code this}.
     *
     * @ensures |this| > 0 and v is not null and |v| == |this| and v.row ==
     *          this.row
     */
    private void assertValid(final boolean row, final Vector v) {
        assert this.size() > 0 : "Violation of: |this| > 0";
        assert v != null : "Violation of: v is not null";
        assert v != this : "Violation of: v != this";
        assert v.size() == this.size() : "Violation of: |v| == |this|";

        if (row) {
            assert v.isRow() == this
                    .isRow() : "Violation of: v.row == this.row";
        }
    }

    //#region Vector Operators

    @Override
    public final void add(final Vector v) {
        this.assertValid(true, v);

        for (int i = 0; i < this.size(); i++) {
            final double elem = this.get(i) + v.get(i);

            this.set(i, elem);
        }
    }

    @Override
    public final void sub(final Vector v) {
        this.assertValid(true, v);

        for (int i = 0; i < this.size(); i++) {
            final double elem = this.get(i) - v.get(i);

            this.set(i, elem);
        }
    }

    @Override
    public final Matrix mul(final Matrix m) {
        assert this.size() > 0 : "Violation of: |this| > 0";
        assert m != null : "Violation of: v is not null";

        final Matrix newMat = m.newInstance();

        if (this.isRow()) {
            assert this.size() == m
                    .colSize() : "Violation of: |this| == |m.rows|";

            final int rowSize = m.rowSize();

            newMat.resize(rowSize, 1);

            for (int i = 0; i < rowSize; i++) {
                final Vector col = m.getColumn(i);

                newMat.setElement(0, i, this.dot(col));
            }
        } else {
            assert m.colSize() == 1 : "Violation of: |m.rows| == 1";

            this.outer(m.getRow(0), newMat);
        }

        return newMat;
    }

    @Override
    public final void mul(final double scalar) {
        assert this.size() > 0 : "Violation of: |this| > 0";

        for (int i = 0; i < this.size(); i++) {
            final double elem = this.get(i) * scalar;

            this.set(i, elem);
        }
    }

    @Override
    public final void div(final double scalar) {
        assert this.size() > 0 : "Violation of: |this| > 0";
        assert Math.abs(scalar) > EPSILON : "Violation of: scalar > 0";

        for (int i = 0; i < this.size(); i++) {
            final double elem = this.get(i) / scalar;

            this.set(i, elem);
        }
    }

    @Override
    public final void pow(final int power) {
        assert this.size() > 0 : "Violation of: |this| > 0";
        assert power > 0 : "Violation of: power > 0";

        final Map<Double, Double> powers = new Map1L<>();

        for (int i = 0; i < this.size(); i++) {
            final double base = this.get(i);

            if (!powers.hasKey(base)) {
                powers.add(base, Math.pow(base, power));
            }

            this.set(i, powers.value(base));
        }
    }

    //#endregion

    //#region Vector Properties

    @Override
    public final double magnitude() {
        assert this.size() > 0 : "Violation of: |this| > 0";

        return Math.sqrt(this.dot(this.copy()));
    }

    //#endregion

    //#region Vector Products

    @Override
    public final double dot(final Vector v) {
        this.assertValid(false, v);

        final int size = this.size();

        double sum = 0;

        for (int i = 0; i < size; i++) {
            sum += this.get(i) * v.get(i);
        }

        return sum;
    }

    @Override
    public final void cross(final Vector v) {
        this.assertValid(true, v);
        assert this
                .size() == VectorSecondary.CROSS_LEN : "Violation of: |this| == 3";

        final double x = (this.get(1) * v.get(2)) - (this.get(2) * v.get(1));
        final double y = (this.get(2) * v.get(0)) - (this.get(0) * v.get(2));
        final double z = (this.get(0) * v.get(1)) - (this.get(1) * v.get(0));

        this.set(0, x);
        this.set(1, y);
        this.set(2, z);
    }

    @Override
    public final void outer(final Vector v, final Matrix m) {
        assert this.size() > 0 : "Violation of: |this| > 0";
        assert v != null : "Violation of: v is not null";
        assert v != this : "Violation of: v != this";
        assert m != null : "Violation of: m is not null";

        final int rowSize = v.size();
        final int colSize = this.size();

        m.resize(rowSize, colSize);

        for (int i = 0; i < colSize; i++) {
            m.setRow(i, v.asRow());
            m.mulRow(i, this.get(i));
        }
    }

    //#endregion

    //#region Vector Algorithms

    @Override
    public final void project(final Vector v) {
        this.assertValid(true, v);
        assert v.magnitude() != 0 : "Violation of: ||v|| != 0";

        final double top = this.dot(v);
        final double bot = v.dot(v.copy());

        this.transferFrom(v.copy());
        this.mul(top);
        this.div(bot);
    }

    @Override
    public final void reject(final Vector v) {
        this.assertValid(true, v);
        assert Math.abs(v.magnitude()) > EPSILON : "Violation of: ||v|| != 0";

        final Vector old = this.copy();
        old.project(v);

        this.sub(old);
    }

    //#endregion

    //#region Vector Copying

    /**
     * Creates a copy of the elements of {@code this}, as a row-vector or
     * column-vector.
     *
     * @param row
     *            Whether to create the copy as a row-vector.
     * @return A new copy of {@code this}.
     */
    protected final Vector copy(final boolean row) {
        final Vector copy = this.newInstance();
        copy.setRow(row);

        final int size = this.size();

        if (size > 0) {
            copy.resize(size);

            for (int i = 0; i < size; i++) {
                copy.set(i, this.get(i));
            }
        }

        return copy;
    }

    @Override
    public final Vector copy() {
        return this.copy(this.isRow());
    }

    @Override
    public final Vector asRow() {
        return this.copy(true);
    }

    @Override
    public final Vector asCol() {
        return this.copy(false);
    }

    //#endregion

    //#region Object Overrides

    @Override
    public final String toString() {
        String str = "Vector(row=";

        str += this.isRow() + ", value=[";

        if (this.size() > 0) {
            for (int i = 0; i < (this.size() - 1); i++) {
                str += this.get(i) + " ";
            }

            str += this.get(this.size() - 1);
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
        } else if (!(o instanceof Vector)) {
            eq = false;
        } else {
            final Vector oL = (Vector) o;

            final Iterator<Double> it = this.iterator();
            final Iterator<Double> oIt = oL.iterator();

            eq = (this.size() == oL.size()) && (this.isRow() == oL.isRow());

            while (it.hasNext() && oIt.hasNext() && eq) {
                final double x = it.next();
                final double oX = oIt.next();

                eq = Math.abs(x - oX) < EPSILON;
            }

            assert it.hasNext() == oIt.hasNext();
        }

        return eq;
    }

    /**
     * The implementation is based on the Java Array hashCode.
     *
     * @see java.util.Arrays#hashCode()
     * @see java.lang.Object#hashCode()
     */
    @Override
    public final int hashCode() {
        final int primeFactor = 31;
        int hashCode = 1;

        for (final double elem : this) {
            hashCode *= primeFactor;
            hashCode += elem;
        }

        if (this.isRow()) {
            hashCode++;
        }

        return hashCode;
    }

    //#endregion
}
