package assign09;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jon Moses
 * @version July 2026
 *
 * @param <K> - key type
 * @param <V> - value type
 */
public class HashTable<K, V> implements Map<K, V> {

	private ArrayList<MapEntry<K, V>> table;

	private int capacity;

	private int size;

	private static final int[] PRIMES = { 101, 211, 431, 863, 1733, 3467, 6947, 13901, 27803, 55609, 111227, 222461,
			444929, 889871, 1779761 };

	private final MapEntry<K, V> lazyDeleteValue = new MapEntry<K, V>(null, null);

	private double loadFactorForRehash = 0.75;

	// Running total of occupied slots probed past during put, for experiments.
	private int collisions;

	/**
	 * Creates an empty hash table with an initial capacity of 101.
	 */

	public HashTable() {
		capacity = PRIMES[0];
		size = 0;
		collisions = 0;
		table = makeEmptyTable(capacity);
	}

	/**
	 * Makes a new table of null slots.
	 *
	 * @param cap - the number of slots
	 * @return a list of cap nulls
	 */
	private ArrayList<MapEntry<K, V>> makeEmptyTable(int cap) {
		ArrayList<MapEntry<K, V>> fresh = new ArrayList<MapEntry<K, V>>(cap);
		for (int i = 0; i < cap; i++)
			fresh.add(null);
		return fresh;
	}

	/**
	 * Removes all elements from this map.
	 *
	 */
	@Override
	public void clear() {
		capacity = PRIMES[0];
		size = 0;
		collisions = 0;
		table = makeEmptyTable(capacity);
	}

	/**
	 * Determines whether this map contains the specified key.
	 *
	 * Complexity should be O(1)
	 *
	 * @param key - the key being searched for
	 * @return true if this map contains the key, false otherwise
	 */
	@Override
	public boolean containsKey(K key) {
		return findIndex(key) != -1;
	}

	/**
	 * Determines whether this map contains the specified value.
	 *
	 * O(table length)
	 *
	 * @param value - the value being searched for
	 * @return true if this map contains one or more keys to the specified value,
	 *         false otherwise
	 */
	@Override
	public boolean containsValue(V value) {
		for (MapEntry<K, V> slot : table) {
			if (slot == null || slot == lazyDeleteValue)
				continue;
			if (slot.getValue().equals(value))
				return true;
		}
		return false;
	}

	/**
	 * Returns a list view of the mappings contained in this map, where the ordering
	 * of mappings in the list is insignificant.
	 *
	 * O(table length)
	 *
	 * @return a list containing all mappings (i.e., entries) in this map
	 */
	@Override
	public List<MapEntry<K, V>> entries() {
		ArrayList<MapEntry<K, V>> result = new ArrayList<MapEntry<K, V>>();
		for (MapEntry<K, V> slot : table) {
			if (slot == null || slot == lazyDeleteValue)
				continue;
			result.add(slot);
		}
		return result;
	}

	/**
	 * Gets the value to which the specified key is mapped.
	 *
	 * O(1)
	 *
	 * @param key - the key for which to get the mapped value
	 * @return the value to which the specified key is mapped, or null if this map
	 *         contains no mapping for the key
	 */
	@Override
	public V get(K key) {
		int index = findIndex(key);
		if (index == -1)
			return null;
		return table.get(index).getValue();
	}

	/**
	 * Determines whether this map contains any mappings.
	 *
	 * O(1)
	 *
	 * @return true if this map contains no mappings, false otherwise
	 */
	@Override
	public boolean isEmpty() {
		return size == 0;
	}

	/**
	 * Maps the key to the value, overwriting any existing value.
	 *
	 * O(1)
	 *
	 * @param key   - the key to add or update
	 * @param value - the value to map to the key
	 * @return the previous value for the key, or null if there was no
	 *         mapping for key
	 */
	@Override
	public V put(K key, V value) {
		int start = primaryHash(key);
		int step = secondaryHash(key);

		for (int i = 0; i < capacity; i++) {
			int index = (start + i * step) % capacity;
			MapEntry<K, V> slot = table.get(index);

			if (slot == null) {
				table.set(index, new MapEntry<K, V>(key, value));
				size++;
				if ((double) size / capacity > loadFactorForRehash)
					rehash();
				return null;
			}

			collisions++;

			if (slot == lazyDeleteValue)
				continue;

			if (slot.getKey().equals(key)) {
				V old = slot.getValue();
				slot.setValue(value);
				return old;
			}
		}

		return null;
	}

	/**
	 * Removes the entry for a key
	 *
	 * O(1)
	 *
	 * @param key - the key to be removed
	 * @return the value associated with the key, null otherwise.
	 */
	@Override
	public V remove(K key) {
		int index = findIndex(key);
		if (index == -1)
			return null;
		V old = table.get(index).getValue();
		table.set(index, lazyDeleteValue);
		size--;
		return old;
	}

	/**
	 * Determines the number of mappings in this map.
	 *
	 * O(1)
	 *
	 * @return the number of mappings in this map
	 */
	@Override
	public int size() {
		return size;
	}

	/**
	 * Number of occupied slots probed past across all put calls.
	 *
	 * @return the total collision count
	 */
	public int getCollisions() {
		return collisions;
	}

	/**
	 * Secondary hash function for double hashing.
	 *
	 * @param key - value to hash
	 * @return double hash step size
	 */
	private int secondaryHash(K key) {
		return 97 - Math.abs(key.hashCode()) % 97;
	}

	/**
	 * Primary hash function for double hashing.
	 *
	 * @param key - value to hash
	 * @return the starting index for the key
	 */
	private int primaryHash(K key) {
		return Math.abs(key.hashCode()) % capacity;
	}

	/**
	 * Finds the index where a key is stored.
	 *
	 * @param key - the key to find
	 * @return the index of the key, or -1 if not present
	 */
	private int findIndex(K key) {
		int start = primaryHash(key);
		int step = secondaryHash(key);
		for (int i = 0; i < capacity; i++) {
			int index = (start + i * step) % capacity;
			MapEntry<K, V> slot = table.get(index);
			if (slot == null)
				return -1;
			if (slot == lazyDeleteValue)
				continue;
			if (slot.getKey().equals(key))
				return index;
		}
		return -1;
	}

	/**
	 * Grows the table to the next prime at least twice the capacity and reinserts
	 * every entry.
	 */
	private void rehash() {
		int newCapacity = capacity;
		for (int prime : PRIMES) {
			if (prime >= 2 * capacity) {
				newCapacity = prime;
				break;
			}
		}
		if (newCapacity == capacity)
			return;

		List<MapEntry<K, V>> saved = entries();
		capacity = newCapacity;
		table = makeEmptyTable(capacity);
		size = 0;
		for (MapEntry<K, V> entry : saved)
			put(entry.getKey(), entry.getValue());
	}
}
