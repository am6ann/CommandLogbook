package commandlogbook;

import java.util.Scanner;

class CommandService {

    CommandDAO dao = new CommandDAOImpl();

    void addCommand(Scanner sc) {
        System.out.print("Command: ");
        String cmd = sc.nextLine();

        System.out.print("Description: ");
        String desc = sc.nextLine();

        System.out.print("Category (git/linux/docker/etc): ");
        String cat = sc.nextLine();

        dao.addCommand(new CommandDTO(0, cmd, desc, cat));
    }

    void showAllCommands() {
        System.out.println("\n📘 COMMAND LOGBOOK 📘");
        for (CommandDTO c : dao.getAllCommands()) {
            System.out.println(
                c.id + ". " + c.commandText +
                "\n   → " + c.description +
                " [" + c.category + "]"
            );
        }
    }

    void showByCategory(Scanner sc) {
        System.out.print("Enter category: ");
        String cat = sc.nextLine();

        for (CommandDTO c : dao.getCommandsByCategory(cat)) {
            System.out.println(
                c.commandText + " → " + c.description
            );
        }
    }

    void deleteCommand(Scanner sc) {
        System.out.print("Enter command ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();
        dao.deleteCommand(id);
    }
}
