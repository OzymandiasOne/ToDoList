package todolist;

/**
 * Interface for tasks that repeat on a set schedule.
 * Implemented by RecurringTask.
 */
public interface Recurring {
	/** Sets how often the task recurs. Ex: "Daily", "Weekly". */
	public void setRecurrencePattern(String pattern);
	/** Returns the recurrence pattern of the task. */
	public String getRecurrencePattern();
}
