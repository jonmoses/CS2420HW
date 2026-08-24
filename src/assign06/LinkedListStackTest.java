package assign06;

import static org.junit.jupiter.api.Assertions.*;

import java.util.NoSuchElementException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LinkedListStackTest {

	private LinkedListStack<String> stack;

	@BeforeEach
	void setUp() throws Exception {
		stack = new LinkedListStack<String>();
	}

	@Test
	void push() {
		stack.push("a");
		assertEquals("a", stack.peek());
		assertEquals(1, stack.size());
	}

	@Test
	void peek() {
		stack.push("a");
		stack.push("b");
		assertEquals("b", stack.peek());
		assertEquals(2, stack.size());
	}

	@Test
	void peekOnEmptyThrows() {
		assertThrows(NoSuchElementException.class, () -> stack.peek());
	}

	@Test
	void pop() {
		stack.push("first");
		stack.push("second");
		assertEquals("second", stack.pop());
		assertEquals("first", stack.pop());
		assertTrue(stack.isEmpty());
	}

	@Test
	void popOnEmptyThrows() {
		assertThrows(NoSuchElementException.class, () -> stack.pop());
	}

	@Test
	void size() {
		assertEquals(0, stack.size());
		stack.push("x");
		stack.push("y");
		assertEquals(2, stack.size());
	}

	@Test
	void isEmpty() {
		assertTrue(stack.isEmpty());
		stack.push("x");
		assertFalse(stack.isEmpty());
	}

	@Test
	void clear() {
		stack.push("x");
		stack.push("y");
		stack.clear();
		assertTrue(stack.isEmpty());
		assertEquals(0, stack.size());
	}
}
