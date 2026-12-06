package sn.isi.biblio.dao;

import sn.isi.biblio.model.Loan;
import java.util.List;
import java.util.Optional;

public interface LoanDao extends GenericDao<Loan, Integer> {
    Loan save(Loan l);
    Optional<Loan> findById(int id);
    List<Loan> findAll();
    boolean update(Loan l);
    boolean delete(int id);
}