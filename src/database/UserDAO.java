package database;

import java.sql.*;

public class UserDAO {

    public boolean registerUser(
            String username,
            String password) {

        String sql =
                "INSERT INTO users(username,password_hash) VALUES(?,?)";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(1, username);

            ps.setString(
                    2,
                    PasswordUtil.hashPassword(password)
            );

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            return false;
        }
    }

    public boolean loginUser(
            String username,
            String password) {

        String sql =
                "SELECT * FROM users WHERE username=?";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String storedHash =
                        rs.getString(
                                "password_hash");

                String enteredHash =
                        PasswordUtil.hashPassword(
                                password);

                return storedHash.equals(
                        enteredHash);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return false;
    }
}