package examples;

import components.matrix.Matrix;
import components.matrix.Matrix1;
import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;
import components.utilities.FormatChecker;
import components.vector.Vector;
import components.vector.Vector1;

/**
 * {@code SystemSolver} utility class to compute the solution of a system of
 * equations.
 */
public final class SystemSolver {
    /**
     * Regex snippet to extract another double from a comma-separated pair,
     * stripping all whitespace.
     */
    static final String DOUBLE_REGEX = ",\\s*(-?\\d+(?:\\.\\d+)?)\\s*";

    /**
     * Regex expression to extract 2 doubles from a comma-separated pair,
     * stripping all whitespace.
     */
    static final String PAIR_REGEX = "^\\s*(-?\\d+(?:\\.\\d+)?)\\s*";

    /**
     * Builds a regular expression to extract {@code vars} comma-separated
     * doubles.
     *
     * @param vars
     *            Number of variables to get.
     * @return A regex to extract the variables.
     */
    private static String buildRegex(final int vars) {
        String regex = PAIR_REGEX;

        for (int i = 0; i < vars; i++) {
            regex += DOUBLE_REGEX;
        }

        regex += "$";

        return regex;
    }

    /**
     * Private constructor so this utility class can not be instantiated.
     */
    private SystemSolver() {
    }

    /**
     * Main entry-point for the Linear Regression program.
     *
     * @param args
     *            Command-line arguments.
     */
    public static void main(final String[] args) {
        final SimpleReader in = new SimpleReader1L();
        final SimpleWriter out = new SimpleWriter1L();

        out.print("Enter the number of equations: ");

        final int equations = in.nextInteger();

        out.print("Enter the number of variables: ");

        final int variables = in.nextInteger();

        if (equations < 2) {
            out.println("Must have at least n >= 2 equations.");
        } else if (variables < 2) {
            out.println("Must have at least n >= 2 variables.");
        } else {
            final int rowSize = variables + 1;
            final int colSize = equations;

            final Vector[] rows = new Vector[colSize];
            final double[] cols = new double[rowSize];

            out.println("For an equation a1 * x1 + a2 * x2 + a3 * x3 = c,");
            out.println("enter the coefficients in the form a1, a2, ..., c");

            for (int i = 0; i < colSize; i++) {
                String line = "";
                boolean valid = false;

                do {
                    out.print("Equation " + i + ": ");

                    line = in.nextLine();

                    if (!line.matches(buildRegex(variables))) {
                        out.println("Invalid format.");
                        valid = false;
                    } else {
                        final String[] pairs = line.split("\\s*,\\s*", rowSize);

                        valid = true;

                        int j = 0;
                        while ((j < rowSize) && valid) {
                            pairs[j] = pairs[j].strip();

                            if (!FormatChecker.canParseDouble(pairs[j])) {
                                out.println("Invalid format.");
                                valid = false;
                            } else {
                                cols[j] = Double.parseDouble(pairs[j]);
                            }

                            j++;
                        }
                    }
                } while (!valid);

                rows[i] = new Vector1(cols, true);
            }

            // mAB = [A | b]
            final Matrix mAB = new Matrix1(rowSize, colSize);
            for (int i = 0; i < colSize; i++) {
                mAB.setRow(i, rows[i]);
            }

            mAB.reduce();

            final Matrix mA = mAB.slice(0, rowSize - 1, 0, colSize);

            out.println("Final matrix: " + mAB);

            if (mA.rank() == mAB.rank()) {
                if (mA.rank() < colSize) {
                    out.println("Infinitely many solutions.");
                } else {
                    out.println("One Solution: ");

                    for (int i = 0; i < variables; i++) {
                        final double val = mAB.getElement(i, rowSize - 1);
                        out.println("x_" + (i + 1) + " = " + val);
                    }
                }
            } else {
                out.println("No solution.");
            }
        }

        in.close();
        out.close();
    }
}
