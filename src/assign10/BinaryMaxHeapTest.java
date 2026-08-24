package assign10;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BinaryMaxHeapTest {

	private BinaryMaxHeap<Integer> heap;

	@BeforeEach
	void setUp() throws Exception {
		heap = new BinaryMaxHeap<Integer>();
	}

	@Test
	void newHeapIsEmpty() {
		assertTrue(heap.isEmpty());
		assertEquals(0, heap.size());
	}

	@Test
	void peekEmptyThrows() {
		assertThrows(NoSuchElementException.class, () -> heap.peek());
	}

	@Test
	void extractEmptyThrows() {
		assertThrows(NoSuchElementException.class, () -> heap.extract());
	}

	@Test
	void addSingleItem() {
		heap.add(5);
		assertFalse(heap.isEmpty());
		assertEquals(1, heap.size());
		assertEquals(5, heap.peek());
	}

	@Test
	void peekReturnsMaximum() {
		heap.add(3);
		heap.add(9);
		heap.add(1);
		heap.add(7);
		assertEquals(9, heap.peek());
		assertEquals(4, heap.size());
	}

	@Test
	void peekDoesNotRemove() {
		heap.add(4);
		heap.peek();
		assertEquals(1, heap.size());
	}

	@Test
	void extractReturnsAndRemovesMaximum() {
		heap.add(3);
		heap.add(9);
		heap.add(1);
		assertEquals(9, heap.extract());
		assertEquals(2, heap.size());
		assertEquals(3, heap.peek());
	}

	@Test
	void extractInDescendingOrder() {
		int[] values = { 5, 2, 8, 1, 9, 3, 7 };
		for (int v : values) {
			heap.add(v);
		}
		assertEquals(9, heap.extract());
		assertEquals(8, heap.extract());
		assertEquals(7, heap.extract());
		assertEquals(5, heap.extract());
		assertEquals(3, heap.extract());
		assertEquals(2, heap.extract());
		assertEquals(1, heap.extract());
		assertTrue(heap.isEmpty());
	}

	@Test
	void addTriggersResize() {
		for (int i = 1; i <= 20; i++) {
			heap.add(i);
		}
		assertEquals(20, heap.size());
		assertEquals(20, heap.peek());
	}

	@Test
	void handlesDuplicates() {
		heap.add(4);
		heap.add(4);
		heap.add(4);
		assertEquals(3, heap.size());
		assertEquals(4, heap.extract());
		assertEquals(4, heap.extract());
		assertEquals(4, heap.extract());
		assertTrue(heap.isEmpty());
	}

	@Test
	void clearEmptiesHeap() {
		heap.add(1);
		heap.add(2);
		heap.add(3);
		heap.clear();
		assertTrue(heap.isEmpty());
		assertEquals(0, heap.size());
		assertThrows(NoSuchElementException.class, () -> heap.peek());
	}

	@Test
	void listConstructorBuildsHeap() {
		BinaryMaxHeap<Integer> built = new BinaryMaxHeap<Integer>(Arrays.asList(4, 10, 2, 8, 6, 1));
		assertEquals(6, built.size());
		assertEquals(10, built.extract());
		assertEquals(8, built.extract());
		assertEquals(6, built.extract());
	}

	@Test
	void comparatorConstructorMakesMinHeap() {
		BinaryMaxHeap<Integer> minHeap = new BinaryMaxHeap<Integer>(Comparator.reverseOrder());
		minHeap.add(5);
		
		minHeap.add(1);
		minHeap.add(3);
		assertEquals(1, minHeap.peek());
		assertEquals(1, minHeap.extract());
		assertEquals(3, minHeap.extract());
	}

	@Test
	void toArrayHasRootFirst() {
		heap.add(3);
		heap.add(9);
		heap.add(7);
		Object[] array = heap.toArray();
		assertEquals(3, array.length);
		
		assertEquals(9, array[0]);
	}

	@Test
	void worksWithStrings() {
		BinaryMaxHeap<String> words = new BinaryMaxHeap<String>();
		words.add("apple");
		words.add("zebra");
		words.add("mango");
		assertEquals("zebra", words.extract());
		assertEquals("mango", words.extract());
		assertEquals("apple", words.extract());
	}
}
