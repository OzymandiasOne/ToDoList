package todolist;

import java.time.LocalDate;

/**
 * A basic task with no additional fields.
 * Extends Task and provides implementations for getTaskType() and getDetails().
 */
public class SimpleTask extends Task{
	
	/**
	 * Constructs a SimpleTask.
	 * @param title the name of the task
	 * @param description a brief description of the task
	 * @param completed whether the task is already complete
	 * @param dueDate the date the task is due
	 * @param priority importance level from 1 to 10
	 */
	public SimpleTask(String title, String description, boolean completed, LocalDate dueDate, int priority) {
		super(title, description, completed, dueDate, priority);
		
	}

	/** Returns "Simple Task". */
	@Override
	public String getTaskType() {		
		return "Simple Task";
	}

	/** Returns the task description. */
	@Override
	public String getDetails() {	
		return getDescription();
	}

}
