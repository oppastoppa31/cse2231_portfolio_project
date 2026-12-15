package components.vector;

import org.junit.Test;

import components.matrix.Matrix;
import components.matrix.Matrix1;

/**
 * JUnit test fixture for {@code Vector1}.
 *
 * @author Andrew Langan
 */
public class Vector1Test extends VectorTest {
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
     * Tests {@code Vector1()}.
     */
    @Test
    public void testCon1() {
        final Vector v = new Vector1();

        assertVector(v, 0, true);
    }

    /**
     * Tests {@code Vector1(double[] elements, boolean row)}.
     */
    @Test
    public void testCon2() {
        final double[] init = { 1, 2, 3, };

        final Vector v = new Vector1(init, true);

        assertVector(v, init, true);
    }

    /**
     * Tests {@code Vector1(int size, boolean row)}.
     */
    @Test
    public void testCon3() {
        final double[] init = { 1, 2, 3, 5, };

        final Vector v = new Vector1(4, false);

        for (int i = 0; i < init.length; i++) {
            v.set(i, init[i]);
        }

        assertVector(v, init, false);
    }

    //#endregion
}
