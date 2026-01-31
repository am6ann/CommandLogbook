package commandlogbook;

// Command Data Transfer Object
class CommandDTO {

    int id;                 // command ID
    String commandText;     // actual command
    String description;     // what it does
    String category;        // git / linux / docker etc.

    CommandDTO(int id, String commandText, String description, String category) {
        this.id = id;
        this.commandText = commandText;
        this.description = description;
        this.category = category;
    }
}
