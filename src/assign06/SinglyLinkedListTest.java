package assign06;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Iterator;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SinglyLinkedListTest {

	private SinglyLinkedList<Integer> list;

	@BeforeEach
	void setUp() throws Exception {
		list = new SinglyLinkedList<Integer>();
	}

	private void buildOneTwoThree() {
		list.insertFirst(3);
		list.insertFirst(2);
		list.insertFirst(1);
	}

	@Test
	void insertFirst() {
		list.insertFirst(10);
		list.insertFirst(20);
		assertEquals(20, list.getFirst());
		assertEquals(2, list.size());
	}

	@Test
	void insert() {
		buildOneTwoThree(); 
		list.insert(1, 99); 
		assertEquals(4, list.size());
		assertEquals(1, list.get(0));
		assertEquals(99, list.get(1));
		assertEquals(2, list.get(2));
		assertEquals(3, list.get(3));
	}

	@Test
	void insertOutOfBoundsThrows() {
		assertThrows(IndexOutOfBoundsException.class, () -> list.insert(5, 0));
	}

	@Test
	void getFirst() {
		buildOneTwoThree();
		assertEquals(1, list.getFirst());
	}

	@Test
	void getFirstOnEmptyThrows() {
		assertThrows(NoSuchElementException.class, () -> list.getFirst());
	}

	@Test
	void get() {
		buildOneTwoThree();
		assertEquals(1, list.get(0));
		assertEquals(2, list.get(1));
		assertEquals(3, list.get(2));
	}

	@Test
	void getOutOfBoundsThrows() {
		buildOneTwoThree();
		assertThrows(IndexOutOfBoundsException.class, () -> list.get(3));
	}

	@Test
	void deleteFirst() {
		buildOneTwoThree();
		assertEquals(1, list.deleteFirst());
		assertEquals(2, list.getFirst());
		assertEquals(2, list.size());
	}

	@Test
	void deleteFirstOnEmptyThrows() {
		assertThrows(NoSuchElementException.class, () -> list.deleteFirst());
	}

	@Test
	void delete() {
		buildOneTwoThree(); 
		assertEquals(2, list.delete(1)); 
		assertEquals(2, list.size());
		assertEquals(1, list.get(0));
		assertEquals(3, list.get(1));
	}

	@Test
	void deleteOutOfBoundsThrows() {
		buildOneTwoThree();
		assertThrows(IndexOutOfBoundsException.class, () -> list.delete(3));
	}

	@Test
	void indexOf() {
		buildOneTwoThree(); // [1, 2, 3]
		assertEquals(0, list.indexOf(1));
		assertEquals(2, list.indexOf(3));
		assertEquals(-1, list.indexOf(99));
	}

	@Test
	void size() {
		assertEquals(0, list.size());
		buildOneTwoThree();
		assertEquals(3, list.size());
	}

	@Test
	void isEmpty() {
		assertTrue(list.isEmpty());
		list.insertFirst(1);
		assertFalse(list.isEmpty());
	}

	@Test
	void clear() {
		buildOneTwoThree();
		list.clear();
		assertTrue(list.isEmpty());
		assertEquals(0, list.size());
	}

	@Test
	void toArray() {
		buildOneTwoThree(); // [1, 2, 3]
		Object[] arr = list.toArray();
		assertArrayEquals(new Object[] { 1, 2, 3 }, arr);
	}

	@Test
	void iterator() {
		buildOneTwoThree(); // [1, 2, 3]
		Iterator<Integer> it = list.iterator();
		assertTrue(it.hasNext());
		assertEquals(1, it.next());
		assertEquals(2, it.next());
		assertEquals(3, it.next());
		assertFalse(it.hasNext());
	}
}
