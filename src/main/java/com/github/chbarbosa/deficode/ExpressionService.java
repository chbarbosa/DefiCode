package com.github.chbarbosa.deficode;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ExpressionService {

    private static final int ESCALE_LIMIT = 3;

    private record Operator(Character value, int index) {};
    
    private static final Character MINUS = '-';

    private static final List<Character> VALID_OPERATORS = List.of('+', '*', '/', MINUS);


    public BigDecimal evaluate(String expression) {

        validateExpression(expression);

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

    private void validateExpression(String expression) {
        if (expression == null 
            || "".equals(expression)) {
            throw new IllegalArgumentException();
        }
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
            if (value.equals(MINUS)) {
                if (expression.indexOf(MINUS, 1) == -1) {
                    // S'il n'y a pas de seconde minus.
                    continue;
                }
                return treatMinusOperator(expression);
            }
            int idx = expression.indexOf(value);
            //System.out.println("xp: " + expression + "  operator: " + value + "index" + idx);
            if (idx >= 0) {
                return new Operator(value, idx);
            }
        }
        throw new IllegalArgumentException("Opérateur non trouvé");
    }

    private Operator treatMinusOperator(String expression) {
        int secondMinus = expression.indexOf(MINUS, 1);
        
        int l = secondMinus - 1;
        while (l >= 0 && Character.isWhitespace(expression.charAt(l))) {
            l--;
        }
        if ((l >= 0 && VALID_OPERATORS.contains(expression.charAt(l)))) {
            return new Operator(expression.charAt(l), l);
        }
        if ((l >= 0 && Character.isDigit(expression.charAt(l)))) {
            return new Operator(MINUS, secondMinus);
        }

        int r = secondMinus + 1;
        while (r < expression.length() && Character.isWhitespace(expression.charAt(r))) {
            r++;
        }
        if (r < expression.length() && MINUS.equals(expression.charAt(r))) {
            r++;
        }
        if (r < expression.length() && Character.isDigit(expression.charAt(r))) {
            return new Operator(MINUS, secondMinus);
        }
        throw new ArithmeticException("Soustraction invalide");
    }
}
