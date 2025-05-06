package web.service;

import static org.junit.Assert.*;
import org.junit.Test;

import web.service.MathQuestionService;

/**
 * Unit tests for MathQuestionService functions.
 * These test both correct functionality and error handling for invalid inputs.
 */
public class TestMathQuestionService {

    // --- Addition Tests ---

    @Test
    public void testQ1Addition_ValidInput() {
        double result = MathQuestionService.q1Addition("3", "4");
        assertEquals(7.0, result, 0.001);
    }

    @Test
    public void testQ1Addition_NegativeInput() {
        double result = MathQuestionService.q1Addition("-5", "2");
        assertEquals(-3.0, result, 0.001);
    }

    @Test
    public void testQ1Addition_DecimalInput() {
        double result = MathQuestionService.q1Addition("2.5", "3.1");
        assertEquals(5.6, result, 0.001);
    }

    @Test(expected = NumberFormatException.class)
    public void testQ1Addition_InvalidInput() {
        MathQuestionService.q1Addition("abc", "4");
    }

    // --- Subtraction Tests ---

    @Test
    public void testQ2Subtraction_ValidInput() {
        double result = MathQuestionService.q2Subtraction("10", "4");
        assertEquals(6.0, result, 0.001);
    }

    @Test
    public void testQ2Subtraction_NegativeResult() {
        double result = MathQuestionService.q2Subtraction("3", "7");
        assertEquals(-4.0, result, 0.001);
    }

    @Test
    public void testQ2Subtraction_DecimalInput() {
        double result = MathQuestionService.q2Subtraction("5.5", "2.2");
        assertEquals(3.3, result, 0.001);
    }

    @Test(expected = NumberFormatException.class)
    public void testQ2Subtraction_InvalidInput() {
        MathQuestionService.q2Subtraction("five", "2");
    }
}