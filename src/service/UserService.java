// 20.11.2026 - Akshita Kaushik
// 22.11.2026 - Yashika Gupta


package service;

import model.User;
import model.Role;
import database.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Locale;

public class UserService {

    public UserService() {
        // Admin account already exists in the database.
    }

    public boolean register(String name, String email,
                            String phone, String address,
                            String password, String confirmPassword) {

        if (name == null || email == null || phone == null ||
                address == null || password == null ||
                confirmPassword == null) {

            System.out.println("All fields are required!");
            return false;
        }

        name = name.trim();
        email = email.trim().toLowerCase(Locale.ROOT);
        phone = phone.trim();
        address = address.trim();

        if (name.isBlank() || email.isBlank() || phone.isBlank() ||
                address.isBlank() || password.isBlank() ||
                confirmPassword.isBlank()) {

            System.out.println("All fields are required!");
            return false;
        }

        if (!email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            System.out.println("Invalid email!");
            return false;
        }

        if (!phone.matches("^\\+?[0-9]{10,15}$")) {

            System.out.println("Invalid phone number!");
            return false;
        }

        if (!password.equals(confirmPassword)) {

            System.out.println("Passwords do not match!");
            return false;
        }

        String checkQuery =
                "SELECT user_id FROM users WHERE email = ?";

        String insertQuery =
                "INSERT INTO users (name, email, phone, address, password, role) " +
                        "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement checkPs =
                     con.prepareStatement(checkQuery)) {

            checkPs.setString(1, email);

            try (ResultSet rs = checkPs.executeQuery()) {

                if (rs.next()) {
                    System.out.println("Email already registered!");
                    return false;
                }
            }

            try (PreparedStatement insertPs =
                         con.prepareStatement(
                                 insertQuery,
                                 Statement.RETURN_GENERATED_KEYS
                         )) {

                insertPs.setString(1, name);
                insertPs.setString(2, email);
                insertPs.setString(3, phone);
                insertPs.setString(4, address);
                insertPs.setString(5, password);
                insertPs.setString(6, Role.MEMBER.name());

                insertPs.executeUpdate();

                try (ResultSet keys = insertPs.getGeneratedKeys()) {

                    if (keys.next()) {

                        int userId = keys.getInt(1);

                        System.out.println("Account created successfully!");
                        System.out.println("Your User ID is: " + userId);
                    }
                }

                return true;
            }

        } catch (SQLException e) {

            System.out.println("Registration failed!");
            e.printStackTrace();
            return false;
        }
    }


    public User login(String email, String password) {

        if (email == null || password == null ||
                email.isBlank() || password.isBlank()) {

            System.out.println("Email and password are required!");
            return null;
        }

        email = email.trim().toLowerCase(Locale.ROOT);

        String query =
                "SELECT * FROM users WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (!rs.next()) {

                    System.out.println("Account not found!");
                    return null;
                }

                String storedPassword = rs.getString("password");

                if (!storedPassword.equals(password)) {

                    System.out.println("Incorrect password!");
                    return null;
                }

                // CHECK USER STATUS
                String status = rs.getString("status");

                if ("BLOCKED".equalsIgnoreCase(status)) {

                    System.out.println(
                            "Your account has been blocked by the admin."
                    );

                    System.out.println(
                            "You cannot login. Please contact the admin."
                    );

                    return null;
                }


                User user = new User(
                        rs.getInt("user_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("address"),
                        rs.getString("password"),
                        Role.valueOf(rs.getString("role"))
                );


                System.out.println("Login successful!");

                return user;
            }

        } catch (SQLException e) {

            System.out.println("Login failed!");
            e.printStackTrace();
            return null;
        }
    }


    public void viewAllUsers() {

        String query =
                "SELECT user_id, name, email, role, status FROM users";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== REGISTERED USERS ==========");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                        "User ID: " + rs.getInt("user_id") +
                                " | Name: " + rs.getString("name") +
                                " | Email: " + rs.getString("email") +
                                " | Role: " + rs.getString("role") +
                                " | Status: " + rs.getString("status")
                );
            }

            if (!found) {
                System.out.println("No users found.");
            }

        } catch (SQLException e) {

            System.out.println("Unable to retrieve users!");
            e.printStackTrace();
        }
    }


    public void blockUser(int userId) {

        String checkQuery =
                "SELECT role, status FROM users WHERE user_id = ?";

        String updateQuery =
                "UPDATE users SET status = 'BLOCKED' " +
                        "WHERE user_id = ? AND role = 'MEMBER'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement checkPs =
                     con.prepareStatement(checkQuery)) {

            checkPs.setInt(1, userId);

            try (ResultSet rs = checkPs.executeQuery()) {

                if (!rs.next()) {

                    System.out.println("User not found!");
                    return;
                }

                if ("ADMIN".equalsIgnoreCase(rs.getString("role"))) {

                    System.out.println("Admin accounts cannot be blocked!");
                    return;
                }

                if ("BLOCKED".equalsIgnoreCase(rs.getString("status"))) {

                    System.out.println("User is already blocked!");
                    return;
                }
            }

            try (PreparedStatement updatePs =
                         con.prepareStatement(updateQuery)) {

                updatePs.setInt(1, userId);

                int rows = updatePs.executeUpdate();

                if (rows > 0) {

                    System.out.println(
                            "User blocked successfully!"
                    );
                } else {

                    System.out.println("Unable to block user!");
                }
            }

        } catch (SQLException e) {

            System.out.println("Error while blocking user!");
            e.printStackTrace();
        }
    }


    public void unblockUser(int userId) {

        String checkQuery =
                "SELECT role, status FROM users WHERE user_id = ?";

        String updateQuery =
                "UPDATE users SET status = 'ACTIVE' " +
                        "WHERE user_id = ? AND role = 'MEMBER'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement checkPs =
                     con.prepareStatement(checkQuery)) {

            checkPs.setInt(1, userId);

            try (ResultSet rs = checkPs.executeQuery()) {

                if (!rs.next()) {

                    System.out.println("User not found!");
                    return;
                }

                if ("ADMIN".equalsIgnoreCase(rs.getString("role"))) {

                    System.out.println(
                            "Admin accounts cannot be unblocked here!"
                    );

                    return;
                }

                if ("ACTIVE".equalsIgnoreCase(rs.getString("status"))) {

                    System.out.println("User is already active!");
                    return;
                }
            }

            try (PreparedStatement updatePs =
                         con.prepareStatement(updateQuery)) {

                updatePs.setInt(1, userId);

                int rows = updatePs.executeUpdate();

                if (rows > 0) {

                    System.out.println(
                            "User unblocked successfully!"
                    );
                } else {

                    System.out.println("Unable to unblock user!");
                }
            }

        } catch (SQLException e) {

            System.out.println("Error while unblocking user!");
            e.printStackTrace();
        }
    }
    public boolean editProfile(User user, String name,
                               String email, String phone,
                               String address) {

        if (name == null || email == null ||
                phone == null || address == null ||
                name.isBlank() || email.isBlank() ||
                phone.isBlank() || address.isBlank()) {

            System.out.println("All fields are required!");
            return false;
        }

        name = name.trim();
        email = email.trim().toLowerCase(Locale.ROOT);
        phone = phone.trim();
        address = address.trim();

        if (!email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            System.out.println("Invalid email!");
            return false;
        }

        if (!phone.matches("^\\+?[0-9]{10,15}$")) {
            System.out.println("Invalid phone number!");
            return false;
        }

        String checkQuery =
                "SELECT user_id FROM users WHERE email = ? AND user_id <> ?";

        String updateQuery =
                "UPDATE users SET name = ?, email = ?, phone = ?, address = ? " +
                        "WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement checkPs = con.prepareStatement(checkQuery)) {

            checkPs.setString(1, email);
            checkPs.setInt(2, user.getUserId());

            try (ResultSet rs = checkPs.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Email already registered!");
                    return false;
                }
            }

            try (PreparedStatement updatePs =
                         con.prepareStatement(updateQuery)) {

                updatePs.setString(1, name);
                updatePs.setString(2, email);
                updatePs.setString(3, phone);
                updatePs.setString(4, address);
                updatePs.setInt(5, user.getUserId());

                int rows = updatePs.executeUpdate();

                if (rows > 0) {
                    user.setName(name);
                    user.setEmail(email);
                    user.setPhone(phone);
                    user.setAddress(address);

                    System.out.println("Profile updated successfully!");
                    return true;
                }
            }

        } catch (SQLException e) {
            System.out.println("Profile update failed!");
            e.printStackTrace();
        }

        return false;
    }
    public boolean changePassword(User user, String currentPassword,
                                  String newPassword, String confirmPassword) {

        if (currentPassword == null || newPassword == null ||
                confirmPassword == null ||
                currentPassword.isBlank() || newPassword.isBlank() ||
                confirmPassword.isBlank()) {

            System.out.println("All fields are required!");
            return false;
        }

        if (!user.getPassword().equals(currentPassword)) {
            System.out.println("Current password is incorrect!");
            return false;
        }

        if (!newPassword.equals(confirmPassword)) {
            System.out.println("New passwords do not match!");
            return false;
        }

        if (currentPassword.equals(newPassword)) {
            System.out.println("New password must be different!");
            return false;
        }

        String query = "UPDATE users SET password = ? WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, newPassword);
            ps.setInt(2, user.getUserId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                user.setPassword(newPassword);
                System.out.println("Password changed successfully!");
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Password change failed!");
            e.printStackTrace();
        }

        return false;
    }
}