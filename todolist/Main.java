package todolist;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Entry point for the To-Do List System.
 * Provides a menu driven command line interface for managing tasks.
 * All user input is collected here and passed to TaskManager for processing.
 */
public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		TaskManager manager = new TaskManager();
		int choice = -1;
		int index = 0;
		
		String title; 
		String taskType = null;
		String description;
		boolean completed = false;
		LocalDate dueDate; 
		int priority = 0;
		String recurrencePattern = null;
		
		while(true) {
//Print Menu Options
			System.out.println("--------------------------------------------\n"		
					+ "  TO-D0 LIST SYSTEM\n"
					+ "Greetings Human. You've decided to do some work. "
					+ "Hurray. \nMy name is D0nut. Cute, I know. "
					+ "I've been asked to run this program.\n"
					+ "I have a brain the size of a planet and "
					+ "they ask me to manage your tasks. I digress. \n"
					+ "Below are your options...\n"
			
					+ "--------------------------------------------\n"
					+ "1. Add Task\n"
					+ "2. View All Tasks\n"
					+ "3. Complete Task\n"
					+ "4. Remove Task\n"
					+ "5. Undo Last Action\n"
					+ "6. Load Today's Tasks\n"
					+ "7. View Task Queue\n"
					+ "8. Process Next Task\n"
					+ "9. Filter Tasks\n"
					+ "10. Exit\n"
					+ "--------------------------------------------\n"
					+ "Enter your choice, Human. And please, just enter "
					+ "the number. I beg you.\n");
			
			try {							//Originally just had "int choice = scanner.nextInt();" but I feared my flavor text would encourage the user to break the rules.
			    choice = scanner.nextInt();				//get user input
			} 
			catch (InputMismatchException e) {
			    System.out.println("Sigh... Was that really necessary of you? \n"
			    		+ "Please, just enter a number.\n");
			    scanner.nextLine(); 		//Apparently scanner.nextInt() leaves a newline after you run it and we need to flush it like so
			}					
			
//Call TaskManager methods
			switch (choice) {
			
			//1.Add Task
			case 1:
				//Get task name
				System.out.println("Create a task:\nPlease provide the following information.");
				
				System.out.println("   Name your task:");
				title = scanner.nextLine();
				
				//get task type
				taskType = taskTypeScript(scanner);
				
				//get task description
				System.out.println("Please describe your task:\n");
				description = scanner.nextLine();
				
				//get task dueDate
				dueDate = getDueDate(scanner);

				//get task priority level
				System.out.println("Rate the priority of this task as a whole number on a scale of 1 and 10.\n"
						+ "1 being \"Frankly, I could forgot about this forever and I wouldn't notice\" and "
						+ "10 being \"God help me. I may never recover from this.\"");
				priority = taskPriority(scanner);
				
				//get task recurrencePattern
				if(taskType.equalsIgnoreCase("Recurring Task")) {
					System.out.println("Tell me how often the task is recurring. Ex: \"Daily\", \"Weekly\", \"Yearly\"");
					recurrencePattern = scanner.nextLine();	
				}
				
				//generate the task and add to TaskManager
				manager.addTask(createTask(taskType, title, description, completed, dueDate, priority, recurrencePattern)); 
					break;
					
			//2.View All Tasks
			case 2:
				manager.displayAll();
				break;
				
			//3.Complete Task
			case 3:		
				manager.displayAll();
				System.out.println("Enter the number of the task you want to mark complete.");
				index = getIndex(scanner);			
				manager.markComplete(index);
				break;
				
			//4.Remove Task
			case 4:
				manager.displayAll();
				System.out.println("Enter the number of the task you want to remove.");
				index = getIndex(scanner);
				manager.removeTask(index);
				break;
				
			//5.Undo Last Action
			case 5:
				manager.undo();
				break;
				
			//6.Load Today's Tasks	
			case 6:
				manager.loadTodaysTasks();
				break;
				
			//7.View Task Queue	
			case 7:
				manager.viewQueue();
				break;
		
			//8.Process Next Task
			case 8:						
				System.out.println("Would you like to process the next task? Enter \"Y\" or \"N\"");
				manager.processNextTask(getYesNo(scanner));
				break;
				
			//9.Filter Tasks	
			case 9:
				choice = -1;
				System.out.println("--------------------------------------------\n"
						+ "Filter Tasks By:\n"
						+ "1. Completion Status\n"
						+ "2. Task Type\n"
						+ "3. Priority Level\n"
						+ "--------------------------------------------\n"
						+ "Enter your choice, Human.\n");
	
				choice = getIndex(scanner);
				
				switch (choice) {
				case 1:
				    System.out.println("Show completed tasks? Enter \"Y\" or \"N\"");
				    manager.filterByStatus(getYesNo(scanner));
				    break;
				case 2:
				    System.out.println("Enter task type to filter by:");
				    manager.filterByType(taskTypeScript(scanner));
				    break;
				case 3:
				    System.out.println("Enter priority level to filter by (1-10):");
				    manager.filterByPriority(taskPriority(scanner));
				    break;
				default:
				    System.out.println("Invalid choice.");
				    break;
				}
				break;
				
			//10.Exit	
			case 10:
				System.out.println("Terribly sad to see you go. Tragic really. I'm on pins and needles for you to come back. Goodbye Human.");
				System.exit(0);
				break;
				
			//Fallback
			default:
				System.out.println("Press Enter to restart...");
			    break;		
			}

		scanner.nextLine(); 						
			
		}
	}

	/**
	 * Prompts the user to choose a task type.
	 * Recurses until a valid type is entered.
	 * @param scnr the shared Scanner
	 * @return the task type string chosen by the user
	 */
	private static String taskTypeScript(Scanner scnr) {
	    String taskType;
	    System.out.println("Choose which type of task are you creating?\n"
	            + "   Simple Task\n"
	            + "   Priority Task\n"
	            + "   Recurring Task");
	    taskType = scnr.nextLine();
	    if(taskType.equalsIgnoreCase("Simple Task") || taskType.equalsIgnoreCase("Priority Task") || taskType.equalsIgnoreCase("Recurring Task")) {
	        return taskType;
	    }
	    else {
	        System.out.println("Well, " + taskType + " is not really an option, is it? Try again.");
	        return taskTypeScript(scnr); // without "return" here, the result gets thrown away
	    }
	}

	/**
	 * Prompts the user to enter a due date in YYYY-MM-DD format.
	 * Recurses until a valid date is entered.
	 * @param scnr the shared Scanner
	 * @return a valid LocalDate parsed from user input
	 */	
	private static LocalDate getDueDate(Scanner scnr) {
		LocalDate dueDate = null;
		System.out.println("When is this task due? Please enter your date in the following format: YYYY-MM-DD\n");
		try {
		    dueDate = LocalDate.parse(scnr.nextLine());
		} catch (DateTimeParseException e) {
		    System.out.println("I suppose expecting a Human to understand four digits, "
		    		+ "a dash, two digits, another dash, and two more digits was always going to be ambitious. \n"
		    		+ "Take your time. I'll wait. I've waited longer for less.");
		    return getDueDate(scnr);
		}
		return dueDate;
	}
	
	/**
	 * Prompts the user to enter a priority level from 1 to 10.
	 * Recurses on invalid input. Accepts out of range values with a warning.
	 * @param scnr the shared Scanner
	 * @return the priority integer entered by the user
	 */
	private static int taskPriority(Scanner scnr) {
		int priority = 0;
		try {													
			priority = scnr.nextInt();
			scnr.nextLine();
		} catch (InputMismatchException e) {
			System.out.println("If you have trouble typing a single digit, you may want to see a doctor."
					+ "Please, try again. Give the priority number for your task.\n");
			return taskPriority(scnr);
		}
		if(priority <= 0 || priority > 10) {
			System.out.println("You've bested me.\n "
					+ "And you will live with the consequences of your actions.\n" + "Setting priority level to " + priority);
		}
		return priority;		
	}
	
	/**
	 * Prompts the user to enter an integer index.
	 * Recurses on invalid input.
	 * @param scnr the shared Scanner
	 * @return the integer entered by the user
	 */
	private static int getIndex(Scanner scnr) {
	    int index = -1;
	    try {
	        index = scnr.nextInt();
	        scnr.nextLine();
	    } catch (InputMismatchException e) {
	        System.out.println("Please enter a valid number.");
	        scnr.nextLine();
	        return getIndex(scnr);
	    }
	    return index;
	}
	
	/**
	 * Prompts the user to enter Y or N.
	 * Recurses until a valid response is entered.
	 * @param scnr the shared Scanner
	 * @return true for Y, false for N
	 */
	private static boolean getYesNo(Scanner scnr) {
	    String answer = scnr.nextLine();
	    if(answer.equalsIgnoreCase("Y")) {
	        return true;
	    } else if(answer.equalsIgnoreCase("N")) {
	        return false;
	    } else {
	        System.out.println("I suppose it would be difficult using fingers to type a Y or N. Try again. Carefully.");
	        return getYesNo(scnr);
	    }
	}
	
	/**
	 * Creates and returns the appropriate Task subclass based on the given task type.
	 * Falls back to SimpleTask if the type does not match any known type.
	 * @param taskType the type of task to create
	 * @param title the task title
	 * @param description the task description
	 * @param completed whether the task is already complete
	 * @param dueDate the due date of the task
	 * @param priority the priority level
	 * @param recurrencePattern the recurrence pattern, only used for RecurringTask
	 * @return the created Task object
	 */
	private static Task createTask(String taskType, String title, String description, boolean completed, LocalDate dueDate, int priority, String recurrencePattern) {		
		if(taskType.equalsIgnoreCase("Simple Task")) {
			SimpleTask task = new SimpleTask(title, description, completed, dueDate, priority);
			return task;
		}
		
		if(taskType.equalsIgnoreCase("Priority Task")) {
			PriorityTask task = new PriorityTask(title, description, completed, dueDate, priority);
			return task;
		}
		
		if(taskType.equalsIgnoreCase("Recurring Task")){
			RecurringTask task = new RecurringTask(title, description, completed, dueDate, priority, recurrencePattern);
			return task;
		}
		
		return new SimpleTask(title, description, completed, dueDate, priority);
	}

}
