package todolist;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * A custom dynamic array implementation.
 * Grows automatically by doubling capacity when full.
 * T must implement Comparable so that elements can be compared if needed.
 * Implements Iterable to support enhanced for loops.
 */
public class MyArrayList<T extends Comparable<T>> implements Iterable<T> {

	private T[] elements;
	private int size = 0;
	private static final int DEFAULT_CAPACITY = 10;

	/**
	 * Constructs an empty MyArrayList with a default capacity of 10.
	 * Uses a Comparable array and casts to T[] because Java does not allow
	 * creating arrays of generic types directly.
	 */
	@SuppressWarnings("unchecked")
	MyArrayList() {
		this.elements = (T[]) new Comparable[DEFAULT_CAPACITY];
	}

	/**
	 * Adds an element to the end of the list.
	 * Doubles capacity first if the array is full.
	 * @param element the element to add
	 * @return true always
	 */
	public boolean add(T element) {
		if (size == elements.length)
			doubleCapacity();
		elements[size++] = element;
		return true;
	}

	/**
	 * Replaces the element at the given index and returns the old value.
	 * @param index the index to update
	 * @param element the new element
	 * @return the element that was previously at that index
	 */
	public T set(int index, T element) {
		checkIndex(index);
		T oldValue = elements[index];
		elements[index] = element;
		return oldValue;
	}

	/**
	 * Returns the element at the given index without removing it.
	 * @param index the index to retrieve
	 * @return the element at that index
	 */
	public T get(int index) {
		checkIndex(index);
		return elements[index];
	}
	
	/**
	 * Removes and returns the element at the given index.
	 * Shifts all elements after it one position to the left.
	 * @param index the index to remove
	 * @return the element that was removed
	 */
	public T remove(int index) {
		checkIndex(index);
		T element = elements[index];	//save the element at that index
		for (int i = index; i < size - 1; i++)
			elements[i] = elements[i + 1];
		elements[size - 1] = null;
		size--;
		return element;	 //return the saved element- btw, I had no idea that the actual ArrayList returned this when using set or remove! Neat!
	}

	/** Throws IndexOutOfBoundsException if the index is out of range. */
	private void checkIndex(int index) {
		if (index < 0 || index >= size) {
			throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
		}
	}


	/** Returns a string representation of the list in [a,b,c] format. */
	@Override
	public String toString() {
		if (size == 0)
			return "[]";
		String s = "[";
		for (int i = 0; i < size; i++) {
			s += elements[i];
			if (i < size - 1)
				s += ",";
		}
		s += "]";
		return s;
	}

	/** Returns the number of elements currently in the list. */
	public int size() {
		return size;
	}

	/** Returns true if the list contains no elements. */
	public boolean isEmpty() {
		if (size == 0)
			return true;
		return false;
	}

	/** Doubles the capacity of the internal array using Arrays.copyOf. */
	private void doubleCapacity() {
		int newSize = elements.length * 2;
		elements = Arrays.copyOf(elements, newSize);
	}

	/**
	 * Returns the index of the first occurrence of the given element, or -1 if not found.
	 * Handles null elements by using == instead of .equals() to avoid NullPointerException.
	 */
	private int indexOf(T element) {
		if (element == null) {
			for (int i = 0; i < size; i++)
				if (elements[i] == null) return i;
		} else {
			for (int i = 0; i < size; i++)
				if (element.equals(elements[i])) return i;
		}
		return -1;
	}

	/** Returns true if the list contains the given element. */
	public boolean contains(T element) {
		return indexOf(element) >= 0;
	}

	/**
	 * Removes the first occurrence of the given element by value.
	 * @param element the element to remove
	 * @return true if found and removed, false if not found
	 */
	public boolean remove(T element) {
		int index = indexOf(element);
		if (index == -1)
			return false;
		for (int i = index; i < size - 1; i++)
			elements[i] = elements[i + 1];
		elements[size - 1] = null;
		size--;
		return true;
	}

	@Override
	public Iterator<T> iterator() {
		return new MyIterator();
	}

	private class MyIterator implements Iterator<T> {
		private int cursor = 0;

		@Override
		public boolean hasNext() {
			return cursor < size;
		}

		@Override
		public T next() {
			if (!hasNext())
				throw new NoSuchElementException();
			return elements[cursor++];
		}
	}
}
