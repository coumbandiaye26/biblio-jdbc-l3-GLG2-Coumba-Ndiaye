
package sn.isi.biblio.dao;

import sn.isi.biblio.config.DataBaseConnection;
import sn.isi.biblio.model.Author;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AuthorDaoImpl implements AuthorDao {

    @Override
    public Author save(Author author) {
        String sql = "INSERT INTO author (last_name, first_name, nationality) VALUES (?, ?, ?)";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, author.getLastName());
            statement.setString(2, author.getFirstName());
            statement.setString(3, author.getNationality());

            statement.executeUpdate();

            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    author.setId(keys.getInt(1));
                }
            }
            return author;

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de l'ajout de l'auteur.", e);
        }
    }

    @Override
    public Optional<Author> findById(Integer id) {
        String sql = "SELECT * FROM author WHERE id = ?";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return Optional.of(mapResultSet(result));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche de l'auteur.", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Author> findAll() {
        String sql = "SELECT * FROM author";
        List<Author> authors = new ArrayList<>();

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                authors.add(mapResultSet(result));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération des auteurs.", e);
        }
        return authors;
    }

    @Override
    public boolean update(Author author) {
        String sql = "UPDATE author SET last_name = ?, first_name = ?, nationality = ? WHERE id = ?";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, author.getLastName());
            statement.setString(2, author.getFirstName());
            statement.setString(3, author.getNationality());
            statement.setInt(4, author.getId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la modification de l'auteur.", e);
        }
    }

    @Override
    public boolean deleteById(Integer id) {
        String sql = "DELETE FROM author WHERE id = ?";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la suppression de l'auteur.", e);
        }
    }

    private Author mapResultSet(ResultSet result) throws SQLException {
        return new Author(
                result.getInt("id"),
                result.getString("last_name"),
                result.getString("first_name"),
                result.getString("nationality")
        );
    }
}
