package commandlogbook;

import java.util.List;

// DAO interface for command operations
interface CommandDAO {

    void addCommand(CommandDTO cmd);

    List<CommandDTO> getAllCommands();

    List<CommandDTO> getCommandsByCategory(String category);

    void deleteCommand(int id);
}
