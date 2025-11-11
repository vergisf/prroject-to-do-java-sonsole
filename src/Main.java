import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static List<Task> tasks = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int option;

        do {
            System.out.println("\n==== To-Do Java ====");
            System.out.println("1. Adicionar tarefa");
            System.out.println("2. Listar tarefas");
            System.out.println("3. Concluir tarefa");
            System.out.println("4. Voltar tarefa");
            System.out.println("5. Remover tarefa");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1 -> addTask(scanner);
                case 2 -> listTasks();
                case 3 -> finisheTask(scanner);
                case 4 -> unfinishedTask(scanner);
                case 5 -> removeTask(scanner);
                case 0 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid Option.");
            }

        } while (option != 0);
    }

    private static void addTask(Scanner scanner) {
        System.out.print("Description: ");
        String desc = scanner.nextLine();
        LocalDateTime date = LocalDateTime.now();
        tasks.add(new Task(desc, date));
        System.out.println("Task added!");
    }

    private static void listTasks() {
        System.out.println("\nTask:");
        if (tasks.isEmpty()) {
            System.out.println("Not found task.");
        } else {
            for (int i = 0; i < tasks.size(); i++) {
                Task task = tasks.get(i);
                System.out.println(i + " - " + task);
            }
        }
    }

    private static void finisheTask(Scanner scanner) {
        listTasks();
        System.out.print("Número da tarefa a concluir: ");
        int index = scanner.nextInt();
        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).isFinisheTask(true);
            System.out.println("Tarefa concluída!");
        } else {
            System.out.println("Índice inválido.");
        }
    }

    private static void removeTask(Scanner scanner) {
        listTasks();
        System.out.print("Número da tarefa a remover: ");
        int index = scanner.nextInt();
        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
            System.out.println("Tarefa removida!");
        } else {
            System.out.println("Índice inválido.");
        }
    }

    private static void unfinishedTask(Scanner scanner) {
        listTasks();
        System.out.println("Número da tarefa para desmarcar conclusão: ");
        int index = scanner.nextInt();
        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).isFinisheTask(false);
            System.out.println("Tarefa desmarcada!");
        } else {
            System.out.println("Índice inválido.");
        }
    }
}