public class Task {

    private String title;
    private boolean completed;

    public Task(String title) {
        this.title = title;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void completeTask() {
        this.completed = true;
    }

    public void displayTask() {
        System.out.println(title + " - " + (completed ? "Completed" : "Pending"));
    }
}