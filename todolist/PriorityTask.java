package todolist;

import java.time.LocalDate;

/**
 * A task with an emphasis on priority level.
 * Extends Task and implements Prioritizable.
 * getPriority() and setPriority() are inherited from Task and satisfy the Prioritizable contract.
 */
public class PriorityTask extends Task implements Prioritizable{

	/**
	 * Constructs a PriorityTask.
	 * @param title the name of the task
	 * @param description a brief description of the task
	 * @param completed whether the task is already complete
	 * @param dueDate the date the task is due
	 * @param priority importance level from 1 to 10
	 */
	public PriorityTask(String title, String description, boolean completed, LocalDate dueDate, int priority) {
		super(title, description, completed, dueDate, priority);
		
	}

	/** Returns "Priority Task". */
	@Override
	public String getTaskType() {
		return "Priority Task";
	}

	/** Returns the task description. */
	@Override
	public String getDetails() {
		return getDescription();
	}

}
