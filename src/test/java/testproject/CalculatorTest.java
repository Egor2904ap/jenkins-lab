package testproject;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

public class CalculatorTest {

    @Test
    public void testSum() {
        assertThat(Calculator.sum(2, 2)).isEqualTo(4);
    }

    @Test
    public void testSubtract() {
        assertThat(Calculator.subtract(3,2)).isEqualTo(1);
    }


    @Test
    public void testSumPositiveNumbers() {
        assertEquals(5, Calculator.sum(2, 3));
    }

    @Test
    public void testSumNegativeNumbers() {
        assertEquals(-5, Calculator.sum(-2, -3));
    }

    @Test
    public void testSumMixedNumbers() {
        assertEquals(1, Calculator.sum(-2, 3));
        assertEquals(-1, Calculator.sum(2, -3));
    }

    @Test
    public void testSumWithZero() {
        assertEquals(5, Calculator.sum(5, 0));
        assertEquals(-5, Calculator.sum(-5, 0));
        assertEquals(0, Calculator.sum(0, 0));
    }

    @Test
    public void testSubtractPositiveNumbers() {
        assertEquals(2, Calculator.subtract(5, 3));
    }

    @Test
    public void testSubtractNegativeNumbers() {
        assertEquals(-2, Calculator.subtract(-5, -3));
        assertEquals(2, Calculator.subtract(-3, -5));
    }

    @Test
    public void testSubtractMixedNumbers() {
        assertEquals(-5, Calculator.subtract(-2, 3));
        assertEquals(5, Calculator.subtract(2, -3));
    }

    @Test
    public void testSubtractWithZero() {
        assertEquals(5, Calculator.subtract(5, 0));
        assertEquals(-5, Calculator.subtract(0, 5));
        assertEquals(0, Calculator.subtract(5, 5));
    }

}
