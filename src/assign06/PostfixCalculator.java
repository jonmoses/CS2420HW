package assign06;

import java.util.Scanner;

/**
 * Evaluates postfix expressions using a stack.
 * 
 * @author CS 2420 course staff and Jon Moses
 * @version 06/18/2026
 */
public class PostfixCalculator {
    
    /**
     * Evaluates the postfix expression.
     * This method must use an instance of your LinkedListStack class.
     * 
     * @param expression to evaluate
     * @return value that the expression evaluates to
     * @throws IllegalArgumentException if the expression in invalid
     */
    public static double evaluate(String expression) {
    	Scanner scanner = new Scanner(expression);
    	LinkedListStack<Double> numberStack = new LinkedListStack<Double>();
    	while (scanner.hasNext()) {
    		if (scanner.hasNextDouble()) {
    			numberStack.push(scanner.nextDouble());
    		} else {
    			String operator = scanner.next();
    			double right = numberStack.pop();
    			double left = numberStack.pop();
    			numberStack.push(applyOperator(left, operator, right));
    		}
    	}
        return numberStack.pop();
    }
    
    /**
     * Private helper method.
     * Performs one operation using two operands.
     * The operator must be one of "+", "-", "*", or "/".
     * 
     * @param left operand
     * @param operator to apply
     * @param right operand
     * @return the result of applying the operator
     */
    private static double applyOperator(double left, String operator, double right) {
        switch(operator) {
        case "+":
            return left + right;
        case "-":
            return left - right;
        case "*":
            return left * right;
        case "/":
            return left / right;
        }
        throw new IllegalArgumentException("Unsupported operator: " + operator);
    }
}