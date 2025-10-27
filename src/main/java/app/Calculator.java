package app;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;


public final class Calculator {

    public double evaluate(String infix) {
        List<String> tokens = tokenize(infix);
        List<String> rpn = infixToPostfix(tokens);
        return evalPostfix(rpn);
    }

    private static List<String> tokenize(String s) {
        List<String> out = new ArrayList<>();
        int i = 0, n = s.length();
        while (i < n) {
            char c = s.charAt(i);

            if (Character.isWhitespace(c)) { i++; continue; }

            if (Character.isDigit(c)) {
                int j = i + 1;
                while (j < n && Character.isDigit(s.charAt(j))) j++;
                out.add(s.substring(i, j));
                i = j;
            } else if (isOperatorChar(c) || c == '(' || c == ')') {
                out.add(String.valueOf(c));
                i++;
            } else {
                throw new IllegalArgumentException("Unexpected char: '" + c + "'");
            }
        }
        return out;
    }

    private static boolean isOperatorChar(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    private static List<String> infixToPostfix(List<String> tokens) {
        List<String> output = new ArrayList<>();
        Deque<String> opStack = new ArrayDeque<>();

        for (String t : tokens) {
            if (isNumber(t)) {
                output.add(t);
            } else if (isOperator(t)) {
                while (!opStack.isEmpty() && isOperator(opStack.peek())) {
                    String top = opStack.peek();
                    if ((isLeftAssoc(t) && precedence(t) <= precedence(top)) ||
                            (!isLeftAssoc(t) && precedence(t) < precedence(top))) {
                        output.add(opStack.pop());
                    } else break;
                }
                opStack.push(t);
            } else if (t.equals("(")) {
                opStack.push(t);
            } else if (t.equals(")")) {
                while (!opStack.isEmpty() && !opStack.peek().equals("(")) {
                    output.add(opStack.pop());
                }
                if (opStack.isEmpty() || !opStack.peek().equals("(")) {
                    throw new IllegalArgumentException("Mismatched parentheses");
                }
                opStack.pop(); // discard '('
            } else {
                throw new IllegalArgumentException("Bad token: " + t);
            }
        }

        while (!opStack.isEmpty()) {
            String top = opStack.pop();
            if (top.equals("(") || top.equals(")")) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(top);
        }
        return output;
    }

    private static boolean isNumber(String t) {
        return !t.isEmpty() && Character.isDigit(t.charAt(0));
    }

    private static boolean isOperator(String t) {
        return t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/");
    }

    private static int precedence(String op) {
        return switch (op) {
            case "+", "-" -> 1;
            case "*", "/" -> 2;
            default -> throw new IllegalArgumentException("Unknown op: " + op);
        };
    }

    private static boolean isLeftAssoc(String op) { return true; }

    private static double evalPostfix(List<String> rpn) {
        Deque<Double> stack = new ArrayDeque<>();
        for (String t : rpn) {
            if (isNumber(t)) {
                stack.push(Double.valueOf(t));
            } else if (isOperator(t)) {
                if (stack.size() < 2) throw new IllegalStateException("Insufficient operands for " + t);
                double b = stack.pop();
                double a = stack.pop();
                switch (t) {
                    case "+" -> stack.push(a + b);
                    case "-" -> stack.push(a - b);
                    case "*" -> stack.push(a * b);
                    case "/" -> stack.push(a / b);
                }
            } else {
                throw new IllegalArgumentException("Bad token in RPN: " + t);
            }
        }
        if (stack.size() != 1) throw new IllegalStateException("Invalid RPN evaluation state");
        return stack.pop();
    }
}