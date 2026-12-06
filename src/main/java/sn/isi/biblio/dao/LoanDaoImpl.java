
package sn.isi.biblio.dao;

import sn.isi.biblio.config.DataBaseConnection;
import sn.isi.biblio.model.Loan;
import sn.isi.biblio.model.Student;
import sn.isi.biblio.model.Book;
import sn.isi.biblio.model.Category;
import sn.isi.biblio.model.Author;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.time.LocalDate;

public class LoanDaoImpl implements LoanDao {

    private static final String SELECT_LOAN =
            "SELECT l.*, " +
                    "s.student_number, s.last_name, s.first_name, s.email, s.program, s.level, " +
                    "b.isbn, b.title, b.publication_year, b.publisher, b.page_count, " +
                    "b.total_copies, b.available_copies, " +
                    "c.id AS category_id, c.label AS category_label, " +
                    "a.id AS author_id, a.last_name AS author_last_name, " +
                    "a.first_name AS author_first_name, a.nationality AS author_nationality " +
                    "FROM loan l " +
                    "JOIN student s ON l.student_id = s.id " +
                    "JOIN book b ON l.book_id = b.id " +
                    "JOIN category c ON b.category_id = c.id " +
                    "JOIN author a ON b.author_id = a.id ";

    @Override
    public Loan save(Loan loan) {
        String sql = "INSERT INTO loan (student_id, book_id, loan_date, due_date, return_date, penalty) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setInt(1, loan.getStudent().getId());
            statement.setInt(2, loan.getBook().getId());
            statement.setDate(3, Date.valueOf(loan.getLoanDate()));
            statement.setDate(4, Date.valueOf(loan.getDueDate()));

            if (loan.getReturnDate() != null) {
                statement.setDate(5, Date.valueOf(loan.getReturnDate()));
            } else {
                statement.setNull(5, Types.DATE);
            }

            statement.setInt(6, loan.getPenalty());
            statement.executeUpdate();

            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    // L'identifiant est récupéré dans le résultat.
                    // Le constructeur de Loan ne permet pas de modifier son id ici.
                    // Ajouter un setter setId(int id) à Loan si nécessaire.
                }
            }
            return loan;

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de l'ajout de l'emprunt.", e);
        }
    }

    @Override
    public Optional<Loan> findById(Integer id) {
        String sql = SELECT_LOAN + "WHERE l.id = ?";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return Optional.of(mapResultSet(result));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche de l'emprunt.", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Loan> findAll() {
        List<Loan> loans = new ArrayList<>();

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_LOAN);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                loans.add(mapResultSet(result));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération des emprunts.", e);
        }
        return loans;
    }

    @Override
    public boolean update(Loan loan) {
        String sql = "UPDATE loan SET student_id = ?, book_id = ?, loan_date = ?, " +
                "due_date = ?, return_date = ?, penalty = ? WHERE id = ?";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, loan.getStudent().getId());
            statement.setInt(2, loan.getBook().getId());
            statement.setDate(3, Date.valueOf(loan.getLoanDate()));
            statement.setDate(4, Date.valueOf(loan.getDueDate()));

            if (loan.getReturnDate() != null) {
                statement.setDate(5, Date.valueOf(loan.getReturnDate()));
            } else {
                statement.setNull(5, Types.DATE);
            }

            statement.setInt(6, loan.getPenalty());
            statement.setInt(7, loan.getId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la modification de l'emprunt.", e);
        }
    }

    @Override
    public boolean deleteById(Integer id) {
        String sql = "DELETE FROM loan WHERE id = ?";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la suppression de l'emprunt.", e);
        }
    }

    private Loan mapResultSet(ResultSet result) throws SQLException {

        Student student = new Student(
                result.getInt("student_id"),
                result.getString("student_number"),
                result.getString("last_name"),
                result.getString("first_name"),
                result.getString("email"),
                result.getString("program"),
                result.getString("level")
        );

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

        Book book = new Book(
                result.getInt("book_id"),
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

        Date returnDate = result.getDate("return_date");

        return new Loan(
                result.getInt("id"),
                student,
                book,
                result.getDate("loan_date").toLocalDate(),
                result.getDate("due_date").toLocalDate(),
                returnDate != null ? returnDate.toLocalDate() : null,
                result.getInt("penalty")
        );
    }
}
