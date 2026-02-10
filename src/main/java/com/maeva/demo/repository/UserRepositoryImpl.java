package com.maeva.demo.repository;
import com.maeva.demo.model.User;
import java.sql.*;
import java.util.*;

/**
 * Implémentation de UserRepository.
 * Utilise une Msql pour stocker les utilisateurs en mémoire.
 */

public class UserRepositoryImpl implements UserRepository {

    public final String url = "jdbc:mysql://localhost:3306/gestion_utilisateur?useSSL=false&serverTimezone=UTC";
    public final String user = "root";
    public final String password ="maeva06@2006";

     // Connexion
    public Connection gConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    // Sauvegarde d'un utilisateur
    @Override
    public void save(User user) {
        String sql = "INSERT INTO users (id, name, email) VALUES (?, ?, ?)";
        try (Connection conn = gConnection();
             PreparedStatement stm = conn.prepareStatement(sql)) {

            stm.setLong(1, user.getId());
            stm.setString(2, user.getName());
            stm.setString(3, user.getEmail());
            stm.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Récupérer tous les utilisateurs
    @Override
    public List<User> fillAll() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";
        try (Connection conn = gConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                User u = new User(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getString("email")
                );
                users.add(u);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return users;
    }

    // Supprimer un utilisateur par id
    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM users WHERE id = ?";
        try (Connection conn = gConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Récupérer un utilisateur par id
    @Override
    public Optional<User> fillById(Long id) {
        String sql = "SELECT * FROM users WHERE id = ?";
        try (Connection conn = gConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                User u = new User(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getString("email")
                );
                return Optional.of(u);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }
    
}
