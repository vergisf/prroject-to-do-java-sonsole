import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ManakgerTaskTest {

    @Test
    void funcAddTask() {
        ManagerTask manager = new ManagerTask();
        manager.add("Teste 1");
        assertEquals(1, manager.listTask().size());
    }

    @Test
    void funcFinishedTask() {
        ManagerTask manager = new ManagerTask();
        manager.add("Teste 1");
        manager.completedTask(0);
        assertTrue(manager.listTask().get(0).isFinished());
    }
}
