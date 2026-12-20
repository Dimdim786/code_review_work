import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    Calculator calculator = new Calculator();

    @Test
    void add() {
        assertEquals(8, calculator.add(5, 3));
    }

    @Test
    void dif() {
        assertEquals(6, calculator.dif(10, 4));
    }

    @Test
    void div() {
        assertEquals(4, calculator.div(20, 5));
    }

    @Test
    void times() {
        assertEquals(15, calculator.times(3, 5));
    }

    @Test
    void solver() {
        assertEquals(14, calculator.solver());
        assertEquals(44, calculator.solver());
    }
}