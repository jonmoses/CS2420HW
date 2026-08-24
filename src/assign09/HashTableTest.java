package assign09;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests for the HashTable class. Exercises the Map operations across several key
 * types (not just the StudentXHash classes) and covers the tricky double-hashing
 * behaviors: collisions, lazy deletion, and rehashing.
 *
 * @author Jon Moses
 * @version July 2026
 */
class HashTableTest {

	// A couple of tables to reuse across tests. Set them up in setUp().
	private HashTable<String, Integer> stringTable;
	private HashTable<Integer, String> intTable;

	@BeforeEach
	void setUp() throws Exception {
		// TODO: Construct fresh, empty tables here so each test starts clean.
		stringTable = new HashTable<String, Integer>();
		intTable = new HashTable<Integer, String>();
	}

	@Test
	void newTableIsEmpty() {
		// TODO: A freshly built table should report size 0 and isEmpty() == true.
	}

	@Test
	void putThenGetReturnsValue() {
		// TODO: put a key/value, then assert get(key) returns that value and
		// containsKey(key) is true and size is 1.
	}

	@Test
	void putReturnsNullForNewKeyAndOldValueOnOverwrite() {
		// TODO: put(k, v1) should return null (no previous mapping).
		// put(k, v2) should return v1, get(k) should now be v2, and size should
		// still be 1 (overwrite does not add a mapping).
	}

	@Test
	void getMissingKeyReturnsNull() {
		// TODO: get / containsKey for a key never inserted should be null / false.
	}

	@Test
	void removeReturnsValueAndDeletes() {
		// TODO: put a key, remove it: remove should return the old value, then
		// get(key) is null, containsKey(key) is false, size decremented.
	}

	@Test
	void removeMissingKeyReturnsNull() {
		// TODO: remove of a key that was never present returns null and leaves size
		// unchanged.
	}

	@Test
	void tombstoneDoesNotBreakProbing() {
		// TODO: This is the key lazy-deletion test.
		// Insert several keys that you expect to collide / share a probe path,
		// remove one that sits EARLY in a probe sequence, then confirm a key that
		// sat LATER in that same sequence is still found by get/containsKey.
		// (If remove used null instead of a tombstone, the later key would become
		// unreachable and this test would fail.)
	}

	@Test
	void reusesTombstoneOnInsert() {
		// TODO: put a key, remove it, then put a NEW key and confirm the table still
		// works and size is correct. Optionally insert enough to confirm deleted
		// slots get reused rather than leaking capacity.
	}

	@Test
	void handlesManyEntriesAndRehashes() {
		// TODO: Insert enough entries (e.g. well over 75 into the initial capacity
		// of 101) to force at least one rehash. Then assert EVERY inserted key is
		// still present with its correct value, and size equals the number inserted.
		// This verifies rehashing re-places all entries correctly.
	}

	@Test
	void containsValueFindsValues() {
		// TODO: after inserting some mappings, containsValue returns true for a
		// value that is present and false for one that is not.
	}

	@Test
	void entriesReturnsAllMappings() {
		// TODO: insert n distinct mappings, assert entries().size() == n and that
		// the list contains the expected MapEntry pairs (order does not matter).
		// After removing one, entries().size() should be n-1.
	}

	@Test
	void clearEmptiesTable() {
		// TODO: insert some mappings, clear(), then size == 0, isEmpty() true, and
		// previously-present keys now return null from get.
	}

	@Test
	void worksWithStudentKeys() {
		// TODO: use one of the StudentXHash types as the key (e.g.
		// HashTable<StudentGoodHash, Double>) to confirm custom-key objects work,
		// including that two equal Student objects map to the same entry.
	}

	@Test
	void nullKeyThrowsNullPointerException() {
		// TODO: assertThrows(NullPointerException.class, () -> table.put(null, ...));
		// The table should NOT special-case null; the NPE comes from hashing null.
	}
}
