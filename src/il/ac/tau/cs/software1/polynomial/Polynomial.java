package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {
	double[] coefficients;

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.coefficients = new double[] {0.0};
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficients = new double [coefficients.length];
		for (int i=0; i<coefficients.length; i++) {
			this.coefficients[i] = coefficients[i];
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		for (int i=(coefficients.length-1); i>=0; i--){
			if (coefficients[i] != 0.0){
				return i;
			}
		}
		return 0;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n<coefficients.length){
			return coefficients[n];
		}
		return 0.0;
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {		
		if (n < coefficients.length){
			coefficients[n] = c ; 
		}
		else {
			double[] newcoef = new double[n+1];
			for (int i=0 ; i<this.coefficients.length ; i++){
				newcoef[i] = this.coefficients[i];
			}
			newcoef[n] = c ;
			this.coefficients = newcoef ;

		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int me = this.coefficients.length ;
		int you = polynomial.coefficients.length ; 
		int newlen = Math.max(me,you) ; 
		double[] newpoly = new double[newlen];
		for (int i=0 ; i<newlen ; i++ ){
			newpoly[i] = this.getCoefficient(i)+ polynomial.getCoefficient(i);
		} 
		return new Polynomial(newpoly);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] newcoef =  new double [this.coefficients.length];
		for (int i=0 ; i<newcoef.length; i++){
			newcoef[i] = this.getCoefficient(i) * a  ;
		}
		return new Polynomial(newcoef);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double result = 0.0;
		for (int i=0 ; i<this.coefficients.length ; i++){
			result += this.getCoefficient(i) * (Math.pow (x , i));
		}
		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		double[] result = new double[this.coefficients.length];
		for (int i = 1 ; i<this.coefficients.length ; i++){
			result[i-1] = this.getCoefficient(i) * i ;
		}
		return new Polynomial(result);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstderiv = this.getFirstDerivation(); 
		if (firstderiv.computePolynomial(x) != 0) {
			return false ;
		}
		Polynomial second = firstderiv.getFirstDerivation();
		if (second.computePolynomial(x) == 0){
			return false ;
		}
		return true;
	}
}
