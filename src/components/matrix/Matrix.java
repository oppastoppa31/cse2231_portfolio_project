package components.matrix;

import components.vector.Vector;

/**
 * {@code Matrix} enhanced with secondary methods.
 *
 * @author Andrew Langan
 */
public interface Matrix extends MatrixKernel {
    //#region Row Operators

    /**
     * Adds v to row {@code row} of {@code this}.
     *
     * @param row
     *            The row number to replace.
     * @param v
     *            The {@code Vector} to add.
     * @return The old row as a row-vector.
     *
     * @requires <pre>
     * - |this| > 0
     * - 0 <= row < |this.rows|
     * - v is not null
     * - v is a row-vector
     * - |v| == |this.rows[row]|
     * </pre>
     * @updates this
     * @ensures addRow = #this.rows[row] and this[row] = #this[row] + v
     */
    Vector addRow(int row, Vector v);

    /**
     * Subtracts v from row {@code row} of {@code this}.
     *
     * @param row
     *            The row number to replace.
     * @param v
     *            The {@code Vector} to subtract.
     * @return The old row as a row-vector.
     *
     * @requires <pre>
     * - |this| > 0
     * - 0 <= row < |this.rows|
     * - v is not null
     * - v is a row-vector
     * - |v| == |this.rows[row]|
     * </pre>
     * @updates this
     * @ensures subRow = #this.rows[row] and this[row] = #this[row] - v
     */
    Vector subRow(int row, Vector v);

    /**
     * Multiplies row {@code row} of {@code this} by {@code scalar}.
     *
     * @param row
     *            The row number to replace.
     * @param scalar
     *            The scalar to multiply by.
     * @return The old row as a row-vector.
     *
     * @requires <pre>
     * - |this| > 0
     * - 0 <= row < |this.rows|
     * </pre>
     * @updates this
     * @ensures mulRow = #this.rows[row] and this[row] = #this[row] * v
     */
    Vector mulRow(int row, double scalar);

    /**
     * Divides row {@code row} of {@code this} by {@code scalar}.
     *
     * @param row
     *            The row number to replace.
     * @param scalar
     *            The scalar to divide by.
     * @return The old row as a row-vector.
     *
     * @requires <pre>
     * - |this| > 0
     * - 0 <= row < |this.rows|
     * - scalar != 0
     * </pre>
     * @updates this
     * @ensures divRow = #this.rows[row] and this[row] = #this[row] / v
     */
    Vector divRow(int row, double scalar);

    //#endregion

    //#region Matrix Operators

    /**
     * Adds {@code m} to {@code this}.
     *
     * @param m
     *            The {@code Matrix} to add.
     *
     * @requires <pre>
     * - |this| > 0
     * - m is not null
     * - m != this
     * - |this| == |m|
     * </pre>
     * @updates this
     * @restores m
     * @ensures this = #this + m
     */
    void add(Matrix m);

    /**
     * Subtracts {@code m} from {@code this}.
     *
     * @param m
     *            The {@code Matrix} to subtract.
     *
     * @requires <pre>
     * - |this| > 0
     * - m is not null
     * - m != this
     * - |this| == |m|
     * </pre>
     * @updates this
     * @restores m
     * @ensures this = #this - m
     */
    void sub(Matrix m);

    /**
     * Multiplies {@code this} by {@code m}.
     *
     * @param m
     *            The right-hand side {@code Matrix}.
     *
     * @requires <pre>
     * - |this| > 0
     * - m is not null
     * - m != this
     * - |m.rows| == |this.cols|
     * </pre>
     * @updates this
     * @restores m
     * @ensures this = #this * m
     */
    void mul(Matrix m);

    /**
     * Multiplies {@code this} by {@code v}.
     *
     * @param v
     *            The right-hand side {@code Vector}.
     *
     * @requires <pre>
     * - |this| > 0
     * - v is not null
     * - |this.cols| == (|v| if v.row else 1)
     * </pre>
     * @updates this
     * @restores v
     * @ensures this = #this * v
     */
    void mul(Vector v);

    /**
     * Multiplies {@code this} by {@code scalar}.
     *
     * @param scalar
     *            The scalar to multiply by.
     *
     * @requires <pre>
     * - |this| > 0
     * </pre>
     * @updates this
     * @ensures this[i][j] = #this[i][j] * scalar
     */
    void mul(double scalar);

    /**
     * Divides {@code this} by {@code scalar}.
     *
     * @param scalar
     *            The scalar to divide by.
     *
     * @requires <pre>
     * - |this| > 0
     * - scalar != 0
     * </pre>
     * @updates this
     * @ensures this[i][j] = #this[i][j] / scalar
     */
    void div(double scalar);

    /**
     * Raises {@code this} to the {@code power} power.
     *
     * @param power
     *            The power to raise to.
     *
     * @requires <pre>
     * - |this| > 0
     * - |this.rows| == |this.cols|
     * - power > 0
     * </pre>
     * @updates this
     * @ensures this = (#this)^(power)
     */
    void pow(int power);

    /**
     * Augments {@code this} with {@code v} by appending it to the right.
     *
     * @param v
     *            The vector to add.
     *
     * @requires <pre>
     * - |this| > 0
     * - v is not null
     * - v is a column-vector
     * - |v| == |this.rows|
     * </pre>
     * @updates this
     * @restores v
     * @ensures this.cols = #this.cols + v
     */
    void augment(Vector v);

    /**
     * Augments {@code this} with {@code m} by appending it to the right.
     *
     * @param m
     *            The {@code Matrix} to add.
     *
     * @requires <pre>
     * - |this| > 0
     * - m is not null
     * - m != this
     * - |m.rows| == |this.rows|
     * </pre>
     * @updates this
     * @restores m
     * @ensures this.cols = #this.cols + m.cols
     */
    void augment(Matrix m);

    /**
     * Gets a sub-matrix from {@code this}.
     *
     * @param rowStart
     *            Where within the row to start.
     * @param rowEnd
     *            Where within the row to end (exclusive).
     * @param colStart
     *            Where within the column to start.
     * @param colEnd
     *            Where within the column to end (exclusive).
     * @return The sub-matrix consisting of rows [{@code colStart},
     *         {@code colEnd}) and columns [{@code rowStart}, {@code rowEnd}).
     *
     * @requires <pre>
     * - |this| > 0
     * - 0 <= rowStart < rowEnd <= |this.rows|
     * - 0 <= colStart < colEnd <= |this.cols|
     * </pre>
     * @ensures slice = this[rowStart:rowEnd][colStart:colEnd]
     */
    Matrix slice(int rowStart, int rowEnd, int colStart, int colEnd);

    //#endregion

    //#region Matrix Properties

    /**
     * Calculates the determinant of {@code this}.
     *
     * @return The determinant of {@code this}.
     *
     * @requires <pre>
     * - |this| > 0
     * - |this.rows| == |this.cols|
     * </pre>
     * @ensures determinant = det(#this)
     */
    double determinant();

    /**
     * Calculates the trace of {@code this}.
     *
     * @return The trace of {@code this}.
     *
     * @requires <pre>
     * - |this| > 0
     * - |this.rows| == |this.cols|
     * </pre>
     * @ensures trace = tr(#this)
     */
    double trace();

    /**
     * Calculates the rank of {@code this}.
     *
     * @return The rank of {@code this}.
     *
     * @requires <pre>
     * - |this| > 0
     * </pre>
     * @ensures rank = rank(#this)
     */
    int rank();

    /**
     * Creates the identity {@code Matrix} of size {@code size}.
     *
     * @param size
     *            The size of the identity {@code Matrix}.
     * @return The new identity {@code Matrix}.
     *
     * @requires size > 1
     * @ensures identity[i][j] = 1 if i == j else 0
     */
    Matrix identity(int size);

    //#endregion

    //#region Matrix Algorithms

    /**
     * Row-reduces {@code this}.
     *
     * @requires <pre>
     * - |this| > 0
     * </pre>
     * @updates this
     * @ensures this = rref(#this)
     */
    void reduce();

    /**
     * Transposes {@code this} such that the rows and columns of {@code this}
     * are swapped.
     *
     * @requires <pre>
     * - |this| > 0
     * </pre>
     * @updates this
     * @ensures this = (#this)^(T)
     */
    void transpose();

    /**
     * Inverts {@code this} such that {@code this} * {@code this.invert()} =
     * {@code I}.
     *
     * @requires <pre>
     * - |this| > 0
     * - |this.rows| == |this.cols|
     * - rank(this) == |this.cols|
     * - det(this) != 0
     * </pre>
     * @updates this
     * @ensures this = (#this)^(-1)
     */
    void invert();

    //#endregion

    //#region Matrix Decompositions

    /**
     * Performs QR Decomposition on {@code this}.
     *
     * @param q
     *            The orthogonal {@code Matrix}.
     * @param r
     *            The upper-triangular {@code Matrix}.
     *
     * @requires <pre>
     * - |this| > 0
     * - q is not null
     * - r is not null
     * - q != r != this
     * - rank(this) == |this.cols|
     * - |this.cols| >= this.rows|
     * </pre>
     * @updates q
     * @updates r
     * @ensures q * r == this
     */
    void qrDecompose(Matrix q, Matrix r);

    //#endregion

    //#region Matrix Copying

    /**
     * Creates a copy of the matrix represented by {@code this}.
     *
     * @return A new copy of {@code this}.
     */
    Matrix copy();

    //#endregion

    //#region Object Overrides

    @Override
    String toString();

    @Override
    boolean equals(Object o);

    @Override
    int hashCode();

    //#endregion
}
