package lab;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

    @Test
    public void testSimple() {
        Calculator c = new Calculator(name -> 0.0);
        assertEquals(7, c.evaluate("3+4"));
    }

    @Test
    public void testWithParentheses() {
        Calculator c = new Calculator(name -> 0.0);
        assertEquals(14, c.evaluate("2*(3+4)"));
    }

    @Test
    public void testVariables() {
        Calculator c = new Calculator(name -> {
            if (name.equals("x")) return 5.0;
            return 0.0;
        });

        assertEquals(10, c.evaluate("2*x"));
    }
}

