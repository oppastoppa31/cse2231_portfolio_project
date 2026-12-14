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
 * {@code LinearRegression} utility class to compute the linear regression of a
 * dataset.
 */
public final class LinearRegression {
    /**
     * Regex expression to extract 2 doubles from a comma-separated pair,
     * stripping all whitespace.
     */
    static final String PAIR_REGEX = "^\\s*(-?\\d+(?:\\.\\d+)?)\\s*"
            + ",\\s*(-?\\d+(?:\\.\\d+)?)\\s*$";

    /**
     * Template String for a linear regression equation.
     */
    static final String EQ_TEMPLATE = "Regression equation: y = %f * x + %f";

    /**
     * Private constructor so this utility class can not be instantiated.
     */
    private LinearRegression() {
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

        out.print(
                "Enter the number of datapoints to perform a regression on: ");

        final int datapoints = in.nextInteger();

        if (datapoints < 2) {
            out.println("Must have at least n >= 2 datapoints.");
        } else {
            final double[] xCoords = new double[datapoints];
            final double[] yCoords = new double[datapoints];

            out.println("Enter the datapoints in the form x.xxx, y.yyy.");

            for (int i = 0; i < datapoints; i++) {
                String line = "";
                String[] pair = new String[0];
                boolean valid = false;

                do {
                    out.print("Datapoint " + i + ": ");

                    line = in.nextLine();

                    if (!line.matches(PAIR_REGEX)) {
                        out.println("Invalid format.");
                        valid = false;
                    } else {
                        pair = line.split("\\s*,\\s*", 2);

                        pair[0] = pair[0].strip();
                        pair[1] = pair[1].strip();

                        if (!FormatChecker.canParseDouble(pair[0])
                                || !FormatChecker.canParseDouble(pair[1])) {
                            out.println("Invalid format.");
                            valid = false;
                        }

                        valid = true;
                    }
                } while (!valid);

                xCoords[i] = Double.parseDouble(pair[0]);
                yCoords[i] = Double.parseDouble(pair[1]);
            }

            final Matrix x = new Matrix1(2, datapoints);
            final Vector y = new Vector1(datapoints, false);

            for (int i = 0; i < datapoints; i++) {
                x.setElement(i, 0, 1);
                x.setElement(i, 1, xCoords[i]);

                y.set(i, yCoords[i]);
            }

            if (x.rank() != 2) {
                out.println("rank(x) must be greater than 1.");
                out.println("Are all x-coordinates the same?");
            } else {

                // xT = x^(T)
                final Matrix xT = x.copy();
                xT.transpose();

                // xTxInv = (xT * x)^(-1)
                final Matrix xTxInv = xT.copy();
                xTxInv.mul(x);
                xTxInv.invert();

                // xTy = xT * y
                final Matrix xTy = xT.copy();
                xTy.mul(y);

                // (xTxInv * xTy) = [b m]
                final Matrix coeffs = xTxInv.copy();
                coeffs.mul(xTy);

                out.println("Final coefficients: " + coeffs.getColumn(0));

                final double m = coeffs.getElement(1, 0);
                final double b = coeffs.getElement(0, 0);

                out.println(EQ_TEMPLATE.formatted(m, b));
            }
        }

        in.close();
        out.close();
    }
}
