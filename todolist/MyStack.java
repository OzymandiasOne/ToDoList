package todolist;

/**
 * A custom stack implementation using MyArrayList as its backbone.
 * Follows LIFO (last in, first out) behavior.
 * The top of the stack is the last element in the internal ArrayList.
 * Used by TaskManager to support the undo system.
 */
public class MyStack<T extends Comparable<T>> {	//Comparable is an interface. Typically classes implement interfaces, 
												//but you always use "extends" when inside "<>" in a class's signature
												//If you are restricting the class type by extending and implementing inside the "<>",
												//the first is always the class, and everything that follows are interfaces
	private MyArrayList<T> list;
	
	/** Constructs an empty stack. */
	public MyStack() {
		list = new MyArrayList<T>();	//using our ArrayList as the structure for Stack
	}
	
	/**
	 * Pushes an element onto the top of the stack.
	 * @param element the element to push
	 */
	public void push(T element) {	//the "top" of the Stack is the back of the ArrayList following Stack's use of LIFO
		list.add(element);
	}
	
	/**
	 * Removes and returns the element at the top of the stack.
	 * Returns null if the stack is empty.
	 * @return the top element, or null if empty
	 */
	public T pop() {
		if(list.isEmpty()) {	//originally didn't have this until working on TaskManager. Realized pop and peek would crash
								//if they tried to check the arraylist and it was empty (size - 1 would be out of bounds)
			return null;
		}		
		T oldObject = list.remove(list.size()-1);	//Our arraylist's remove method returns the element that's removed. We use this as our "pop".
		return oldObject;
	}
	
	/**
	 * Returns the element at the top of the stack without removing it.
	 * Returns null if the stack is empty.
	 * @return the top element, or null if empty
	 */
	public T peek() {
		if(list.isEmpty()) {
			return null;
		}
		T currentObject = list.get(list.size()-1);	//We look at the "top" of the stack by returning the last index in our ArrayList
		return currentObject;
	}

}
