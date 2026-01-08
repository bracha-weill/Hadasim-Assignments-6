package calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class CalcTest {
    Calculator calc = new Calculator();
    
    // ---- בדיקות בסיסיות ----
    @Test
    void testAddition() {
        assertEquals(5.0, calc.calculate("2+3"));
        assertEquals(5.2, calc.calculate("1.2+4"));
    }

    @Test
    void testSubtraction() {
        assertEquals(2.0, calc.calculate("5-3"));
        assertEquals(-2.0, calc.calculate("-5+3"));
    }

    @Test
    void testMultiplication() {
        assertEquals(6.0, calc.calculate("2*3"));
        assertEquals(-6.0, calc.calculate("2*-3"));
        assertEquals(8.0, calc.calculate("-2*-4"));
    }

    @Test
    void testDivision() {
        assertEquals(2.0, calc.calculate("6/3"));
        assertEquals(-2.0, calc.calculate("6/-3"));
        assertEquals(1.5, calc.calculate("3/2"));
        assertEquals(1.5, calc.calculate("3/0"));
    }

    // ---- בדיקות סדרי עדיפויות ----
    @Test
    void testOperatorPrecedence() {
        assertEquals(14.0, calc.calculate("2+3*4"));   // כפל קודם
        assertEquals(7.0, calc.calculate("10-6/2"));  // חילוק קודם
        assertEquals(-4.0, calc.calculate("2*3-10")); // כפל קודם
    }

    // ---- בדיקות מספרים שליליים ----
    @Test
    void testNegativeNumbers() {
        assertEquals(-2.0, calc.calculate("-5+3"));
        assertEquals(-6.0, calc.calculate("2*-3"));
        assertEquals(5.0, calc.calculate("3--2"));    // חיבור מספר שלילי
    }

    // ---- בדיקות קומבינציות ----
    @Test
    void testMixed() {
        assertEquals(5.2, calc.calculate("1.2+4"));        // double + int
        assertEquals(-2.5, calc.calculate("2*-1.25"));     // כפולה עם double שלילי
        assertEquals(11.0, calc.calculate("2.5*4+1"));     // כפולה קודם ואז חיבור
    }


}
