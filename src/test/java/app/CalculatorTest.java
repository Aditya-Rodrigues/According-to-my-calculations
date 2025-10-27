package app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

final class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test void examples_from_prompt() {
        assertEquals(7.0,  calc.evaluate("2 + 5"));
        assertEquals(33.0, calc.evaluate("3 + 6 * 5"));
        assertEquals(20.0, calc.evaluate("4 * (2 + 3)"));
        assertEquals(2.0,  calc.evaluate("(7 + 9) / 8"));
    }

    @Test void whitespace_and_multidigit() {
        assertEquals(123.0, calc.evaluate("  100  +  23 "));
        assertEquals(14.0,  calc.evaluate("(10+2) + 2"));
    }

    @Test void precedence_and_associativity() {
        assertEquals(9.0,  calc.evaluate("1 + 2 * 4"));
        assertEquals(14.0, calc.evaluate("20 - 3 * 2"));
        assertEquals(7.0,  calc.evaluate("8 - 3 + 2"));
    }

    @Test void nested_parentheses() {
        assertEquals(11.0, calc.evaluate("3 * (2 + (4 - 1))"));
    }
}