
package sn.isi.biblio.dao;

import sn.isi.biblio.config.DataBaseConnection;
import sn.isi.biblio.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentDaoImpl implements StudentDao {

    @Override
    public Student save(Student student) {

        String sql = "INSERT INTO student "
                + "(student_number, last_name, first_name, email, program, level) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, student.getStudentNumber());
            statement.setString(2, student.getLastName());
            statement.setString(3, student.getFirstName());
            statement.setString(4, student.getEmail());
            statement.setString(5, student.getProgram());
            statement.setString(6, student.getLevel());

            statement.executeUpdate();

            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    student.setId(keys.getInt(1));
                }
            }

            return student;

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de l'ajout de l'étudiant.", e);
        }
    }

    @Override
    public Optional<Student> findById(Integer id) {

        String sql = "SELECT * FROM student WHERE id = ?";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return Optional.of(mapResultSet(result));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche de l'étudiant.", e);
        }

        return Optional.empty();
    }

    @Override
    public List<Student> findAll() {

        String sql = "SELECT * FROM student";
        List<Student> students = new ArrayList<>();

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                students.add(mapResultSet(result));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération des étudiants.", e);
        }

        return students;
    }

    @Override
    public boolean update(Student student) {

        String sql = "UPDATE student SET student_number = ?, "
                + "last_name = ?, first_name = ?, email = ?, "
                + "program = ?, level = ? WHERE id = ?";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, student.getStudentNumber());
            statement.setString(2, student.getLastName());
            statement.setString(3, student.getFirstName());
            statement.setString(4, student.getEmail());
            statement.setString(5, student.getProgram());
            statement.setString(6, student.getLevel());
            statement.setInt(7, student.getId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la modification de l'étudiant.", e);
        }
    }

    @Override
    public boolean deleteById(Integer id) {

        String sql = "DELETE FROM student WHERE id = ?";

        try (Connection connection = DataBaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la suppression de l'étudiant.", e);
        }
    }

    private Student mapResultSet(ResultSet result) throws SQLException {

        return new Student(
                result.getInt("id"),
                result.getString("student_number"),
                result.getString("last_name"),
                result.getString("first_name"),
                result.getString("email"),
                result.getString("program"),
                result.getString("level")
        );
    }
}
