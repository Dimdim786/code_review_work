import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    Calculator c = new Calculator();

    @Test
    void add() {
        assertEquals(3, c.add(1, 2));
    }

    @Test
    void dif() {
        assertEquals(4, c.dif(6, 2));
    }

    @Test
    void div() {
        assertEquals(5, c.div(25, 5));
    }

    @Test
    void times() {
        assertEquals(4, c.times(2, 2));
    }

    @Test
    void solver() {
        assertEquals(9, c.solver());
    }
}