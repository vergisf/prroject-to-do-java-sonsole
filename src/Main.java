import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ManagerTask managerTask = new ManagerTask();
        int option;

        do {
            System.out.println("\n==== To-Do Java ====");
            System.out.println("1. Adicionar");
            System.out.println("2. Listar todas");
            System.out.println("3. Listar concluídas");
            System.out.println("4. Listas pendentes");
            System.out.println("5. Concluir tarefa");
            System.out.println("6. Remover tarrefa");
            System.out.println("0. Sair");
            System.out.println("Escolha:");

            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1 -> {
                    System.out.println("Descrição: ");
                    managerTask.add(scanner.nextLine());
                }
                case 2 -> managerTask.listTask().forEach(System.out::println);
                case 3 -> managerTask.listTasksFinished().forEach(System.out::println);
                case 4 -> managerTask.listTasksPendents().forEach(System.out::println);
                case 5 -> {
                    System.out.println("Número da tarefa: ");
                    managerTask.completedTask(scanner.nextInt());
                }
                case 6 -> {
                    System.out.println("Número da tarefa: ");
                    managerTask.undoneTask(scanner.nextInt());
                }
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida.");
            }

        } while (option != 0);
    }
}