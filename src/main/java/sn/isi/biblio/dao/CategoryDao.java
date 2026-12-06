package sn.isi.biblio.dao;

import sn.isi.biblio.model.Category;
import java.util.List;
import java.util.Optional;

public interface CategoryDao extends GenericDao<Category, Integer> {
    Category save(Category c);
    Optional<Category> findById(int id);
    List<Category> findAll();
    boolean update(Category c);
    boolean delete(int id);
}