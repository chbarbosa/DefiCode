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
        performTest("12 + 34", new BigDecimal(46));
    }

    @Test
    void shouldPreserveExactDivisionPrecision(){
        performTest("1/16", new BigDecimal("0.0625"));
    }

    @Test
    void shouldEvaluateNegativeFirstOperand(){
        performTest("-5+3", new BigDecimal(-2));
    }

    @Test
    void shouldEvaluateNegativeSecondOperand(){
        performTest("5 * -2", new BigDecimal(-10));
    }

    @Test
    void shouldEvaluateTwoNegativeOperands(){
        performTest("-5*-2", new BigDecimal(10));
    }

    @Test
    void shouldEvaluateSubtractionOfNegativeNumber(){
        performTest("5--2", new BigDecimal(7));
    }

    @Test
    void shouldEvaluateNegativeDecimal(){
        performTest("-2.8*3", new BigDecimal("-8.4"));
    }    
    
    @Test
    void shouldRejectNullExpression(){
        // Arrange
        ExpressionService expressionService = new  ExpressionService();

        // Act
        assertThrows(IllegalArgumentException.class,
            () -> expressionService.evaluate(null));
    }  
    
    @Test
    void shouldRejectEmptyExpression(){
        // Arrange
        ExpressionService expressionService = new  ExpressionService();

        // Act
        assertThrows(IllegalArgumentException.class,
            () -> expressionService.evaluate(""));
    }  

    @Test
    void shouldRejectExpressionWithSpaces(){
        // Arrange
        ExpressionService expressionService = new  ExpressionService();

        // Act
        assertThrows(IllegalArgumentException.class,
            () -> expressionService.evaluate("  "));
    } 
    
    @Test
    void shouldRejectIncompleteExpression(){
        // Arrange
        ExpressionService expressionService = new  ExpressionService();

        // Act
        assertThrows(IllegalArgumentException.class,
            () -> expressionService.evaluate("5+"));
    }  
    
    @Test
    void shouldRejectIncompleteExpression2(){
        // Arrange
        ExpressionService expressionService = new  ExpressionService();

        // Act
        assertThrows(IllegalArgumentException.class,
            () -> expressionService.evaluate("1 5+3"));
    } 
    
    @Test
    void shouldRejectInvalidCharacters(){
        // Arrange
        ExpressionService expressionService = new  ExpressionService();

        // Act
        assertThrows(IllegalArgumentException.class,
            () -> expressionService.evaluate("abc+2"));
    }  
    
    @Test
    void shouldRejectUnsupportedOperator(){
        // Arrange
        ExpressionService expressionService = new  ExpressionService();

        // Act
        assertThrows(IllegalArgumentException.class,
            () -> expressionService.evaluate("5%0"));
    }

    private void performTest(String expression, BigDecimal expectDecimal) {
        // Arrange
        ExpressionService expressionService = new  ExpressionService();

        // Act
        BigDecimal result = expressionService.evaluate(expression);

        // Assert
        assertThat(result).isEqualByComparingTo(expectDecimal);
    }
}
