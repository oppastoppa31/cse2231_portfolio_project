package components.matrix;

import java.util.Iterator;

import components.standard.Standard;
import components.vector.Vector;

/**
 * {@code Matrix} primary methods.
 *
 * @author Andrew Langan
 */
public interface MatrixKernel extends Standard<Matrix>, Iterable<Vector> {
    //#region Elements

    /**
     * Gets the element at {@code row}, {@code col} in {@code this}.
     *
     * @param row
     *            The row index of the element to get.
     * @param col
     *            The column index of the element to get.
     * @return The value of the element.
     *
     * @requires <pre>
     * - |this| > 0
     * - 0 <= row < |this.rows|
     * - 0 <= col < |this.cols|
     * </pre>
     * @ensures getElement = #this[row][col]
     */
    double getElement(int row, int col);

    /**
     * Sets the element at {@code row}, {@code col} in {@code this} to
     * {@code value}.
     *
     * @param row
     *            The row index of the element to get.
     * @param col
     *            The column index of the element to get.
     * @param value
     *            The new value for the element.
     * @return The old value of the element.
     *
     * @requires <pre>
     * - |this| > 0
     * - 0 <= row < |this.rows|
     * - 0 <= col < |this.cols|
     * </pre>
     * @updates this
     * @ensures setElement = #this[row][col] and this[row][col] = value
     */
    double setElement(int row, int col, double value);

    //#endregion

    //#region Rows

    /**
     * Gets row number {@code row} of {@code this}.
     *
     * @param row
     *            The row number to get.
     * @return The row as a row-vector.
     *
     * @requires <pre>
     * - |this| > 0
     * - 0 <= row < |this.rows|
     * </pre>
     * @ensures getRow = this.rows[row]
     */
    Vector getRow(int row);

    /**
     * Updates row {@code row} of {@code this}.
     *
     * @param row
     *            The row number to replace.
     * @param v
     *            The new {@code Vector} to set.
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
     * @ensures setRow = #this.rows[row] and this.rows[row] = v
     */
    Vector setRow(int row, Vector v);

    /**
     * Deletes row number {@code row} of {@code this}.
     *
     * @param row
     *            The row number to delete.
     * @return The row as a row-vector.
     *
     * @requires <pre>
     * - |this| > 0
     * - 0 <= row < |this.rows|
     * </pre>
     * @ensures delRow = #this.rows[row] and this = #this - this[row]
     */
    Vector delRow(int row);

    /**
     * Swaps rows {@code row1} and {@code row2} of {@code this}.
     *
     * @param row1
     *            The first row to swap.
     * @param row2
     *            The second row to swap.
     *
     * @requires <pre>
     * - |this| > 0
     * - 0 <= row1 < |this.rows|
     * - 0 <= row2 < |this.rows|
     * - row1 != row2
     * </pre>
     * @ensures this.rows[row1] = #this.rows[row2] and this.rows[row2] =
     *          #this.rows[row1]
     */
    void swapRows(int row1, int row2);

    //#endregion

    //#region Columns

    /**
     * Gets column number {@code col} of {@code this}.
     *
     * @param col
     *            The column number to get.
     * @return The column as a column-vector.
     *
     * @requires <pre>
     * - |this| > 0
     * - 0 <= col < |this.cols|
     * </pre>
     * @ensures getColumn = this.cols[col]
     */
    Vector getColumn(int col);

    /**
     * Sets column number {@code col} of {@code this} to {@code v}.
     *
     * @param col
     *            The column number to get.
     * @param v
     *            The new column-vector.
     * @return The old column as a column-vector.
     *
     * @requires <pre>
     * - |this| > 0
     * - 0 <= col < |this.cols|
     * - v is not null
     * - v is a column-vector
     * - |v| == |this.cols|
     * </pre>
     * @updates this
     * @ensures setColumn = #this.cols[col] and this.cols[col] = v
     */
    Vector setColumn(int col, Vector v);

    /**
     * Deletes column number {@code col} of {@code this}.
     *
     * @param col
     *            The column number to delete.
     * @return The column as a column-vector.
     *
     * @requires <pre>
     * - |this| > 0
     * - 0 <= col < |this.cols|
     * </pre>
     * @updates this
     * @ensures delColumn = #this.cols[col] and this = #this - this.cols[col]
     */
    Vector delColumn(int col);

    /**
     * Swaps columns {@code col1} and {@code col2} of {@code this}.
     *
     * @param col1
     *            The first column to swap.
     * @param col2
     *            The second column to swap.
     *
     * @requires <pre>
     * - |this| > 0
     * - 0 <= col1 < |this.cols|
     * - 0 <= col2 < |this.cols|
     * - col1 != col2
     * </pre>
     * @ensures this.cols[col1] = #this.cols[col2] and this.cols[col2] =
     *          #this.cols[col1]
     */
    void swapCols(int col1, int col2);

    //#endregion

    //#region Sizing

    /**
     * Gets the size of rows in the {@code Matrix}.
     *
     * @return The size of the rows.
     */
    int rowSize();

    /**
     * Gets the size of columns in the {@code Matrix}.
     *
     * @return The size of the columns.
     */
    int colSize();

    /**
     * Sets {@code this} to be a {@code Matrix} of size {@code rows} by
     * {@code cols}.
     *
     * @param rowSize
     *            The size of a row.
     * @param colSize
     *            The size of a column.
     *
     * @requires <pre>
     * - rowSize > 0
     * - colSize > 0
     * </pre>
     * @updates this
     * @ensures |this.rows| = colSize and |this.cols| = rowSize and this[i][j] =
     *          0
     */
    void resize(int rowSize, int colSize);

    //#endregion

    //#region Iterator

    /**
     * Provides an {@code Iterator} over the rows of {@code this}.
     *
     * @see java.lang.Iterable#iterator()
     */
    @Override
    Iterator<Vector> iterator();

    //#endregion
}
