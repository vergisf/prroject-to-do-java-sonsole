import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ManagerTask {
    private final List<Task> tasks = new ArrayList<>();

    public void add(String description) {
        tasks.add(new Task(description));
    }

    public List<Task> listTask() {
        return tasks;
    }

    public List<Task> listTasksFinished() {
        return tasks.stream()
                .filter(Task::isFinished)
                .collect(Collectors.toList());
    }

    public List<Task> listTasksPendents() {
        return tasks.stream()
                .filter(t -> !t.isFinished())
                .collect(Collectors.toList());
    }

    public void completedTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).isFinisheTask(true);
        }
    }

    public void undoneTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).isFinisheTask(false);
        }
    }
}