package task_manager;

public class Task {

	private int id;
	private String title;
	private String description;
	private boolean completed;

	public Task(int id, String title, String description){
		this.id = id;
		this.title = title;
		this.description = description;
		this.completed = false;
	}

	public int getId() {
		
		return id;
	}
	
	public String getTitle() {
		
		return title;
	}
	
	public String getDescription() {
		
		return description;
	}
	
	public boolean isCompleted() {
		
		return completed;
	}
	
	public void markCompleted() {
		
		this.completed = true;
	}
	
	@Override
	public String toString() {
		String status = completed ? "(x)" : "( )";
		return "[" + id + "] " + status + " " + title + " - " + description;
	}
	
}
