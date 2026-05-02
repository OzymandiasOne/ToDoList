README - To-Do List System
COS 161 - Algorithms in Programming
Spring 2026


OVERVIEW
--------------------------------------------

This is a command-line To-Do List application written in Java. The program lets users create, manage, and organize tasks from a terminal menu.
--------------------------------------------
HOW TO RUN
--------------------------------------------

Compile and run Main.java from the todolist package. All files must be in the same package folder named "todolist". Run Main as the entry point.


FEATURES
--------------------------------------------

Add Task
-Users can create three types of tasks: Simple Task, Priority Task, and Recurring Task. The program collects a title, task type, description, due date, priority level (1-10), and for recurring tasks, a recurrence pattern such as "Daily" or "Weekly".

View All Tasks
-Displays all tasks currently in the list with their index numbers, due dates, and completion status.

Complete Task
-Displays the task list and prompts the user to enter an index. Marks that task as complete.

Remove Task
-Displays the task list and prompts the user to enter an index. Removes that task from the list.

Undo Last Action
-Reverses the most recent add, remove, or mark complete action. Uses a stack to track actions in LIFO order.

Load Today's Tasks
-Clears the task queue and reloads it with all Recurring Tasks from the main list.

View Task Queue
-Displays all tasks currently in the queue in order.

Process Next Task
-Removes the task at the front of the queue. Optionally marks it as complete before removing. The task remains in the main task list since the queue and list share object references, not copies.

Filter Tasks
-Provides a sub-menu to filter the task list by completion status, task type, or priority level.

Exit
-Exits the program.


INPUT VALIDATION
--------------------------------------------

	-The program handles invalid input without crashing. If the user enters a string instead of a number, an InputMismatchException is caught and the user is prompted to try again. Invalid dates, out-of-range priority values, and unrecognized task types are all handled similarly using recursive helper methods that repeat until valid input is received.


DATA STRUCTURES
--------------------------------------------

	-MyArrayList is a custom dynamic array. It starts with a capacity of 10 and doubles in size when full. It supports add, remove by index, remove by value, get, set, contains, size, isEmpty, and iteration via a nested iterator class.

	-MyStack is built on top of MyArrayList and follows LIFO behavior. It is used to record task actions for the undo system. Each entry stores the action type and the task it was performed on.

	-MyQueue is also built on top of MyArrayList and follows FIFO behavior. It is used to manage the daily recurring task queue. Elements are added to the back and removed from the front.


CLASS STRUCTURE
--------------------------------------------

	-Task is an abstract class that all task types extend. It holds the common fields title, description, completed, dueDate, and priority, along with getters, setters, 	markComplete, toString, and compareTo. It also declares two abstract methods that subclasses must implement: getTaskType and getDetails.

	-SimpleTask extends Task with no additional fields.

	-PriorityTask extends Task and implements the Prioritizable interface. The interface methods getPriority and setPriority are satisfied by the inherited methods from 	Task.

	-RecurringTask extends Task and implements the Recurring interface. It adds a recurrencePattern field and its corresponding getter and setter.

	-TaskManager holds the task list, stack, and queue. It is the central class that all menu actions route through. Main collects user input and passes it to TaskManager methods.


DESIGN DECISIONS
--------------------------------------------

	-Task implements Comparable so that it can be used as the type parameter for MyArrayList, MyStack, and MyQueue, which all require T extends Comparable. The compareTo method compares tasks by priority level.

	-The undo stack stores a private nested class called StackData, which holds the action string and the task it was performed on. This gives the undo method enough information to reverse any of the three tracked actions.

	-The queue and the main task list store references to the same Task objects, not copies. This means updating a task in the list automatically reflects in the queue.

	-All user input is collected in Main and passed to TaskManager. TaskManager methods do not use Scanner directly.

	-"Load Today's Tasks" loads all Recurring Tasks regardless of their recurrence pattern or due date. This was a deliberate simplification given the scope of the project.
