# Examples

## LinearRegression

The purpose of this example is to showcase the Matrix and Vector classes to
perform a linear regression over a set of datapoints. To use it, enter the
number of data points followed by a comma-separated list of datapoints. See
below for an example of the program.

-----

### Observed Data

|x|y|
|-|-|
|1|2|
|2|3|
|3|5|

-----

### Program Output

```text
Enter the number of datapoints to perform a regression on: 3
Enter the datapoints in the form x.xxx, y.yyy.
Datapoint 0: 1,2
Datapoint 1: 2.0,3.0
Datapoint 2: 3,5
Final coefficients: Vector(row=false, value=[0.3333333333333357 1.5])
Regression equation: y = 1.500000 * x + 0.333333
```

## SystemSolver

The purpose of this example is to show another use case of the Matrix Vector
classes to compute the solution to a linear system of equations. See below for
an example run of the program.

-----

### System of Equations

$$
\begin{alignedat}{3}
   2x_1 &{ }+{ }&  x_2 &{ }+{ }& 3x_3 &= 10 \\
    x_1 &{ }-{ }& 2x_2 &{ }+{ }&  x_3 &= 10 \\
  -4x_1 &{ }+{ }& 3x_2 &{ }+{ }& 2x_3 &= 5
\end{alignedat}
$$

$$
\begin{bmatrix*}
  x_1 \\\ x_2 \\\ x_3
\end{bmatrix*} =
\begin{bmatrix*}
  -1 \\\ 3 \\\ 5
\end{bmatrix*}
$$

-----

### Program Output

```text
Enter the number of equations: 3
Enter the number of variables: 3
For an equation a1 * x1 + a2 * x2 + a3 * x3 = c,
enter the coefficients in the form a1, a2, ..., c
Equation 0: 2,1,3,10
Equation 1: 1,-2,1,10
Equation 2: -4,3,2,5
Final matrix: Matrix(value=[
[1.0 0.0 0.0 -1.0]
[0.0 1.0 0.0 -3.0]
[0.0 0.0 1.0 5.0]
])
One Solution:
x_1 = -1.0
x_2 = -3.0
x_3 = 5.0
```
