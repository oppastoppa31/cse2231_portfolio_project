package components.vector;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.test.VectorMatrixKernelTest;

/**
 * JUnit test fixture for {@code VectorKernel}.
 *
 * @author Andrew Langan
 */
public abstract class VectorKernelTest extends VectorMatrixKernelTest {
    //#region Elements

    /**
     * Tests {@code Vector.get(int pos)}.
     */
    @Test
    public void testGet() {
        final double[] init = { 1, 2, 3, };

        final Vector v = this.createVector(true, init);
        final Vector vE = v.copy();

        for (int i = 0; i < init.length; i++) {
            final double elem = v.get(i);

            assertElement(init[i], elem);
        }

        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.set(int pos, double value)}.
     */
    @Test
    public void testSet() {
        final double[] init = { 1, 2, 3, };

        final Vector v = this.createVector(false, 0, 0, 0);
        final Vector vE = this.createVector(false, init);

        for (int i = 0; i < init.length; i++) {
            final double oldVal = v.set(i, init[i]);
            final double oldValE = 0;

            final double newVal = v.get(i);
            final double newValE = init[i];

            assertElement(oldValE, oldVal);
            assertElement(newValE, newVal);
        }

        assertEquals(vE, v);
    }

    //#endregion

    //#region Row

    /**
     * Tests {@code Vector.isRow()}.
     */
    @Test
    public void testIsR0() {
        final Vector v = this.createVector();
        final Vector vE = v.copy();

        final boolean isRow = v.isRow();
        final boolean isRowE = true;

        assertEquals(isRowE, isRow);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.isRow()}.
     */
    @Test
    public void testIsRR() {
        final Vector v = this.createVector(true, 1, 2, 3);
        final Vector vE = v.copy();

        final boolean isRow = v.isRow();
        final boolean isRowE = true;

        assertEquals(isRowE, isRow);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.isRow()}.
     */
    @Test
    public void testIsRC() {
        final Vector v = this.createVector(false, 1, 2, 3);
        final Vector vE = v.copy();

        final boolean isRow = v.isRow();
        final boolean isRowE = false;

        assertEquals(isRowE, isRow);
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.setRow(boolean value)}.
     */
    @Test
    public void testSetR() {
        final Vector v = this.createVector();
        final Vector vE = this.createVector(true);

        assertEquals(vE, v);

        v.setRow(false);

        assertEquals(false, v.isRow());
    }

    //#endregion

    //#region Sizing

    /**
     * Tests {@code Vector.size()}.
     */
    @Test
    public void testSz0() {
        final Vector v = this.createVector();
        final Vector vE = v.newInstance();

        assertEquals(0, v.size());
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.size()}.
     */
    @Test
    public void testSz() {
        final Vector v = this.createVector();
        final Vector vE = v.newInstance();

        assertEquals(0, v.size());
        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.resize(int size)}.
     */
    @Test
    public void testReszLT() {
        final double[] init = { 1, 2, 3, };

        final Vector v = this.createVector(false, init);
        final Vector vE = this.createVector(false, 0, 0);
        v.resize(vE.size());

        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.resize(int size)}.
     */
    @Test
    public void testReszEQ() {
        final double[] init = { 1, 2, };

        final Vector v = this.createVector(false, init);
        final Vector vE = this.createVector(false, 0, 0);
        v.resize(vE.size());

        assertEquals(vE, v);
    }

    /**
     * Tests {@code Vector.resize(int size)}.
     */
    @Test
    public void testReszGT() {
        final double[] init = { 1, 2, };

        final Vector v = this.createVector(true, init);
        final Vector vE = this.createVector(true, 0, 0, 0);
        v.resize(vE.size());

        assertEquals(vE, v);
    }

    //#endregion

    //#region Iterator

    /**
     * Tests {@code Vector.iterator()}.
     */
    @Test
    public void testIt() {
        final double[] init = { 1, 2, 3, 4, 5, 6, };

        final Vector v = this.createVector(true, init);

        int i = 0;
        for (final double d : v) {
            assertElement(init[i], d);
            i++;
        }
    }

    //#endregion
}
