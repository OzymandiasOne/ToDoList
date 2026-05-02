package todolist;

/**
 * Manages all tasks in the to-do list system.
 * Stores tasks in a custom ArrayList, tracks actions with a stack for undo support,
 * and manages a queue of recurring tasks for daily processing.
 */
public class TaskManager {
	private MyArrayList<Task> taskList;
	private MyStack<StackData> stack;
	private MyQueue<Task> queue;
	
	/** Constructs a TaskManager with an empty task list, stack, and queue. */
	public TaskManager() {
		taskList = new MyArrayList<Task>();
		stack = new MyStack<StackData>();
		queue = new MyQueue<Task>();
	}
	
//CONCRETE METHODS

	/**
	 * Adds a task to the task list and records the action on the undo stack.
	 * @param task the task to add
	 */
	public void addTask(Task task) {
		taskList.add(task);
		StackData stacker = new StackData("Add", task);
		stack.push(stacker);
	}
	
	/**
	 * Removes the task at the given index and records the action on the undo stack.
	 * @param index the index of the task to remove
	 */
	public void removeTask(int index) {
		Task task = taskList.remove(index);
		StackData stacker = new StackData("Remove", task);
		stack.push(stacker);
	}
	
	/**
	 * Marks the task at the given index as complete and records the action on the undo stack.
	 * @param index the index of the task to complete
	 */
	public void markComplete(int index) {
		Task task = taskList.get(index);
		task.markComplete();
		StackData stacker = new StackData("Marked Complete", task);
		stack.push(stacker);
	}
	
	/** Prints all tasks in the list with their index numbers. */
	public void displayAll() {
		int i = 0;
		while(i < taskList.size()) {
			System.out.println(i + ". " + taskList.get(i).toString());
			i++;
		}
	}
	
	/**
	 * Reverses the most recent action by popping it off the stack.
	 * Supports undoing Add, Remove, and Marked Complete actions.
	 * Prints a message if there is nothing to undo.
	 */
	public void undo() {
		if(stack.peek() == null) {					//Checks if the stack is empty
			System.out.println("Nothing to undo");
			return;
		}
		
		StackData stacker = stack.pop();
		String action = stacker.getAction();
		
		if(action.equals("Add")) {					//remove from tasklist		
			taskList.remove(taskList.size()-1);
			System.out.println("Add undone");
		}
		if(action.equals("Remove")) {
			taskList.add(stacker.getTask());		//add back to tasklist
			System.out.println("Remove undone");
		}
		if(action.equals("Marked Complete")) {		//set task to incomplete
			stacker.getTask().setCompleted(false);
			System.out.println("Marked \"Incomplete\"");
		}
	}
	
	/**
	 * Filters and displays tasks by completion status.
	 * @param completed true to show completed tasks, false to show incomplete
	 */
	public void filterByStatus(boolean completed) {	//boolean completed
		for (Task task : taskList) {
			if(task.isCompleted() == completed) {
				System.out.println(task.getTitle());
				System.out.println("Completed: " + task.isCompleted());
			}
		}
	}
	
	/**
	 * Filters and displays tasks by task type.
	 * @param taskType the type to filter by, ex: "Simple Task"
	 */
	public void filterByType(String taskType) {	//getTaskType()
		for (Task task : taskList) {
			String type = task.getTaskType();
			if(type.equals(taskType)) {
				System.out.println(task.getTitle());
				System.out.println("Task Type: " + type);
			}
		}
	}
	
	/**
	 * Filters and displays tasks by priority level.
	 * @param priority the priority level to filter by
	 */
	public void filterByPriority(int priority) {	//getPriority()
		for (Task task : taskList) {
			if(task.getPriority() == priority) {
				System.out.println(task.getTitle());
				System.out.println("Priority Level: " + task.getPriority());
			}
		}
	}
	
	/**
	 * Clears the queue and reloads it with all RecurringTask objects from the task list.
	 * Called when the user selects "Load Today's Tasks".
	 */
	public void loadTodaysTasks() {
		queue.clearQ();
		for (Task task : taskList) {
			if(task.getTaskType().equals("Recurring Task")) {
				queue.add(task);
			}
		}
		System.out.println("Today's tasks loaded");
	}
	
	/** Displays all tasks currently in the queue in order. */
	public void viewQueue() {
		for(int i = 0; i < queue.size(); i++) {
			System.out.println(queue.getItem(i));
		}
	}
	
	/**
	 * Processes the next task in the queue by removing it from the front.
	 * Optionally marks it as complete before removing.
	 * The task remains in the main task list since queue and list share object references.
	 * @param userInput true to mark the task complete, false to just remove it from the queue
	 */
	public void processNextTask(boolean userInput) {	
		//System.out.println("Would you like to mark task as complete before removing? Enter: \"Y\" or \"N\""); //Moving to main
		Task task = queue.peek();
		
		if(task == null) {
			System.out.println("No tasks to process.");
			return;
		}
		
		if(userInput == true){		//I just rediscovered I can write this simply as "if(userInput)", but instead of going back and fixing
									//every instance of this, I'm just going to leave it and remember that for future projects.
			task.setCompleted(true);
			System.out.println(task.toString() + " completed!");
		}
		queue.remove();
		System.out.println(task.toString() + "removed");
	}
	
//PRIVATE CLASS

	/**
	 * Private nested class used to record actions on the undo stack.
	 * Stores the action type and the task it was performed on.
	 * Implements Comparable to satisfy the MyStack type constraint.
	 */
	private class StackData implements Comparable<StackData> {
		private String action;
		private Task task;
		
		/**
		 * Constructs a StackData record.
		 * @param currentAction the action performed, ex: "Add", "Remove", "Marked Complete"
		 * @param currentTask the task the action was performed on
		 */
		private StackData(String currentAction, Task currentTask) {
			setAction(currentAction);
			setTask(currentTask);
		}

		/** Returns the action string. */
		public String getAction() {
			return action;
		}

		/** Sets the action string. */
		public void setAction(String action) {
			this.action = action;
		}

		/** Returns the task associated with this record. */
		public Task getTask() {
			return task;
		}

		/** Sets the task associated with this record. */
		public void setTask(Task task) {
			this.task = task;
		}

		/**
		 * Compares two StackData objects by the priority of their tasks.
		 * Required to satisfy the Comparable contract for MyStack.
		 */
		@Override
		public int compareTo(StackData stacker) {
			int stackWeight = this.task.getPriority() - stacker.task.getPriority();
			return stackWeight;
		}
	
	}	
}
