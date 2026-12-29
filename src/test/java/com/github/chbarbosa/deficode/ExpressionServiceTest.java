package com.github.chbarbosa.deficode;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ExpressionServiceTest {

    @Test
    void shouldEvaluateSimpleAddition(){
        // Arrange
        ExpressionService expressionService = new  ExpressionService();

        // Act
        BigDecimal result = expressionService.evaluate("1+2");

        // Assert
        assertThat(result).isEqualByComparingTo(new BigDecimal("3"));
    }

    @Test
    void shouldEvaluateSimpleSubtraction(){
        // Arrange
        ExpressionService expressionService = new  ExpressionService();

        // Act
        BigDecimal result = expressionService.evaluate("5-4");

        // Assert
        assertThat(result).isEqualByComparingTo(new BigDecimal(1));
    }

    @Test
    void shouldEvaluateSimpleMultiplication(){
        // Arrange
        ExpressionService expressionService = new  ExpressionService();

        // Act
        BigDecimal result = expressionService.evaluate("5*2");

        // Assert
        assertThat(result).isEqualByComparingTo(new BigDecimal(10));
    }

    @Test
    void shouldEvaluateSimpleDivision(){
        // Arrange
        ExpressionService expressionService = new  ExpressionService();

        // Act
        BigDecimal result = expressionService.evaluate("6/2");

        // Assert
        assertThat(result).isEqualByComparingTo(new BigDecimal(3));
    }

    @Test
    void shouldEvaluateDivisionWithFraction(){
        // Arrange
        ExpressionService expressionService = new  ExpressionService();

        // Act
        BigDecimal result = expressionService.evaluate("5/2");

        // Assert
        assertThat(result).isEqualByComparingTo(new BigDecimal("2.5"));
    }
    @Test
    void shouldEvaluateDivisionRoundUp(){
        // Arrange
        ExpressionService expressionService = new  ExpressionService();

        // Act
        BigDecimal result1 = expressionService.evaluate("1/3");
        BigDecimal result2 = expressionService.evaluate("2/3");

        // Assert
        assertThat(result1).isEqualByComparingTo(new BigDecimal("0.333"));
        assertThat(result2).isEqualByComparingTo(new BigDecimal("0.667"));
    }    
    
    @Test
    void shouldEvaluateDivisionWithZero(){
        // Arrange
        ExpressionService expressionService = new  ExpressionService();

        // Act
        assertThrows(ArithmeticException.class,
            () -> expressionService.evaluate("5/0"));
    }

    @Test
    void shouldEvaluateMultiDigitAddition(){
        // Arrange
        ExpressionService expressionService = new  ExpressionService();

        // Act
        BigDecimal result = expressionService.evaluate("123+456");

        // Assert
        assertThat(result).isEqualByComparingTo(new BigDecimal(579));
    }

    @Test
    void shouldEvaluateDecimalMultiplication(){
        // Arrange
        ExpressionService expressionService = new  ExpressionService();

        // Act
        BigDecimal result = expressionService.evaluate("2.8*3");

        // Assert
        assertThat(result).isEqualByComparingTo(new BigDecimal("8.4"));
    }

    @Test
    void shouldEvaluateDecimalAddition(){
        // Arrange
        ExpressionService expressionService = new  ExpressionService();

        // Act
        BigDecimal result = expressionService.evaluate("4.5555+1");

        // Assert
        assertThat(result).isEqualByComparingTo(new BigDecimal("5.5555"));
    }

    @Test
    void shouldEvaluateExpressionWithSpaces(){
        // Arrange
        ExpressionService expressionService = new  ExpressionService();

        // Act
        BigDecimal result = expressionService.evaluate("12 + 34");

        // Assert
        assertThat(result).isEqualByComparingTo(new BigDecimal(46));
    }

    @Test
    void shouldPreserveExactDivisionPrecision(){
        // Arrange
        ExpressionService expressionService = new  ExpressionService();

        // Act
        BigDecimal result = expressionService.evaluate("1/16");

        // Assert
        assertThat(result).isEqualByComparingTo(new BigDecimal("0.0625"));
    }
}
