package commandlogbook;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CommandService service = new CommandService();

        while (true) {
            System.out.println("\n🖥️ COMMAND LOGBOOK 🖥️");
            System.out.println("1. Add Command");
            System.out.println("2. View All Commands");
            System.out.println("3. View Commands by Category");
            System.out.println("4. Delete Command");
            System.out.println("5. Exit");

            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> service.addCommand(sc);
                case 2 -> service.showAllCommands();
                case 3 -> service.showByCategory(sc);
                case 4 -> service.deleteCommand(sc);
                case 5 -> {
                    System.out.println(
                        "\n✨ Keep learning. See you soon."
                    );
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}