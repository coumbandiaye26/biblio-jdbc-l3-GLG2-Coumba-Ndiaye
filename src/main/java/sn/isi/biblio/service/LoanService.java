package sn.isi.biblio.service;

import sn.isi.biblio.dao.LoanDao;
import sn.isi.biblio.dao.StudentDao;
import sn.isi.biblio.dao.BookDao;
import sn.isi.biblio.exception.BusinessRuleException;
import sn.isi.biblio.model.Loan;
import sn.isi.biblio.model.Student;
import sn.isi.biblio.model.Book;

import java.time.LocalDate;
import java.util.List;

public class LoanService {

    private final LoanDao loanDao;
    private final StudentDao studentDao;
    private final BookDao bookDao;

    public LoanService(LoanDao loanDao, StudentDao studentDao, BookDao bookDao) {
        this.loanDao = loanDao;
        this.studentDao = studentDao;
        this.bookDao = bookDao;
    }

    // Vérifier l'étudiant
    private Student getStudent(int studentId) {

        return studentDao.findById(studentId)
                .orElseThrow(() -> new BusinessRuleException("Étudiant introuvable."));
    }

    // Vérifier le livre
    private Book getBook(int bookId) {

        return bookDao.findById(bookId)
                .orElseThrow(() -> new BusinessRuleException("Livre introuvable."));
    }

    // Afficher tous les emprunts
    public List<Loan> listAll() {
        return loanDao.findAll();
    }

    // Calculer la date limite de retour
    private LocalDate calculateDueDate(LocalDate loanDate) {
        return loanDate.plusDays(14);
    }

}
