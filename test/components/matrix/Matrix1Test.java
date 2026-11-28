package components.matrix;

import org.junit.Test;

import components.sequence.Sequence;
import components.sequence.Sequence1L;
import components.vector.Vector;
import components.vector.Vector1;

/**
 * JUnit test fixture for {@code Matrix1}.
 *
 * @author Andrew Langan
 */
public class Matrix1Test extends MatrixTest {
    @Override
    protected final Vector createVector() {
        return new Vector1();
    }

    @Override
    protected final Matrix createMatrix() {
        return new Matrix1();
    }

    //#region Constructors

    /**
     * Tests {@code Matrix1()}.
     */
    @Test
    public void testCon1() {
        final Matrix m = new Matrix1();

        assertMatrix(m, 0, 0);
    }

    /**
     * Tests {@code Matrix1(double[][] elements)}.
     */
    @Test
    public void testCon2() {
        final double[][] init = { { 1, 2, }, { 3, 4, }, { 5, 6, }, };

        final Matrix m = new Matrix1(init);

        assertMatrix(m, init);
    }

    /**
     * Tests {@code Matrix1(int rowSize, int colSize)}.
     */
    @Test
    public void testCon3() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6 }, };

        final int rowSize = init[0].length;
        final int colSize = init.length;

        final Vector r1 = this.createVector(true, init[0]);
        final Vector r2 = this.createVector(true, init[1]);

        final Matrix m = new Matrix1(rowSize, colSize);
        m.setRow(0, r1);
        m.setRow(1, r2);

        assertMatrix(m, init);
    }

    /**
     * Tests {@code Matrix1(double[] coeffs, final Sequence<Vector> cols)}.
     */
    @Test
    public void testCon4() {
        final double[] coeffs = { 2, 3, 0, };
        final double[][] init = { { 2 * 1, 3 * 4, 0 * 7, },
                { 2 * 2, 3 * 0, 0 * 8, }, { 2 * 3, 3 * 6, 0 * 9, }, };

        final Vector c1 = this.createVector(false, 1, 2, 3);
        final Vector c2 = this.createVector(false, 4, 0, 6);
        final Vector c3 = this.createVector(false, 7, 8, 9);

        final Sequence<Vector> cols = new Sequence1L<>();
        cols.add(0, c1);
        cols.add(1, c2);
        cols.add(2, c3);

        final Matrix m = new Matrix1(coeffs, cols);

        assertMatrix(m, init);
    }

    //#endregion
}
