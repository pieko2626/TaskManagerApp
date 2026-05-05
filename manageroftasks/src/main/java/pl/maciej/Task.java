package pl.maciej;
import java.time.LocalDateTime;

public class Task{
    private String taskName;
    private LocalDateTime deadline;

    public Task(String taskName, LocalDateTime deadline){
        this.taskName = taskName;
        this.deadline = deadline;
    }

    public String getTaskName() {
        return this.taskName;
    }

    public LocalDateTime getDeadline(){
        return this.deadline;
    }

}
