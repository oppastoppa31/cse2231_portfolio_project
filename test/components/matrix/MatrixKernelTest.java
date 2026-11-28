package components.matrix;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.test.VectorMatrixKernelTest;
import components.vector.Vector;

/**
 * JUnit test fixture for {@code MatrixKernel}.
 *
 * @author Andrew Langan
 */
public abstract class MatrixKernelTest extends VectorMatrixKernelTest {
    //#region Elements

    /**
     * Tests {@code Matrix.getElement(int row, int col)}.
     */
    @Test
    public void testGetE() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6, }, { 7, 8, 9, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = m.copy();

        final int rowSize = init[0].length;
        final int colSize = init.length;

        for (int i = 0; i < colSize; i++) {
            for (int j = 0; j < rowSize; j++) {
                final double elem = m.getElement(i, j);

                assertElement(init[i][j], elem);
            }
        }

        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.setElement(int row, int col, double value)}.
     */
    @Test
    public void testSetE() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6, }, { 7, 8, 9, }, };

        final int rowSize = init[0].length;
        final int colSize = init.length;

        final Matrix m = this.createMatrix();
        final Matrix mE = this.createMatrix(init);
        m.resize(rowSize, colSize);

        for (int i = 0; i < colSize; i++) {
            for (int j = 0; j < rowSize; j++) {
                final double elem = m.setElement(i, j, init[i][j]);

                assertElement(0, elem);
            }
        }

        assertEquals(mE, m);
    }

    //#endregion

    //#region Rows

    /**
     * Tests {@code Matrix.getRow(int row)}.
     */
    @Test
    public void testGetR() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6, }, { 7, 8, 9, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = m.copy();

        for (int i = 0; i < init.length; i++) {
            final Vector row = m.getRow(i);
            final Vector rowE = this.createVector(true, init[i]);

            assertEquals(rowE, row);
        }

        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.setRow(int row, Vector v)}.
     */
    @Test
    public void testSetR() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6, }, { 7, 8, 9, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix();
        mE.resize(m.rowSize(), m.colSize());

        for (int i = 0; i < init.length; i++) {
            final Vector v = this.createVector(true, 0, 0, 0);

            final Vector oldRow = m.setRow(i, v);
            final Vector oldRowE = this.createVector(true, init[i]);

            final Vector newRow = m.getRow(i);
            final Vector newRowE = v.copy();

            assertEquals(oldRowE, oldRow);
            assertEquals(newRowE, newRow);

        }

        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.delRow(int row)}.
     */
    @Test
    public void testDelR() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6, }, { 7, 8, 9, }, };
        final double[][] exp = { { 4, 5, 6, }, { 1, 2, 3, }, { 7, 8, 9, }, };
        final int[] rem = { 1, 0, 0, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix();

        for (int i = 0; i < exp.length; i++) {
            final Vector oldRow = m.delRow(rem[i]);
            final Vector oldRowE = this.createVector(true, exp[i]);

            assertEquals(oldRowE, oldRow);
        }

        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.swapRows(int row1, int row2)}.
     */
    @Test
    public void testSwapR() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6, }, { 7, 8, 9, }, };
        final double[][] exp = { { 4, 5, 6, }, { 1, 2, 3, }, { 7, 8, 9, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(exp);

        m.swapRows(0, 1);

        assertEquals(mE, m);
    }

    //#endregion

    //#region Columns

    /**
     * Tests {@code Matrix.getColumn(int col)}.
     */
    @Test
    public void testGetC() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6, }, { 7, 8, 9, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = m.copy();
        mE.transpose();

        for (int i = 0; i < init.length; i++) {
            final Vector colE = mE.getRow(i);

            assertEquals(colE, m.getColumn(i).asRow());
        }

        m.transpose();

        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.setColumn(int col, Vector v)}.
     */
    @Test
    public void testSetC() {
        final double[][] init = { { 0, 0, 0, }, { 0, 0, 0, }, { 0, 0, 0, }, };
        final double[][] exp = { { 1, 2, 3, }, { 4, 5, 6, }, { 7, 8, 9, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(exp);

        for (int i = 0; i < exp.length; i++) {
            final Vector oldCol = m.setColumn(i, mE.getColumn(i));
            final Vector oldColE = this.createVector(false, init[i]);

            final Vector newCol = m.getColumn(i);
            final Vector newColE = mE.getColumn(i);

            assertEquals(oldColE, oldCol);
            assertEquals(newColE, newCol);
        }

        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.delColumn(int col)}.
     */
    @Test
    public void testDelC() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6, }, { 7, 8, 9, }, };
        final double[][] exp = { { 2, 5, 8 }, { 1, 4, 7, }, { 3, 6, 9, }, };
        final int[] rem = { 1, 0, 0, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix();

        for (int i = 0; i < exp.length; i++) {
            final Vector oldCol = m.delColumn(rem[i]);
            final Vector oldColE = this.createVector(false, exp[i]);

            assertEquals(oldColE, oldCol);
        }

        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.swapCols(int col1, int col2)}.
     */
    @Test
    public void testSwapC() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6, }, { 7, 8, 9, }, };
        final double[][] exp = { { 2, 1, 3, }, { 5, 4, 6, }, { 8, 7, 9, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(exp);

        m.swapCols(0, 1);

        assertEquals(mE, m);
    }

    //#endregion

    //#region Sizing

    /**
     * Tests {@code Matrix.rowSize()}.
     */
    @Test
    public void testSzR0() {
        final Matrix m = this.createMatrix();
        final Matrix mE = m.newInstance();

        assertEquals(0, m.rowSize());
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.rowSize()}.
     */
    @Test
    public void testSzR() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6, }, { 7, 8, 9, }, };
        final double[][] exp = { { 1, 2, }, { 4, 5, }, { 7, 8, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(exp);

        assertEquals(init[0].length, m.rowSize());

        m.delColumn(2);

        assertEquals(exp[0].length, m.rowSize());
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.colSize()}.
     */
    @Test
    public void testSzC0() {
        final Matrix m = this.createMatrix();
        final Matrix mE = m.newInstance();

        assertEquals(0, m.colSize());
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.colSize()}.
     */
    @Test
    public void testSzC() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6, }, { 7, 8, 9, }, };
        final double[][] exp = { { 1, 2, 3, }, { 4, 5, 6, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(exp);

        assertEquals(init.length, m.colSize());

        m.delRow(2);

        assertEquals(exp.length, m.colSize());
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.resize(int rowSize, int colSize)}.
     */
    @Test
    public void testReszLT() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6, }, { 7, 8, 9, }, };

        final Vector v = this.createVector(true, 0, 0);

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(v, v);
        m.resize(v.size(), v.size());

        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.resize(int rowSize, int colSize)}.
     */
    @Test
    public void testReszEQ() {
        final double[][] init = { { 1, 2, }, { 3, 4, }, { 5, 6, }, };

        final Vector v = this.createVector(true, 0, 0);

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(v, v);
        m.resize(v.size(), v.size());

        assertEquals(mE, m);

    }

    /**
     * Tests {@code Matrix.resize(int rowSize, int colSize)}.
     */
    @Test
    public void testReszGT() {
        final double[][] init = { { 1, 2, }, { 3, 4, }, { 5, 6, }, };

        final Vector v = this.createVector(true, 0, 0, 0);

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(v, v, v, v);
        m.resize(v.size(), v.size() + 1);

        assertEquals(mE, m);
    }

    //#endregion

    //#region Iterator

    /**
     * Tests {@code Matrix.iterator()}.
     */
    @Test
    public void testIt() {
        final Vector r1 = this.createVector(true, 7, 3, 2);
        final Vector r2 = this.createVector(true, 1, 2, 3);
        final Vector r3 = this.createVector(true, 9, 1, 0);
        final Vector[] rows = { r1, r2, r3, };

        final Matrix m = this.createMatrix(rows);
        final Matrix mE = m.copy();

        int i = 0;
        for (final Vector v : m) {
            assertEquals(rows[i], v);
            i++;
        }

        assertEquals(mE, m);
    }

    //#endregion
}
