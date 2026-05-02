package todolist;

/**
 * A custom queue implementation using MyArrayList as its backbone.
 * Follows FIFO (first in, first out) behavior.
 * Elements are added to the back (end of list) and removed from the front (index 0).
 * Used by TaskManager to manage today's recurring tasks.
 */
public class MyQueue<T extends Comparable<T>> {
	private MyArrayList<T> list;
	
	/** Constructs an empty queue. */
	public MyQueue() {
		list = new MyArrayList<T>();	//using our ArrayList as the structure for Queue
	}

//CONCRETE METHODS

	/**
	 * Adds an element to the back of the queue.
	 * @param element the element to add
	 */
	public void add(T element) {	//we push to the back of ArrayList, 
		list.add(element);
	}
	
	/**
	 * Removes and returns the element at the front of the queue.
	 * @return the front element
	 */
	public T remove() {
		T oldObject = list.remove(0);	//Queue is FIFO, so we remove from the front of our ArrayList
		return oldObject;
	}
	
	/**
	 * Returns the element at the front of the queue without removing it.
	 * Returns null if the queue is empty.
	 * @return the front element, or null if empty
	 */
	public T peek() {
		if(list.isEmpty()) {
			return null;
		}
		T currentObject = list.get(0);	//We grab the first index of our ArrayList to peek the front of our queue
		return currentObject;
	}
	
	/** Removes all elements from the queue. */
	public void clearQ() {			//Since our remove method removes from the front, we don't need an index counter.
		while(!list.isEmpty()) {	//Instead we check if the queue is empty and keep removing from index 0
			list.remove(0);
		}
	}
	
	/** Returns the number of elements in the queue. */
	public int size() {				//Since we haven't implemented Iterable, we need size() and getItem() to manually
									//iterate through the queue
		int size = list.size();
		return size;
	}
	
	/**
	 * Returns the element at the given index without removing it.
	 * Used to iterate through the queue for display purposes.
	 * @param index the index to retrieve
	 * @return the element at that index
	 */
	public T getItem(int index) {
		return list.get(index);
	} 
}
