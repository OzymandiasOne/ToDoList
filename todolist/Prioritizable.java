package todolist;

/**
 * Interface for tasks that have a priority level.
 * Implemented by PriorityTask.
 * getPriority() and setPriority() are satisfied by inherited methods from Task.
 */
public interface Prioritizable {
	/** Sets the priority level of the task. */
	public void setPriority(int priority);
	/** Returns the priority level of the task. */
	public int getPriority();
}
