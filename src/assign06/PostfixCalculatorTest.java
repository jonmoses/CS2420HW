package assign06;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PostfixCalculatorTest {

	private static final double error = 1e-9;

	@Test
	void evaluateAddition() {
		assertEquals(7.0, PostfixCalculator.evaluate("3 4 +"), error);
	}

	@Test
	void evaluateSubtractionOrder() {
		assertEquals(2.0, PostfixCalculator.evaluate("5 3 -"), error);
	}

	@Test
	void evaluateMultiplication() {
		assertEquals(12.0, PostfixCalculator.evaluate("3 4 *"), error);
	}

	@Test
	void evaluateDivisionOrder() {
		assertEquals(3.0, PostfixCalculator.evaluate("6 2 /"), error);
	}

	@Test
	void evaluateChainedExpression() {
		assertEquals(15.0, PostfixCalculator.evaluate("10 2 3 + +"), error);
	}
}
