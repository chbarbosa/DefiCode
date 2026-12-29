package com.github.chbarbosa.deficode;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Set;

import org.springframework.stereotype.Service;

@Service
public class ExpressionService {

    private static final int ESCALE_LIMIT = 3;

    private record Operator(Character value, int index) {};

    private static final Set<Character> VALID_OPERATORS = Set.of('+', '-', '*', '/');

    public BigDecimal evaluate(String expression) {

        Operator op = getOperator(expression);

        BigDecimal num1 = new BigDecimal(expression.substring(0, op.index).trim());
        
        BigDecimal num2 = new BigDecimal(expression.substring(op.index + 1).trim());

        return switch (op.value) {
            case '+' -> num1.add(num2);
            case '-' -> num1.subtract(num2);
            case '*' -> num1.multiply(num2);
            case '/' -> doDivision(num1, num2);
            default -> throw new IllegalArgumentException("Opérateur invalide: " + op);
        };
    }

    private BigDecimal doDivision(BigDecimal num1, BigDecimal num2) {
        if (num2.signum() == 0) {
            throw new ArithmeticException("Division par zéro");
        }
        try {
            return num1.divide(num2);
        } catch (ArithmeticException e) {
            return num1.divide(num2, ESCALE_LIMIT, RoundingMode.HALF_UP);
        }
    }

    private Operator getOperator(String expression) {
        for (Character value : VALID_OPERATORS) {
            int idx = expression.indexOf(value);
            if (idx >= 0) {
                return new Operator(value, idx);
            }
        }
        throw new IllegalArgumentException("Opérateur non trouvé");
    }
}
