package todolist;

import java.time.LocalDate;

/**
 * Abstract base class for all task types.
 * Implements Comparable so tasks can be stored in MyArrayList, MyStack, and MyQueue,
 * which require their type parameter to extend Comparable.
 * Subclasses must implement getTaskType() and getDetails().
 */
public abstract class Task implements Comparable<Task> {
	private String title;
	private String description;
	private boolean completed = false;
	private LocalDate dueDate;
	private int priority;
	
	/**
	 * Constructs a Task with all required fields.
	 * @param title the name of the task
	 * @param description a brief description of the task
	 * @param completed whether the task is already complete
	 * @param dueDate the date the task is due
	 * @param priority importance level from 1 to 10
	 */
	public Task (String title, String description, boolean completed, LocalDate dueDate, int priority) {
		this.title = title; 
		this.description = description;
		this.completed = completed;
		this.dueDate = dueDate;
		this.priority = priority;
	}

//CONCRETE METHODS

	/** Marks this task as complete. */
	public void markComplete() {
		setCompleted(true);
	}
	
	/** Returns a readable summary of the task. */
	@Override
	public String toString() {
		return "Title: " + title + "\nDue: " + dueDate + "\nCompleted: " + completed;
	}
	
	/**Defines the ordering between two Task objects.
	 * 
	 * Originally my Task class didn't implements Comparable<Task>, but I had to add it when I wrote TaskManager 
	 * (because Task wasn't comparable and that was a restriction we placed in MyArrayList, MyStack, and MyQueue for declaring their type).
	 * So we just have to @Override Comparable's compareTo method with something that is somewhat satisfactory.
	 * I'm not sure if my compareTo is a good solution or not, but its enough to satisfy my interface "contract".
	 * 
	 * 
	 * Since priority is an int that means we can just subtract the two priorities to get a returnable value. 
	 * So one comes from this task and one comes from the passed in "other".
	 * For example, if this task comes before/is higher priority than the other task, we'll return a negative number.
	 * 0 will return if they're of equal priority, 
	 * and a positive number will return if the other task is higher priority than this task
	 */
	@Override
	public int compareTo(Task other) {
		return getPriority() - other.getPriority();	
	}
	
	
//ABSTRACT METHODS

	/** Returns a label identifying the type of task. */
	public abstract String getTaskType();
	
	/** Returns details specific to the task type. */
	public abstract String getDetails();
	
//GETTERS & SETTERS

	/** Returns the title of the task. */
	public String getTitle() {
		return title;
	}

	/** Returns the description of the task. */
	public String getDescription() {
		return description;
	}

	/** Returns true if the task is complete. */
	public boolean isCompleted() {
		return completed;
	}

	/** Sets the completion status of the task. */
	public void setCompleted(boolean completed) {
		this.completed = completed;
	}

	/** Returns the due date of the task. */
	public LocalDate getDueDate() {
		return dueDate;
	}

	/** Sets the due date of the task. */
	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}

	/** Returns the priority level of the task. */
	public int getPriority() {
		return priority;
	}

	/** Sets the priority level of the task. */
	public void setPriority(int priority) {
		this.priority = priority;
	}


}
