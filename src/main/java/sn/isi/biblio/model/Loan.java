package sn.isi.biblio.model;

import java.time.LocalDate;

public class Loan {
    private int id;
    private Student student;
    private Book book;
    private LocalDate loanDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private int penalty;

    public Loan(int id, Student student, Book book, LocalDate loanDate, LocalDate dueDate, LocalDate returnDate, int penalty) {
        this.id = id;
        this.student = student;
        this.book = book;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.penalty = penalty;
    }
}
