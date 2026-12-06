
package sn.isi.biblio.dao;

import sn.isi.biblio.config.DataBaseConnection;
import sn.isi.biblio.model.Book;
import sn.isi.biblio.model.Category;
import sn.isi.biblio.model.Author;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BookDaoImpl implements BookDao {

    private static final String SELECT_BOOK =
            "SELECT b.*, " +
                    "c.label AS category_label, " +
                    "a.last_name AS author_last_name, " +
                    "a.first_name AS author_first_name, " +
                    "a.nationality AS author_nationality " +
                    "FROM book b " +
                    "JOIN category c ON b.category_id = c.id " +
                    "JOIN author a ON b.author_id = a.id ";

    @Override
    public Book save(Book book) {
        String sql = "INSERT INTO book (isbn, title, publication_year, publisher, " +
                "page_count, total_copies, available_copies, category_id, author_id) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, book.getIsbn());
            statement.setString(2, book.getTitle());
            statement.setInt(3, book.getPublicationYear());
            statement.setString(4, book.getPublisher());
            statement.setInt(5, book.getPageCount());
            statement.setInt(6, book.getTotalCopies());
            statement.setInt(7, book.getAvailableCopies());
            statement.setInt(8, book.getCategory().getId());
            statement.setInt(9, book.getAuthor().getId());

            statement.executeUpdate();

            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    book.setId(keys.getInt(1));
                }
            }
            return book;

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de l'ajout du livre.", e);
        }
    }

    @Override
    public Optional<Book> findById(Integer id) {
        String sql = SELECT_BOOK + "WHERE b.id = ?";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return Optional.of(mapResultSet(result));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche du livre.", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Book> findAll() {
        List<Book> books = new ArrayList<>();
        String sql = SELECT_BOOK;

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                books.add(mapResultSet(result));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération des livres.", e);
        }
        return books;
    }

    @Override
    public boolean update(Book book) {
        String sql = "UPDATE book SET isbn = ?, title = ?, publication_year = ?, " +
                "publisher = ?, page_count = ?, total_copies = ?, available_copies = ?, " +
                "category_id = ?, author_id = ? WHERE id = ?";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, book.getIsbn());
            statement.setString(2, book.getTitle());
            statement.setInt(3, book.getPublicationYear());
            statement.setString(4, book.getPublisher());
            statement.setInt(5, book.getPageCount());
            statement.setInt(6, book.getTotalCopies());
            statement.setInt(7, book.getAvailableCopies());
            statement.setInt(8, book.getCategory().getId());
            statement.setInt(9, book.getAuthor().getId());
            statement.setInt(10, book.getId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la modification du livre.", e);
        }
    }

    @Override
    public boolean deleteById(Integer id) {
        String sql = "DELETE FROM book WHERE id = ?";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la suppression du livre.", e);
        }
    }

    private Book mapResultSet(ResultSet result) throws SQLException {

        Category category = new Category(
                result.getInt("category_id"),
                result.getString("category_label")
        );

        Author author = new Author(
                result.getInt("author_id"),
                result.getString("author_last_name"),
                result.getString("author_first_name"),
                result.getString("author_nationality")
        );

        return new Book(
                result.getInt("id"),
                result.getString("isbn"),
                result.getString("title"),
                result.getInt("publication_year"),
                result.getString("publisher"),
                result.getInt("page_count"),
                result.getInt("total_copies"),
                result.getInt("available_copies"),
                category,
                author
        );
    }
}
