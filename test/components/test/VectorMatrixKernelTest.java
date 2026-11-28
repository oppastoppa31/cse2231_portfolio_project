package components.test;

import static org.junit.Assert.assertEquals;

import components.matrix.Matrix;
import components.sequence.Sequence;
import components.vector.Vector;

/**
 * JUnit test fixture for {@code Matrix1}.
 *
 * @author Andrew Langan
 */
public abstract class VectorMatrixKernelTest {
    /**
     * Creates a new {@code Vector}.
     *
     * @return The new {@code Vector}.
     * @ensures createVector = new VectorImplementation()
     */
    protected abstract Vector createVector();

    /**
     * Invokes the appropriate {@code Matrix} constructor for the implementation
     * under test and returns the result.
     *
     * @return The new {@code Matrix}.
     * @ensures createMatrix = new MatrixImplementation()
     */
    protected abstract Matrix createMatrix();

    //#region Class Instantiation

    /**
     * Creates a {@code Vector} using elements.
     *
     * @param row
     *            Whether to return a row-vector.
     * @param elements
     *            Variable-args array of elements.
     * @return The new {@code Vector}.
     *
     * @requires <pre>
     * - |elements| > 0
     * </pre>
     * @ensures |createVector| == |elements| and createMatrix[i] = elements[i]
     *          and createVector.row = row
     */
    protected Vector createVector(final boolean row, final double... elements) {
        final Vector v = this.createVector();
        v.setRow(row);

        if (elements.length > 0) {
            v.resize(elements.length);
        }

        for (int i = 0; i < elements.length; i++) {
            v.set(i, elements[i]);
        }

        return v;
    }

    /**
     * Creates a {@code Matrix} using row-vectors.
     *
     * @param rows
     *            Variable-args array of row-vectors.
     * @return The new {@code Matrix}.
     *
     * @requires <pre>
     * - |rows| > 0
     * - |row[i]| > 0
     * - rows[i] is not null
     * </pre>
     * @ensures |createMatrix.rows| == |rows| and createMatrix.rows = rows
     */
    protected Matrix createMatrix(final Vector... rows) {
        final int colSize = rows.length;
        final int rowSize = rows[0].size();

        assert colSize > 0 : "Violation of: |rows| > 0";
        assert rowSize > 0 : "Violation of: |rows[i]| > 0";

        final Matrix m = this.createMatrix();
        m.resize(rowSize, colSize);

        for (int i = 0; i < colSize; i++) {
            assert rows[i] != null : "Violation of: rows[i] is not null";

            m.setRow(i, rows[i]);
        }

        return m;
    }

    /**
     * Creates a {@code Matrix} using a 2D-array of elements.
     *
     * @param elements
     *            2D-array of elements.
     * @return The new {@code Matrix}.
     *
     * @requires <pre>
     * - |elements.rows| > 0
     * - |elements.cols| > 0
     * </pre>
     * @ensures |createMatrix| == |elements| and createMatrix[i][j] =
     *          elements[i][j]
     */
    protected Matrix createMatrix(final double[][] elements) {
        final int rowSize = elements[0].length;
        final int colSize = elements.length;

        assert rowSize > 0 : "Violation of: |elements.cols| > 0";
        assert colSize > 0 : "Violation of: |elements.rows| > 0";

        final Matrix m = this.createMatrix();
        m.resize(rowSize, colSize);

        assertEquals(rowSize, m.rowSize());
        assertEquals(colSize, m.colSize());

        for (int i = 0; i < colSize; i++) {
            final Vector v = this.createVector(true, elements[i]);

            m.setRow(i, v);
        }

        return m;
    }

    //#endregion

    //#region Assert Statements

    /**
     * Asserts that a {@code Vector} has the expected state.
     *
     * @param v
     *            The {@code Vector} to test.
     * @param elements
     *            The expected elements of {@code v}.
     * @param row
     *            Whether or not {@code v} should be a row-vector.
     *
     * @requires <pre>
     * - v is not null
     * </pre>
     * @ensures |v| == |elements| and v[i] == elements[i] and v.row = row
     */
    protected static void assertVector(final Vector v, final double[] elements,
            final boolean row) {
        assert v != null : "Violation of: v is not null";

        final int size = elements.length;

        assertEquals(row, v.isRow());
        assertEquals(size, v.size());

        for (int i = 0; i < size; i++) {
            assertElement(elements[i], v.get(i));
        }
    }

    /**
     * Asserts that a {@code Vector} has the expected state.
     *
     * @param vE
     *            The expected {@code Vector}.
     * @param v
     *            The {@code Vector} to test.
     *
     * @requires <pre>
     * - v is not null
     * - vE is not null
     * - v != vE
     * </pre>
     * @ensures v[i] == vE[i] and v.row = vE.row
     */
    protected static void assertVector(final Vector vE, final Vector v) {
        assert vE != null : "Violation of: vE is not null";
        assert v != null : "Violation of: v is not null";
        assert v != vE : "Violation of: v != vE";

        assertEquals(vE, v);
    }

    /**
     * Asserts that a {@code Vector} has the expected state.
     *
     * @param v
     *            The {@code Vector} to test.
     * @param size
     *            The expected size of {@code v}.
     * @param row
     *            Whether or not {@code v} should be a row-vector.
     *
     * @requires <pre>
     * - v is not null
     * </pre>
     * @ensures |v| == size and v.row = row
     */
    protected static void assertVector(final Vector v, final int size,
            final boolean row) {
        assert v != null : "Violation of: v is not null";

        assertEquals(size, v.size());
        assertEquals(row, v.isRow());
    }

    /**
     * Asserts that a {@code Matrix} has the expected state.
     *
     * @param m
     *            The {@code Matrix} to test.
     * @param elements
     *            The expected elements of {@code m}.
     *
     * @requires <pre>
     * - m is not null
     * </pre>
     * @ensures |m.rows| == |elements.rows| and |m.cols| == |elements.cols| and
     *          m[i][j] == elements[i][j]
     */
    protected static void assertMatrix(final Matrix m,
            final double[][] elements) {
        assert m != null : "Violation of: m is not null";

        final int rowSize = elements[0].length;
        final int colSize = elements.length;

        assertEquals(rowSize, m.rowSize());
        assertEquals(colSize, m.colSize());

        for (int i = 0; i < colSize; i++) {
            for (int j = 0; j < rowSize; j++) {
                final double elem = m.getElement(i, j);

                assertElement(elements[i][j], elem);
            }
        }
    }

    /**
     * Asserts that a {@code Matrix} has the expected state.
     *
     * @param m
     *            The {@code Matrix} to test.
     * @param rows
     *            A {@code Sequence} of the expected row-vectors of {@code m}.
     *
     * @requires <pre>
     * - m is not null
     * - rows is not null
     * </pre>
     * @ensures |m.rows| == |rows| and m.rows[i] == rows[i]
     */
    protected static void assertMatrix(final Matrix m,
            final Sequence<Vector> rows) {
        assert m != null : "Violation of: m is not null";
        assert rows != null : "Violation of: rows is not null";

        final int rowSize = rows.entry(0).size();
        final int colSize = rows.length();

        assertEquals(rowSize, m.rowSize());
        assertEquals(colSize, m.colSize());

        for (int i = 0; i < colSize; i++) {
            final Vector rowE = rows.entry(i);
            final Vector row = m.getRow(i);

            assertEquals(rowE, row);
        }
    }

    /**
     * Asserts that a {@code Matrix} has the expected state.
     *
     * @param mE
     *            The expected {@code Matrix}.
     * @param m
     *            The {@code Matrix} to test.
     *
     * @requires <pre>
     * - m is not null
     * - mE is not null
     * - m != mE
     * </pre>
     * @ensures |m| == |mE| and m[i][j] == mE[i][j]
     */
    protected static void assertMatrix(final Matrix mE, final Matrix m) {
        assert mE != null : "Violation of: mE is not null";
        assert m != null : "Violation of: m is not null";
        assert m != mE : "Violation of: m != mE";

        assertEquals(mE, m);
    }

    /**
     * Asserts that a {@code Matrix} has the expected state.
     *
     * @param m
     *            The {@code Matrix} to test.
     * @param rowSize
     *            The expected size of a row of {@code m}.
     * @param colSize
     *            The expected size of a column of {@code m}.
     *
     * @requires <pre>
     * - m is not null
     * </pre>
     * @ensures |m.rows| == colSize and |m.cols| == rowSize
     */
    protected static void assertMatrix(final Matrix m, final int rowSize,
            final int colSize) {
        assert m != null : "Violation of: m is not null";

        assertEquals(rowSize, m.rowSize());
        assertEquals(colSize, m.colSize());
    }

    /**
     * Asserts that two doubles are equal.
     *
     * @param elemE
     *            The expected double
     * @param elem
     *            The actual double
     *
     * @ensures elemE == elem
     */
    protected static void assertElement(final double elemE, final double elem) {
        final String msg = "expected: [" + elemE + "] but was [" + elem + "]";

        assertEquals(msg, true, Math.abs(elemE - elem) < Vector.EPSILON);
    }

    //#endregion
}
