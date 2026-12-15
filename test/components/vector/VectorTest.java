package components.vector;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.matrix.Matrix;

/**
 * JUnit test fixture for {@code Vector}.
 *
 * @author Andrew Langan
 */
public abstract class VectorTest extends VectorKernelTest {
    //#region Vector Operators

    /**
     * Tests {@code Vector.add(Vector v)}.
     */
    @Test
    public void testAdd() {
        final double[] init = { 1, 2, 3 };
        final double[] init2 = { 3, 2, 1, };
        final double[] exp = { 4, 4, 4, };

        final Vector v = this.createVector(false, init);
        final Vector vE = this.createVector(false, exp);

        final Vector v2 = this.createVector(false, init2);
        final Vector v2E = v2.copy();

        v.add(v2);

        assertEquals(v2E, v2);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.sub(Vector v)}.
     */
    @Test
    public void testSub() {
        final double[] init = { 1, 2, 3 };
        final double[] init2 = { 3, 2, 1, };
        final double[] exp = { -2, 0, 2, };

        final Vector v = this.createVector(true, init);
        final Vector vE = this.createVector(true, exp);

        final Vector v2 = this.createVector(true, init2);
        final Vector v2E = v2.copy();

        v.sub(v2);

        assertEquals(v2E, v2);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.multiply(Matrix m)}.
     */
    @Test
    public void testMulRM() {
        final double[][] init = { { 4, 5, }, { 8, 10, }, { 12, 15, }, };
        final double[][] exp = { { 56, 70, }, };

        final Vector v = this.createVector(true, 1, 2, 3);
        final Vector vE = v.copy();

        final Matrix m = this.createMatrix(init);
        final Matrix mE = m.copy();

        final Matrix mul = v.mul(m);
        final Matrix mulE = this.createMatrix(exp);

        assertEquals(mulE, mul);
        assertEquals(mE, m);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.multiply(Matrix m)}.
     */
    @Test
    public void testMulCM() {
        final double[][] init = { { 4, 5, 6, 7, } };
        final double[][] exp = { { 4, 5, 6, 7, }, { 8, 10, 12, 14, },
                { 12, 15, 18, 21, }, };

        final Vector v = this.createVector(false, 1, 2, 3);
        final Vector vE = v.copy();

        final Matrix m = this.createMatrix(init);
        final Matrix mE = m.copy();

        final Matrix mul = v.mul(m);
        final Matrix mulE = this.createMatrix(exp);

        assertEquals(mulE, mul);
        assertEquals(mE, m);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.mul(double scalar)}.
     */
    @Test
    public void testMulS() {
        final double[] init = { 1, 2, 3 };
        final double[] exp = { -7, -14, -21 };
        final double coeff = -7;

        final Vector v = this.createVector(true, init);
        final Vector vE = this.createVector(true, exp);

        v.mul(coeff);

        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.div(double scalar)}.
     */
    @Test
    public void testDiv() {
        final double[] init = { 7, 8, 9, };
        final double[] exp = { -3.5, -4, -4.5, };
        final double coeff = -2;

        final Vector v = this.createVector(false, init);
        final Vector vE = this.createVector(false, exp);

        v.div(coeff);

        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.pow(int power)}.
     */
    @Test
    public void testPow() {
        final double[] init = { 1, 2, 3, };
        final double[] exp = { 1, 8, 27, };
        final int coeff = 3;

        final Vector v = this.createVector(false, init);
        final Vector vE = this.createVector(false, exp);

        v.pow(coeff);

        assertEquals(vE, v);
    }

    //#endregion

    //#region Vector Properties

    /**
     * Tests {@code Vector.magnitude()}.
     */
    @Test
    public void testMag() {
        final Vector v = this.createVector(true, 3, 4);
        final Vector vE = v.copy();

        final double mag = v.magnitude();
        final double magE = 5;

        assertElement(magE, mag);
        assertEquals(vE, v);
    }

    //#endregion

    //#region Vector Products

    /**
     * Tests {@code Vector.dot(Vector v)}.
     */
    @Test
    public void testDotRR() {
        final Vector v = this.createVector(true, 1, 2, 3);
        final Vector vE = v.copy();

        final Vector v2 = this.createVector(true, 0, 0, 0);
        final Vector v2E = v2.copy();

        final double dot = v.dot(v2);
        final double dotE = 0;

        assertElement(dotE, dot);
        assertEquals(v2E, v2);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.dot(Vector v)}.
     */
    @Test
    public void testDotRC() {
        final Vector v = this.createVector(true, 1, 2, 3);
        final Vector vE = v.copy();

        final Vector v2 = this.createVector(false, 4, 4, 4);
        final Vector v2E = v2.copy();

        final double dot = v.dot(v2);
        final double dotE = 24;

        assertElement(dotE, dot);
        assertEquals(v2E, v2);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.dot(Vector v)}.
     */
    @Test
    public void testDotCR() {
        final Vector v = this.createVector(false, 1, 2, 3);
        final Vector vE = v.copy();

        final Vector v2 = this.createVector(true, 4, 3, 2);
        final Vector v2E = v2.copy();

        final double dot = v.dot(v2);
        final double dotE = 16;

        assertElement(dotE, dot);
        assertEquals(v2E, v2);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.dot(Vector v)}.
     */
    @Test
    public void testDotCC() {
        final Vector v = this.createVector(false, 1, 2, 3);
        final Vector vE = v.copy();

        final Vector v2 = this.createVector(false, 0, 0, 0);
        final Vector v2E = v2.copy();

        final double dot = v.dot(v2);
        final double dotE = 0;

        assertElement(dotE, dot);
        assertEquals(v2E, v2);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.cross(Vector v)}.
     */
    @Test
    public void testCross() {
        final Vector v = this.createVector(true, 1, 2, 3);
        final Vector vE = this.createVector(true, -3, 6, -3);

        final Vector v2 = this.createVector(true, 4, 5, 6);
        final Vector v2E = v2.copy();

        v.cross(v2);

        assertEquals(v2E, v2);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.outer(Vector v)}.
     */
    @Test
    public void testOut() {
        final double[][] init = { { 4, 5, 6, }, { 8, 10, 12, },
                { 12, 15, 18, }, };

        final Vector v = this.createVector(false, 1, 2, 3);
        final Vector vE = v.copy();

        final Vector v2 = this.createVector(false, 4, 5, 6);
        final Vector v2E = v2.copy();

        final Matrix m = this.createMatrix();
        final Matrix mE = this.createMatrix(init);

        v.outer(v2, m);

        assertEquals(mE, m);
        assertEquals(v2E, v2);
        assertEquals(vE, v);
    }

    //#endregion

    //#region Vector Algorithms

    /**
     * Tests {@code Vector.project(Vector v)}.
     */
    @Test
    public void testProj() {
        final Vector v = this.createVector(false, 3, 4, 5, 6);
        final Vector vE = this.createVector(false, 5.0 / 3.0, 10.0 / 3.0, 5.0,
                20.0 / 3.0);

        final Vector v2 = this.createVector(false, 1, 2, 3, 4);
        final Vector v2E = v2.copy();

        v.project(v2);

        assertEquals(v2E, v2);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.reject(Vector v)}.
     */
    @Test
    public void testRej() {
        final Vector v = this.createVector(false, 3, 4, 5, 6);
        final Vector vE = this.createVector(false, 4.0 / 3.0, 2.0 / 3.0, 0.0,
                -2.0 / 3.0);

        final Vector v2 = this.createVector(false, 1, 2, 3, 4);
        final Vector v2E = v2.copy();

        v.reject(v2);

        assertEquals(v2E, v2);
        assertEquals(vE, v);
    }

    //#endregion

    //#region Vector Copying

    /**
     * Tests {@code Vector.copy()}.
     */
    @Test
    public void testCopy0() {
        final Vector v = this.createVector();
        final Vector vE = v.copy();

        assertEquals(false, vE == v);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.copy()}.
     */
    @Test
    public void testCopy() {
        final Vector v = this.createVector(false, 1, 2, 3, 4);
        final Vector vE = v.copy();

        assertEquals(false, vE == v);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.asRow()}.
     */
    @Test
    public void testAsR() {
        final Vector v = this.createVector(false, 1, 2, 3, 4);
        final Vector vE = this.createVector(true, 1, 2, 3, 4);

        assertEquals(false, v.asRow() == v);
        assertEquals(vE, vE.asRow());
        assertEquals(vE, v.asRow());
    }

    /**
     * Tests {@code Vector.asCol()}.
     */
    @Test
    public void testAsC() {
        final Vector v = this.createVector(true, 1, 2, 3, 4);
        final Vector vE = this.createVector(false, 1, 2, 3, 4);

        assertEquals(false, v.asCol() == v);
        assertEquals(vE, vE.asCol());
        assertEquals(vE, v.asCol());
    }

    //#endregion

    //#region Object Overrides

    /**
     * Tests {@code Vector.toString()}.
     */
    @Test
    public void testStr0() {
        final Vector v = this.createVector();
        final Vector vE = v.copy();

        final String s = v.toString();
        final String sE = "Vector(row=true, value=[])";

        assertEquals(sE, s);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.toString()}.
     */
    @Test
    public void testStr() {
        final Vector v = this.createVector(false, 1, 2, 3);
        final Vector vE = v.copy();

        final String s = v.toString();
        final String sE = "Vector(row=false, value=[1.0 2.0 3.0])";

        assertEquals(sE, s);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.equals(Object o)}.
     */
    @Test
    public void testEq1() {
        final Vector v = this.createVector();
        final Vector vE = v.copy();

        final Vector o = v;
        final Vector oE = o.copy();

        final boolean eq = v.equals(o);
        final boolean eqE = true;

        assertEquals(eqE, eq);
        assertEquals(oE, o);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.equals(Object o)}.
     */
    @Test
    public void testEq2() {
        final Vector v = this.createVector();
        final Vector vE = v.copy();

        final Vector o = null;
        final Vector oE = null;

        final boolean eq = v.equals(o);
        final boolean eqE = false;

        assertEquals(eqE, eq);
        assertEquals(oE, o);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.equals(Object o)}.
     */
    @Test
    public void testEq3() {
        final Vector v = this.createVector();
        final Vector vE = v.copy();

        final int o = -1;
        final int oE = -1;

        final boolean eq = v.equals(o);
        final boolean eqE = false;

        assertEquals(eqE, eq);
        assertEquals(oE, o);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.equals(Object o)}.
     */
    @Test
    public void testEq0() {
        final Vector v = this.createVector();
        final Vector vE = v.copy();

        final Vector o = v.copy();
        final Vector oE = o.copy();

        final boolean eq = v.equals(o);
        final boolean eqE = true;

        assertEquals(eqE, eq);
        assertEquals(oE, o);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.equals(Object o)}.
     */
    @Test
    public void testEq() {
        final double[] init = { 1, 2, 3, };

        final Vector v = this.createVector(true, init);
        final Vector vE = v.copy();

        final Vector o = this.createVector(true, init);
        final Vector oE = o.copy();

        final boolean eq = v.equals(o);
        final boolean eqE = true;

        assertEquals(eqE, eq);
        assertEquals(oE, o);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.equals(Object o)}.
     */
    @Test
    public void testNeq1() {
        final double[] init = { 1, 2, 3, };
        final double[] init2 = { 1, 2, 4, };

        final Vector v = this.createVector(true, init);
        final Vector vE = v.copy();

        final Vector o = this.createVector(true, init2);
        final Vector oE = o.copy();

        final boolean eq = v.equals(o);
        final boolean eqE = false;

        assertEquals(eqE, eq);
        assertEquals(oE, o);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.equals(Object o)}.
     */
    @Test
    public void testNeq2() {
        final double[] init = { 1, 2, 3, };

        final Vector v = this.createVector(true, init);
        final Vector vE = v.copy();

        final Vector o = this.createVector(false, init);
        final Vector oE = o.copy();

        final boolean eq = v.equals(o);
        final boolean eqE = false;

        assertEquals(eqE, eq);
        assertEquals(oE, o);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.equals(Object o)}.
     */
    @Test
    public void testNeq3() {
        final double[] init = { 1, 2, 3, };
        final double[] init2 = { 1, 2, 3, 4, };

        final Vector v = this.createVector(true, init);
        final Vector vE = v.copy();

        final Vector o = this.createVector(true, init2);
        final Vector oE = o.copy();

        final boolean eq = v.equals(o);
        final boolean eqE = false;

        assertEquals(eqE, eq);
        assertEquals(oE, o);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.hashCode()}.
     */
    @Test
    public void testHash0() {
        final Vector v = this.createVector(false);
        final Vector vE = v.copy();

        final Vector v2 = this.createVector();
        final Vector v2E = v2.copy();

        final int vCode = v.hashCode();
        final int vCodeE = 1;

        final int v2Code = v2.hashCode();
        final int v2CodeE = 2;

        assertEquals(v2CodeE, v2Code);
        assertEquals(vCodeE, vCode);
        assertEquals(v2E, v2);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.hashCode()}.
     */
    @Test
    public void testHashT() {
        final double[] init = { 1, 2, 3, };

        final Vector v = this.createVector(true, init);
        final Vector vE = v.copy();

        final Vector o = this.createVector(true, init);
        final Vector oE = o.copy();

        final boolean eq = v.hashCode() == o.hashCode();
        final boolean eqE = true;

        assertEquals(eqE, eq);
        assertEquals(oE, o);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.hashCode()}.
     */
    @Test
    public void testHashF1() {
        final double[] init = { 1, 2, 3, };
        final double[] init2 = { 1, 2, 4, };

        final Vector v = this.createVector(true, init);
        final Vector vE = v.copy();

        final Vector o = this.createVector(true, init2);
        final Vector oE = o.copy();

        final boolean eq = v.hashCode() == o.hashCode();
        final boolean eqE = false;

        assertEquals(eqE, eq);
        assertEquals(oE, o);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.hashCode()}.
     */
    @Test
    public void testHashF2() {
        final double[] init = { 1, 2, 3, };

        final Vector v = this.createVector(true, init);
        final Vector vE = v.copy();

        final Vector o = this.createVector(false, init);
        final Vector oE = o.copy();

        final boolean eq = v.hashCode() == o.hashCode();
        final boolean eqE = false;

        assertEquals(eqE, eq);
        assertEquals(oE, o);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.hashCode()}.
     */
    @Test
    public void testHashF3() {
        final double[] init = { 1, 2, 3, };
        final double[] init2 = { 1, 2, 3, 4, };

        final Vector v = this.createVector(true, init);
        final Vector vE = v.copy();

        final Vector o = this.createVector(true, init2);
        final Vector oE = o.copy();

        final boolean eq = v.hashCode() == o.hashCode();
        final boolean eqE = false;

        assertEquals(eqE, eq);
        assertEquals(oE, o);
        assertEquals(vE, v);
    }

    //#endregion
}
