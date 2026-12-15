package components.matrix;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.vector.Vector;

/**
 * JUnit test fixture for {@code Matrix}.
 *
 * @author Andrew Langan
 */
public abstract class MatrixTest extends MatrixKernelTest {
    //#region Row Operators

    /**
     * Tests {@code Matrix.addRow(int row, Vector v)}.
     */
    @Test
    public void testAddR() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6, }, { 7, 8, 9, }, };
        final double[][] init2 = { { 3, 2, 1, }, { 6, 5, 4, }, { 9, 8, 7, }, };
        final double[][] exp = { { 4, 4, 4, }, { 10, 10, 10, },
                { 16, 16, 16, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(exp);

        for (int i = 0; i < exp.length; i++) {
            final Vector v = this.createVector(true, init2[i]);

            final Vector oldRow = m.addRow(i, v);
            final Vector oldRowE = this.createVector(true, init[i]);

            final Vector newRow = m.getRow(i);
            final Vector newRowE = this.createVector(true, exp[i]);

            assertEquals(oldRowE, oldRow);
            assertEquals(newRowE, newRow);
        }

        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.subRow(int row, Vector v)}.
     */
    @Test
    public void testSubR() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6, }, { 7, 8, 9, }, };
        final double[][] init2 = { { 3, 2, 1, }, { 6, 5, 4, }, { 9, 8, 7, }, };
        final double[][] exp = { { -2, 0, 2, }, { -2, 0, 2, }, { -2, 0, 2, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(exp);

        for (int i = 0; i < exp.length; i++) {
            final Vector v = this.createVector(true, init2[i]);

            final Vector oldRow = m.subRow(i, v);
            final Vector oldRowE = this.createVector(true, init[i]);

            final Vector newRow = m.getRow(i);
            final Vector newRowE = this.createVector(true, exp[i]);

            assertEquals(oldRowE, oldRow);
            assertEquals(newRowE, newRow);
        }

        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.mulRow(int row, double scalar)}.
     */
    @Test
    public void testMulR() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6, }, { 7, 8, 9, }, };
        final double[][] exp = { { 0, 0, 0, }, { 4, 5, 6, },
                { -14, -16, -18, }, };
        final double[] coeffs = { 0, 1, -2, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(exp);

        for (int i = 0; i < exp.length; i++) {
            final Vector oldRow = m.mulRow(i, coeffs[i]);
            final Vector oldRowE = this.createVector(true, init[i]);

            final Vector newRow = m.getRow(i);
            final Vector newRowE = this.createVector(true, exp[i]);

            assertEquals(oldRowE, oldRow);
            assertEquals(newRowE, newRow);
        }

        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.divRow(int row, double scalar)}.
     */
    @Test
    public void testDivR() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6, }, { 7, 8, 9, }, };
        final double[][] exp = { { 1, 2, 3, }, { -4, -5, -6, },
                { -3.5, -4, -4.5, }, };
        final double[] coeffs = { 1, -1, -2, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(exp);

        for (int i = 0; i < exp.length; i++) {
            final Vector oldRow = m.divRow(i, coeffs[i]);
            final Vector oldRowE = this.createVector(true, init[i]);

            final Vector newRow = m.getRow(i);
            final Vector newRowE = this.createVector(true, exp[i]);

            assertEquals(oldRowE, oldRow);
            assertEquals(newRowE, newRow);
        }

        assertEquals(mE, m);
    }

    //#endregion

    //#region Matrix Operators

    /**
     * Tests {@code Matrix.add(Matrix m)}.
     */
    @Test
    public void testAdd() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6, }, { 7, 8, 9, }, };
        final double[][] init2 = { { 3, 2, 1, }, { 6, 5, 4, }, { 9, 8, 7, }, };
        final double[][] exp = { { 4, 4, 4, }, { 10, 10, 10, },
                { 16, 16, 16, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(exp);

        final Matrix m2 = this.createMatrix(init2);
        final Matrix m2E = m2.copy();

        m.add(m2);

        assertEquals(m2E, m2);
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.sub(Matrix m)}.
     */
    @Test
    public void testSub() {
        final double[][] init = { { 3, 2, 1, }, { 6, 5, 4, }, { 9, 8, 7, }, };
        final double[][] init2 = { { 1, 2, 3, }, { 4, 5, 6, }, { 7, 8, 9, }, };
        final double[][] exp = { { 2, 0, -2, }, { 2, 0, -2, }, { 2, 0, -2, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(exp);

        final Matrix m2 = this.createMatrix(init2);
        final Matrix m2E = m2.copy();

        m.sub(m2);

        assertEquals(m2E, m2);
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.mul(Matrix m)}.
     */
    @Test
    public void testMulM() {
        final double[][] init = { { 1, 2, 3, 4, }, { 5, 6, 7, 8, }, };
        final double[][] init2 = { { 1, 2, 3, }, { 4, 5, 6, }, { 7, 8, 9, },
                { 10, 11, 12, }, };
        final double[][] exp = { { 70, 80, 90, }, { 158, 184, 210, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(exp);

        final Matrix m2 = this.createMatrix(init2);
        final Matrix m2E = m2.copy();

        m.mul(m2);

        assertEquals(m2E, m2);
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.mul(Vector v)}.
     */
    @Test
    public void testMulVR() {
        final double[][] init = { { 3, }, { 9, }, { 15, }, };
        final double[][] exp = { { 3, -3, 6, }, { 9, -9, 18, },
                { 15, -15, 30, }, };

        final Vector v = this.createVector(true, 1, -1, 2);

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(exp);

        m.mul(v);

        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.mul(Vector v)}.
     */
    @Test
    public void testMulVC() {
        final double[][] init = { { 3, 2, 1, }, { 6, 5, 4, }, { 9, 8, 7, }, };
        final double[][] exp = { { 3, }, { 9, }, { 15, }, };

        final Vector v = this.createVector(false, 1, -1, 2);

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(exp);

        m.mul(v);

        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.mul(double scalar)}.
     */
    @Test
    public void testMulS() {
        final double[][] init = { { 3, 2, 1, }, { 6, 5, 4, }, { 9, 8, 7, }, };
        final double[][] exp = { { -12, -8, -4, }, { -24, -20, -16, },
                { -36, -32, -28, }, };
        final double coeff = -4;

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(exp);

        m.mul(coeff);

        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.div(double scalar)}.
     */
    @Test
    public void testDivS() {
        final double[][] init = { { -12, -8, -4, }, { -24, -20, -16, },
                { -36, -32, -28, }, };
        final double[][] exp = { { 3, 2, 1, }, { 6, 5, 4, }, { 9, 8, 7, }, };
        final double coeff = -4;

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(exp);

        m.div(coeff);

        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.pow(int power)}.
     */
    @Test
    public void testPowS() {
        final double[][] init = { { 1, 2, 0, }, { 0, 1, 3, }, { 2, 0, 1, }, };
        final double[][] exp = { { 13, 6, 18, }, { 18, 13, 9, },
                { 6, 12, 13, }, };
        final int power = 3;

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(exp);

        m.pow(power);

        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.augment(Vector v)}.
     */
    @Test
    public void testAugV() {
        final double[][] init = { { 1, 2, }, { 4, 5, }, { 7, 8, }, };
        final double[][] exp = { { 1, 2, 3, }, { 4, 5, 6, }, { 7, 8, 9, }, };

        final Vector v = this.createVector(false, 3, 6, 9);

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(exp);

        m.augment(v);

        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.augment(Matrix m)}.
     */
    @Test
    public void testAugM() {
        final double[][] init = { { 1, 2, 3, }, { 2, 3, 4, }, { 3, 4, 5, }, };
        final double[][] init2 = { { 4, 5, }, { 5, 6, }, { 6, 7, }, };
        final double[][] exp = { { 1, 2, 3, 4, 5, }, { 2, 3, 4, 5, 6, },
                { 3, 4, 5, 6, 7, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(exp);

        final Matrix m2 = this.createMatrix(init2);
        final Matrix m2E = m2.copy();

        m.augment(m2);

        assertEquals(m2E, m2);
        assertEquals(mE, m);
    }

    /**
     * Tests
     * {@code Matrix.slice(int rowStart, int rowEnd, int colStart, int colEnd)}.
     */
    @Test
    public void testSlice() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6, }, { 7, 8, 9, },
                { 10, 11, 12, }, };
        final double[][] exp = { { 5, 6, }, { 8, 9, }, };

        final int rowSize = exp[0].length;
        final int colSize = exp.length;

        final Matrix m = this.createMatrix(init);
        final Matrix mE = m.copy();

        final Matrix subM = m.slice(1, rowSize + 1, 1, colSize + 1);
        final Matrix subME = this.createMatrix(exp);

        assertEquals(subME, subM);
        assertEquals(mE, m);
    }

    //#endregion

    //#region Matrix Properties

    /**
     * Tests {@code Matrix.determinant()}.
     */
    @Test
    public void testDet0() {
        final Vector v = this.createVector(true, 0, 0, 0);

        final Matrix m = this.createMatrix(v, v, v);
        final Matrix mE = m.copy();

        final double det = m.determinant();
        final double detE = 0;

        assertElement(detE, det);
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.determinant()}.
     */
    @Test
    public void testDetI() {
        final double[][] init = { { 1, 0, }, { 0, 1, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = m.copy();

        final double det = m.determinant();
        final double detE = 1;

        assertElement(detE, det);
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.determinant()}.
     */
    @Test
    public void testDet() {
        final double[][] init = { { 1, 0, 2, -1 }, { 3, 0, 0, 5, },
                { 2, 1, 4, -3, }, { 1, 0, 5, 0 }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = m.copy();

        final double det = m.determinant();
        final double detE = 30;

        assertElement(detE, det);
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.identity(int size)}.
     */
    @Test
    public void testI() {
        final int size = 10;

        final Matrix m = this.createMatrix().identity(size);

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                final double elem = m.getElement(i, j);

                if (i == j) {
                    assertElement(1, elem);
                } else {
                    assertElement(0, elem);
                }
            }
        }

    }

    /**
     * Tests {@code Matrix.trace()}.
     */
    @Test
    public void testTrace() {
        final double[][] init = { { 7, 3, 2, }, { 1, 2, 3, }, { 9, 1, 0, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = m.copy();

        final double tr = m.trace();
        final double trE = 9;

        assertElement(trE, tr);
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.rank()}.
     */
    @Test
    public void testRankR() {
        final double[][] init = { { 1, 0, 0, 0, }, { 0, 0, 1, 0, },
                { 0, 0, 0, 1, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = m.copy();

        final int rank = m.rank();
        final int rankE = 3;

        assertEquals(rankE, rank);
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.rank()}.
     */
    @Test
    public void testRankI() {
        final Matrix m = this.createMatrix().identity(10);
        final Matrix mE = m.copy();

        final int rank = m.rank();
        final int rankE = 10;

        assertEquals(rankE, rank);
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.rank()}.
     */
    @Test
    public void testRank0() {
        final int size = 10;

        final Matrix m = this.createMatrix();
        m.resize(size, 1);
        final Matrix mE = m.copy();

        final int rank = m.rank();
        final int rankE = 0;

        assertEquals(rankE, rank);
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.rank()}.
     */
    @Test
    public void testRank() {
        final double[][] init = { { 1, 2, -1, -4, }, { 2, 3, -1, -11 },
                { -2, 0, -3, 22 }, { 0, 0, 0, 0, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = m.copy();

        final int rank = m.rank();
        final int rankE = 3;

        assertEquals(rankE, rank);
        assertEquals(mE, m);
    }

    //#endregion

    //#region Matrix Algorithms

    /**
     * Tests {@code Matrix.reduce()}.
     */
    @Test
    public void testRedR() {
        final double[][] init = { { 1, 0, 0, 0, }, { 0, 0, 1, 0, },
                { 0, 0, 0, 1, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = m.copy();

        m.reduce();

        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.reduce()}.
     */
    @Test
    public void testRedI() {
        final Matrix m = this.createMatrix().identity(10);
        final Matrix mE = m.copy();

        m.reduce();

        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.reduce()}.
     */
    @Test
    public void testRed0() {
        final Vector v = this.createVector(true, 0, 0, 0, 0, 0, 0);

        final Matrix m = this.createMatrix(v, v, v);
        final Matrix mE = m.copy();

        m.reduce();

        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.reduce()}.
     */
    @Test
    public void testRed() {
        final double[][] init = { { 1, 2, -1, -4, }, { 2, 3, -1, -11 },
                { -2, 0, -3, 22 }, };
        final double[][] exp = { { 1, 0, 0, -8, }, { 0, 1, 0, 1, },
                { 0, 0, 1, -2, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(exp);

        m.reduce();

        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.transpose()}.
     */
    @Test
    public void testTranspose() {
        final double[][] init = { { 1, 2, 3, 4, }, { 5, 6, 7, 8, }, };
        final double[][] exp = { { 1, 5, }, { 2, 6, }, { 3, 7, }, { 4, 8, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(exp);

        m.transpose();

        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.invert()}.
     */
    @Test
    public void testInvert() {
        final double[][] init = { { 1, 2, 3, }, { 0, 1, 4, }, { 5, 6, 0, }, };
        final double[][] exp = { { -24, 18, 5, }, { 20, -15, -4, },
                { -5, 4, 1, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = this.createMatrix(exp);

        m.invert();

        assertEquals(mE, m);
    }

    //#endregion

    //#region Matrix Decompositions

    /**
     * Tests {@code Matrix.invert()}.
     */
    @Test
    public void testQR() {
        final double h = 1.0 / 2.0;

        final double[][] init = { { 1, 1, 0, }, { 1, 0, 1, }, { 1, 0, 0, },
                { 1, 1, 1, }, };
        final double[][] expQ = { { h, h, -h, }, { h, -h, h, }, { h, -h, -h, },
                { h, h, h, }, };
        final double[][] expR = { { 2, 1, 1, }, { 0, 1, 0, }, { 0, 0, 1 }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = m.copy();

        final Matrix q = m.newInstance();
        final Matrix qE = this.createMatrix(expQ);

        final Matrix r = m.newInstance();
        final Matrix rE = this.createMatrix(expR);

        m.qrDecompose(q, r);

        assertEquals(rE, r);
        assertEquals(qE, q);
        assertEquals(mE, m);
    }

    //#endregion

    //#region Matrix Copying

    /**
     * Tests {@code Matrix.copy()}.
     */
    @Test
    public void testCopy0() {
        final Matrix m = this.createMatrix();
        final Matrix mE = m.copy();

        assertEquals(false, mE == m);
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.copy()}.
     */
    @Test
    public void testCopy() {
        final double[][] init = { { 1, 2, 3, 4, }, { 5, 6, 7, 8, },
                { 9, 10, 11, 12, }, };
        final double[][] exp = { { 1, 2, 3, 4, }, { 5, 6, 7, 8, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = m.copy();
        mE.transferFrom(this.createMatrix(exp));

        m.delRow(2);

        assertEquals(false, mE == m);
        assertEquals(mE, m);
    }

    //#endregion

    //#region Object Overrides

    /**
     * Tests {@code Matrix.toString()}.
     */
    @Test
    public void testStr0() {
        final Matrix m = this.createMatrix();
        final Matrix mE = m.copy();

        final String s = m.toString();
        final String sE = "Matrix(value=[])";

        assertEquals(sE, s);
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.toString()}.
     */
    @Test
    public void testStr() {
        final double[][] init = { { 1, 2, 3, 4, }, { 5, 6, 7, 8, },
                { 9, 10, 11, 12, }, };

        final int rowSize = init[0].length;
        final int colSize = init.length;

        final Matrix m = this.createMatrix(init);
        final Matrix mE = m.copy();

        final String s = m.toString();
        String sE = "Matrix(value=[";

        for (int i = 0; i < colSize; i++) {
            sE += "\n[";

            for (int j = 0; j < (rowSize - 1); j++) {
                sE += init[i][j] + " ";
            }

            sE += init[i][rowSize - 1];
            sE += "]";
        }

        sE += "\n])";

        assertEquals(sE, s);
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.equals(Object o)}.
     */
    @Test
    public void testEq1() {
        final Matrix m = this.createMatrix();
        final Matrix mE = m.copy();

        final Matrix o = m;
        final Matrix oE = o.copy();

        final boolean eq = m.equals(o);
        final boolean eqE = true;

        assertEquals(eqE, eq);
        assertEquals(oE, o);
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.equals(Object o)}.
     */
    @Test
    public void testEq2() {
        final Matrix m = this.createMatrix();
        final Matrix mE = m.copy();

        final Matrix o = null;
        final Matrix oE = null;

        final boolean eq = m.equals(o);
        final boolean eqE = false;

        assertEquals(eqE, eq);
        assertEquals(oE, o);
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.equals(Object o)}.
     */
    @Test
    public void testEq3() {
        final Matrix m = this.createMatrix();
        final Matrix mE = m.copy();

        final double o = -1;
        final double oE = -1;

        final boolean eq = m.equals(o);
        final boolean eqE = false;

        assertEquals(eqE, eq);
        assertElement(oE, o);
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.equals(Object o)}.
     */
    @Test
    public void testEq0() {
        final Matrix m = this.createMatrix();
        final Matrix mE = m.copy();

        final Matrix o = m.copy();
        final Matrix oE = o.copy();

        final boolean eq = m.equals(o);
        final boolean eqE = true;

        assertEquals(eqE, eq);
        assertEquals(oE, o);
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.equals(Object o)}.
     */
    @Test
    public void testEq() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = m.copy();

        final Matrix o = this.createMatrix(init);
        final Matrix oE = o.copy();

        final boolean eq = m.equals(o);
        final boolean eqE = true;

        assertEquals(eqE, eq);
        assertEquals(oE, o);
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.equals(Object o)}.
     */
    @Test
    public void testEqF() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6, }, };
        final double[][] init2 = { { 1, 2, 3, }, { 1, 2, 3, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = m.copy();

        final Matrix o = this.createMatrix(init2);
        final Matrix oE = o.copy();

        final boolean eq = m.equals(o);
        final boolean eqE = false;

        assertEquals(eqE, eq);
        assertEquals(oE, o);
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.hashCode()}.
     */
    @Test
    public void testHash0() {
        final Matrix m = this.createMatrix();
        final Matrix mE = m.copy();

        final int code = m.hashCode();
        final int codeE = 1;

        assertEquals(codeE, code);
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.hashCode()}.
     */
    @Test
    public void testHashT() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = m.copy();

        final Matrix o = this.createMatrix(init);
        final Matrix oE = o.copy();

        final boolean eq = m.hashCode() == o.hashCode();
        final boolean eqE = true;

        assertEquals(eqE, eq);
        assertEquals(oE, o);
        assertEquals(mE, m);
    }

    /**
     * Tests {@code Matrix.hashCode()}.
     */
    @Test
    public void testHashF() {
        final double[][] init = { { 1, 2, 3, }, { 4, 5, 6, }, };
        final double[][] init2 = { { 1, 2, 3, }, { 1, 2, 3, }, };

        final Matrix m = this.createMatrix(init);
        final Matrix mE = m.copy();

        final Matrix o = this.createMatrix(init2);
        final Matrix oE = o.copy();

        final boolean eq = m.hashCode() == o.hashCode();
        final boolean eqE = false;

        assertEquals(eqE, eq);
        assertEquals(oE, o);
        assertEquals(mE, m);
    }

    //#endregion
}
