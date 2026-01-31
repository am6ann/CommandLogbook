package commandlogbook;

import java.sql.*;
import java.util.*;

class CommandDAOImpl implements CommandDAO {

    public void addCommand(CommandDTO cmd) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO commands(command_text,description,category) VALUES (?,?,?)",
                Statement.RETURN_GENERATED_KEYS
            );

            ps.setString(1, cmd.commandText);
            ps.setString(2, cmd.description);
            ps.setString(3, cmd.category);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                System.out.println(
                    "✅ Command saved at ID: " + rs.getInt(1)
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<CommandDTO> getAllCommands() {
        List<CommandDTO> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            ResultSet rs =
                con.createStatement().executeQuery("SELECT * FROM commands");

            while (rs.next()) {
                list.add(new CommandDTO(
                    rs.getInt("id"),
                    rs.getString("command_text"),
                    rs.getString("description"),
                    rs.getString("category")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<CommandDTO> getCommandsByCategory(String category) {
        List<CommandDTO> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                con.prepareStatement("SELECT * FROM commands WHERE category=?");
            ps.setString(1, category);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new CommandDTO(
                    rs.getInt("id"),
                    rs.getString("command_text"),
                    rs.getString("description"),
                    rs.getString("category")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void deleteCommand(int id) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                con.prepareStatement("DELETE FROM commands WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("🗑️ Command deleted.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
