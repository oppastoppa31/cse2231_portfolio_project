package components.vector;

import components.matrix.Matrix;

/**
 * {@code Vector} enhanced with secondary methods.
 *
 * @author Andrew Langan
 */
public interface Vector extends VectorKernel {
    /**
     * Epsilon value for comparing two doubles.
     */
    double EPSILON = 1e-6;

    //#region Vector Operators

    /**
     * Adds {@code v} to {@code this}.
     *
     * @param v
     *            The {@code Vector} to add to {@code this}.
     *
     * @requires <pre>
     * - |this| > 0
     * - v is not null
     * - v != this
     * - v.row == this.row
     * </pre>
     * @updates this
     * @restores v
     * @ensures this = #this + v
     */
    void add(Vector v);

    /**
     * Subtracts {@code v} from {@code this}.
     *
     * @param v
     *            The {@code Vector} to subtract from {@code this}.
     *
     * @requires <pre>
     * - |this| > 0
     * - v is not null
     * - v != this
     * - v.row == this.row
     * </pre>
     * @updates this
     * @restores v
     * @ensures this = #this - v
     */
    void sub(Vector v);

    /**
     * Multiplies {@code this} by {@code m} and returns the resultant
     * {@code Matrix}.
     *
     * @param m
     *            The right-hand side of the vector-matrix multiplication.
     * @return The resultant {@code Matrix}.
     *
     * @requires <pre>
     * - |this| > 0
     * - m is not null
     * - |m.rows| == (|this| if this.row else 1)
     * </pre>
     * @restores m
     * @ensures mul = #this * m
     */
    Matrix mul(Matrix m);

    /**
     * Multiplies {@code this} by {@code scalar}.
     *
     * @param scalar
     *            The scalar value to multiply {@code this} by.
     *
     * @requires <pre>
     * - |this| > 0
     * </pre>
     * @updates this
     * @ensures this = #this * scalar
     */
    void mul(double scalar);

    /**
     * Divides {@code this} by {@code scalar}.
     *
     * @param scalar
     *            The scalar value to divide {@code this} by.
     *
     * @requires <pre>
     * - |this| > 0
     * - scalar != 0
     * </pre>
     * @updates this
     * @ensures this = #this / scalar
     */
    void div(double scalar);

    /**
     * Computes the element-wise power of {@code this}.
     *
     * @param power
     *            The power to raise {@code this} to.
     *
     * @requires <pre>
     * - |this| > 0
     * - power > 0
     * </pre>
     * @updates this
     * @ensures this[i] = (#this[i])^(power)
     */
    void pow(int power);

    //#endregion

    //#region Vector Properties

    /**
     * Compute the magnitude of the {@code Vector} represented by {@code this}.
     *
     * @return The magnitude.
     *
     * @requires <pre>
     * - |this| > 0
     * </pre>
     * @ensures magnitude = ||this||
     */
    double magnitude();

    //#endregion

    //#region Vector Products

    /**
     * Computes the dot-product between the value of {@code this} and {@code v}.
     *
     * @param v
     *            The second {@code Vector} to calculate the dot-product with.
     * @return The dot-product.
     *
     * @requires <pre>
     * - |this| > 0
     * - v is not null
     * - v != this
     * - |v| == |this|
     * </pre>
     * @restores v
     * @ensures dot = sum(#this[i] * v[i])
     */
    double dot(Vector v);

    /**
     * Computes the cross-product between the value of {@code this} and
     * {@code v}.
     *
     * @param v
     *            The second {@code Vector} to calculate the cross-product with.
     *
     * @requires <pre>
     * - |this| == 3
     * - v is not null
     * - v != this
     * - |v| == 3
     * - v.row == this.row
     * </pre>
     * @updates this
     * @restores v
     * @ensures this = #this x v
     */
    void cross(Vector v);

    /**
     * Computes the outer-product between the value of {@code this} and
     * {@code v}.
     *
     * @param v
     *            The second {@code Vector} to calculate the outer-product with.
     * @param m
     *            The outer-product.
     *
     * @requires <pre>
     * - |this| > 0
     * - v is not null
     * - v != this
     * - |v| == |this|
     * - m is not null
     * </pre>
     * @restores v
     * @updates m
     * @ensures m.rows[i] = #this[i] * v
     */
    void outer(Vector v, Matrix m);

    //#endregion

    //#region Vector Algorithms

    /**
     * Projects {@code this} onto {@code v}.
     *
     * @param v
     *            The {@code Vector} to project onto.
     *
     * @requires <pre>
     * - |this| > 0
     * - v is not null
     * - v != this
     * - |v| == |this|
     * - ||v|| != 0
     * - v.row == this.row
     * </pre>
     * @updates this
     * @restores v
     * @ensures this = proj_v(#this)
     */
    void project(Vector v);

    /**
     * Extracts the part of {@code this} perpendicular to {@code v}.
     *
     * @param v
     *            The {@code Vector} to project onto.
     *
     * @requires <pre>
     * - |this| > 0
     * - v is not null
     * - v != this
     * - |v| == |this|
     * - ||v|| != 0
     * - v.row == this.row
     * </pre>
     * @updates this
     * @restores v
     * @ensures this = #this - proj_v(#this)
     */
    void reject(Vector v);

    //#endregion

    //#region Vector Copying

    /**
     * Creates a copy of the {@code Vector} represented by {@code this}.
     *
     * @return A new copy of {@code this}.
     *
     * @ensures copy = #this and copy != this
     */
    Vector copy();

    /**
     * Creates a copy of the {@code Vector} represented by {@code this}, as a
     * row-vector.
     *
     * @return A new copy of {@code this} as a row-vector.
     *
     * @ensures asRow[i] = #this[i] and asRow.row = true
     */
    Vector asRow();

    /**
     * Creates a copy of the {@code Vector} represented by {@code this}, as a
     * column-vector.
     *
     * @return A new copy of {@code this} as a column-vector.
     *
     * @ensures asCol[i] = #this[i] and asCol.row = false
     */
    Vector asCol();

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
