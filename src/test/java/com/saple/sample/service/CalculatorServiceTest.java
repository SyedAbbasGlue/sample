package com.example.demo.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CalculatorServiceTest {

  private CalculatorService calculator;

  @BeforeEach
  void setUp() {
    calculator = new CalculatorService();
  }

  @Test
  void testAdd() {
    assertEquals(5, calculator.add(2, 3));
    assertEquals(0, calculator.add(-1, 1));
    assertEquals(-5, calculator.add(-2, -3));
  }

  //  @Test
  //  void testSubtract() {
  //    assertEquals(1, calculator.subtract(3, 2));
  //    assertEquals(-2, calculator.subtract(-1, 1));
  //    assertEquals(10, calculator.subtract(5, -5));
  //  }
  //
  //  @Test
  //  void testMultiply() {
  //    assertEquals(6, calculator.multiply(2, 3));
  //    assertEquals(0, calculator.multiply(0, 5));
  //    assertEquals(-10, calculator.multiply(-2, 5));
  //  }
  //
  //  @Test
  //  void testDivide() {
  //    assertEquals(2.0, calculator.divide(4, 2));
  //    assertEquals(2.5, calculator.divide(5, 2));
  //    assertEquals(-2.0, calculator.divide(-4, 2));
  //  }

  //  @Test
  //  void testDivideByZero() {
  //    assertThrows(
  //        IllegalArgumentException.class,
  //        () -> {
  //          calculator.divide(5, 0);
  //        });
  //  }

  @Test
  void testIsEven() {
    assertTrue(calculator.isEven(2));
    assertTrue(calculator.isEven(0));
    assertTrue(calculator.isEven(-4));
    assertFalse(calculator.isEven(1));
    assertFalse(calculator.isEven(-1));
  }

  @Test
  void testFactorial() {
    assertEquals(1, calculator.factorial(0));
    assertEquals(1, calculator.factorial(1));
    assertEquals(120, calculator.factorial(5));
    assertEquals(24, calculator.factorial(4));
  }

  @Test
  void testFactorialNegative() {
    assertThrows(
        IllegalArgumentException.class,
        () -> {
          calculator.factorial(-1);
        });
  }
}
