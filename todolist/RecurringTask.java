package todolist;

import java.time.LocalDate;

/**
 * A task that repeats on a set schedule.
 * Extends Task and implements Recurring.
 * Adds a recurrencePattern field to describe how often the task repeats.
 * RecurringTask objects are loaded into the queue when the user selects "Load Today's Tasks".
 */
public class RecurringTask extends Task implements Recurring{
	
	String recurrencePattern;
	
	/**
	 * Constructs a RecurringTask.
	 * @param title the name of the task
	 * @param description a brief description of the task
	 * @param completed whether the task is already complete
	 * @param dueDate the date the task is due
	 * @param priority importance level from 1 to 10
	 * @param recurrencePattern how often the task repeats, ex: "Daily", "Weekly"
	 */
	public RecurringTask(String title, String description, boolean completed, LocalDate dueDate, int priority, String recurrencePattern) {
		super(title, description, completed, dueDate, priority);
		
		this.recurrencePattern = recurrencePattern;
	}

	/** Sets how often this task recurs. */
	@Override
	public void setRecurrencePattern(String pattern) {
		recurrencePattern = pattern;	
	}

	/** Returns the recurrence pattern of this task. */
	@Override
	public String getRecurrencePattern() {	
		return recurrencePattern;
	}

	/** Returns "Recurring Task". */
	@Override
	public String getTaskType() {
		return "Recurring Task";
	}

	/** Returns the task description. */
	@Override
	public String getDetails() {
		return getDescription();
	}

}
