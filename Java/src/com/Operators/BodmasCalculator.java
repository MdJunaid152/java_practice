package com.Operators;
import java.util.Stack;

public class BodmasCalculator {

    public static double evaluate(String expression) {
        Stack<Double> values = new Stack<>();
        Stack<Character> ops = new Stack<>();

        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);

            // Skip whitespace
            if (c == ' ') {
                continue;
            }

            // 1. If current token is a number (including decimals), push it to values stack
            if (Character.isDigit(c) || c == '.') {
                StringBuilder sb = new StringBuilder();
                while (i < expression.length() && (Character.isDigit(expression.charAt(i)) || expression.charAt(i) == '.')) {
                    sb.append(expression.charAt(i++));
                }
                values.push(Double.parseDouble(sb.toString()));
                i--; // Adjust index since the for-loop will increment it
            }
            // 2. Opening bracket: push to ops stack
            else if (c == '(') {
                ops.push(c);
            }
            // 3. Closing bracket: solve entire brace
            else if (c == ')') {
                while (!ops.isEmpty() && ops.peek() != '(') {
                    values.push(applyOp(ops.pop(), values.pop(), values.pop()));
                }
                if (!ops.isEmpty()) {
                    ops.pop(); // Remove '('
                }
            }
            // 4. Current token is an operator
            else if (isOperator(c)) {
                // While top of 'ops' has same or greater precedence to current token, apply operator
                while (!ops.isEmpty() && hasPrecedence(c, ops.peek())) {
                    values.push(applyOp(ops.pop(), values.pop(), values.pop()));
                }
                ops.push(c);
            }
        }

        // Entire expression has been parsed; apply remaining ops to remaining values
        while (!ops.isEmpty()) {
            values.push(applyOp(ops.pop(), values.pop(), values.pop()));
        }

        return values.pop();
    }

    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    // Returns true if 'op2' has higher or same precedence as 'op1'
    private static boolean hasPrecedence(char op1, char op2) {
        if (op2 == '(' || op2 == ')') {
            return false;
        }
        // Exponent (^) is right-associative, so ^ does not pop another ^
        if (op1 == '^' && op2 == '^') {
            return false;
        }
        return getPrecedence(op2) >= getPrecedence(op1);
    }

    private static int getPrecedence(char op) {
        switch (op) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3; // Orders / Exponents
            default:
                return -1;
        }
    }

    // Note: 'b' is popped first, so 'a' is the left operand and 'b' is the right operand
    private static double applyOp(char op, double b, double a) {
        switch (op) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                if (b == 0) {
                    throw new ArithmeticException("Cannot divide by zero");
                }
                return a / b;
            case '^':
                return Math.pow(a, b);
            default:
                return 0;
        }
    }

    public static void main(String[] args) {
        String expr1 = "10 + 2 * 6";
        String expr2 = "(10 + 2) * 6";
        String expr3 = "100 + 200 / 2 * 5 + 2 ^ 3";

        System.out.println(expr1 + " = " + evaluate(expr1)); // 22.0
        System.out.println(expr2 + " = " + evaluate(expr2)); // 72.0
        System.out.println(expr3 + " = " + evaluate(expr3)); // 608.0
    }
}