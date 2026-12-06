package sn.isi.biblio.dao;

import sn.isi.biblio.model.Author;
import java.util.List;
import java.util.Optional;

public interface AuthorDao extends GenericDao<Author, Integer> {
    Author save(Author a);
    Optional<Author> findById(int id);
    List<Author> findAll();
    boolean update(Author a);
    boolean delete(int id);
}