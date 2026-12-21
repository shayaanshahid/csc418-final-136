package pk.edu.comsats.csc418;

public class Calculator {

    // Personal parameters for N = 136
    static final int K = 3; // (136 mod 9) + 2 = 1 + 2
    static final int C = 6; // 136 mod 13

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }

    /** Personal formula: score(x) = x * K + C. Throws on int overflow instead of wrapping. */
    public int score(int x) {
        return Math.addExact(Math.multiplyExact(x, K), C);
    }
}
