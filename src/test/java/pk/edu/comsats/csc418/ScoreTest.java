package pk.edu.comsats.csc418;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/** score(x) = x * 3 + 6. Expected values are written out by hand, not computed from K and C. */
class ScoreTest {

    private final Calculator calc = new Calculator();

    @Test
    void scoreOfFiveIsTwentyOne() {
        assertEquals(21, calc.score(5));
    }

    @Test
    void scoreOfZeroIsTheConstant() {
        assertEquals(6, calc.score(0));
    }

    @Test
    void scoreOfNegativeNumber() {
        assertEquals(-6, calc.score(-4));
    }

    @Test
    void scoreOverflowThrows() {
        assertThrows(ArithmeticException.class, () -> calc.score(Integer.MAX_VALUE));
    }
}
