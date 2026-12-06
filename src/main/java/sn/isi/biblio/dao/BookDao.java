package sn.isi.biblio.dao;
import java.sql.Connection;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import sn.isi.biblio.model.Book;

public interface BookDao extends GenericDao{
    Book save(Book book);
    Optional<Book> findById(int id);
    List<Book> findAll();
    Boolean update(Book book);
    Boolean delete(int id);
}
