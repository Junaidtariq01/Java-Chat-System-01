package database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MessageDAO {

    public static void saveMessage(
            String sender,
            String room,
            String message){

        String sql =
                "INSERT INTO messages(sender, room_name, message) VALUES(?,?,?)";

        try(
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ){

            ps.setString(1,sender);
            ps.setString(2,room);
            ps.setString(3,message);

            ps.executeUpdate();

        }catch(Exception e){

            e.printStackTrace();
        }
    }

    public static List<String> getRoomMessages(
            String room){

        List<String> messages =
                new ArrayList<>();

        String sql =
                "SELECT sender,message,sent_at " +
                "FROM messages " +
                "WHERE room_name=? " +
                "ORDER BY sent_at";

        try(
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ){

            ps.setString(1,room);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()){

                String sender =
                        rs.getString("sender");

                String message =
                        rs.getString("message");

                messages.add(
                        sender
                                + ": "
                                + message);
            }

        }catch(Exception e){

            e.printStackTrace();
        }

        return messages;
    }
}