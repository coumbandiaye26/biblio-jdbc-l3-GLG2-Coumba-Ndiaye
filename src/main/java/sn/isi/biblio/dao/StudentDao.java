package sn.isi.biblio.dao;

import sn.isi.biblio.model.Student;
import java.util.List;
import java.util.Optional;

public interface StudentDao extends GenericDao<Student,Integer>{
    Student save(Student s);
    Optional<Student> findById(int id);
    List<Student> findAll();
    boolean update(Student s);
    boolean delete(int id);
}
