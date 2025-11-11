import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task {
    private String description;
    private boolean isFinished;
    private LocalDateTime date;

    public Task(String description, LocalDateTime date) {
        this.description = description;
        this.date = date;
    }

    public Task(Boolean isFinished) {
        this.isFinished = isFinished;
    }

    public Task(LocalDateTime date) {
        this.date = date;
    }

    public void isFinisheTask(boolean isFinished) {
        this.isFinished = isFinished;
    }

    public String getDescription() {
        return description;
    }

    public boolean isFinished() {
        return isFinished;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String formattedDateTime = date.format(formatter);
        return (isFinished ? "[X]" : "[ ]") + "Descrição: " + description + " Data Criação: " + formattedDateTime;
    }
}
