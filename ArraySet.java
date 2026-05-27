package assign03;

import java.util.Collection;
import java.util.Comparator;

public class ArraySet<E> implements Set<E>{
	
	E[] backingArray;
	int length;
	int size;
	
	public ArraySet() {
		this.length = 8;
		backingArray = (E[]) new Object[length];
		this.size = 0;
	}

	public ArraySet(Comparator<? super E> cmp) {
		
	}


	@Override
	public void add(E item) {
		if (backingArray.length == size) {
			this.length *= 2;
			E[] tempArray = (E[]) new Object[length];
			for (int i = 0; i < backingArray.length; i++) {
				tempArray[i] = backingArray[i];
			}
			backingArray = tempArray;
		}
		
		backingArray[size] = item;
		size += 1;
	}

	@Override
	public E remove(E item) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean contains(E item) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean containsAll(Collection<? extends E> items) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Object[] toArray() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int size() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public boolean isEmpty() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void clear() {
		// TODO Auto-generated method stub
		
	}

}
