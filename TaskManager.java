package task_manager;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {

	private List<Task> tasks = new ArrayList<>();
	private int nextId = 1;
	
	public Task addTask(String title, String description) {
	    Task task = new Task(nextId, title, description);
	    tasks.add(task);
	    nextId++;
	    return task;
	}
	
	 public boolean deleteTask(int id) {
	        // removeIf is a List method (Java 8+)
	        return tasks.removeIf(t -> t.getId() == id);
	}
	 
	 public boolean markTaskCompleted(int id) {
	        for (Task task : tasks) {
	            if (task.getId() == id) {
	                task.markCompleted();
	                return true;
	            }
	        }
	        return false;
	    }
	 public List<Task> getAllTasks() {
	        return new ArrayList<>(tasks); // return a copy
	    }

	    // Get only completed tasks
	    public List<Task> getCompletedTasks() {
	        List<Task> completedTasks = new ArrayList<>();
	        for (Task task : tasks) {
	            if (task.isCompleted()) {
	                completedTasks.add(task);
	            }
	        }
	        return completedTasks;
	    }

	    // Search tasks by keyword in title or description (case-insensitive)
	    public List<Task> searchTasks(String keyword) {
	        List<Task> results = new ArrayList<>();
	        if (keyword == null || keyword.isEmpty()) {
	            return results;
	        }
	        keyword = keyword.toLowerCase();
	        for (Task task : tasks) {
	            if (task.getTitle().toLowerCase().contains(keyword) ||
	                task.getDescription().toLowerCase().contains(keyword)) {
	                results.add(task);
	            }
	        }
	        return results;
	    }

}
