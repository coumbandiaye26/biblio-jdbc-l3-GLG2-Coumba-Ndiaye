package sn.isi.biblio.service;

import sn.isi.biblio.dao.BookDao;
import sn.isi.biblio.exception.BusinessRuleException;
import sn.isi.biblio.model.Book;

import java.util.List;

public class BookService {

    private final BookDao bookDao;

    public BookService(BookDao bookDao) {
        this.bookDao = bookDao;
    }

    // Ajouter un livre
    public Book add(String isbn, String title, Integer publicationYear,
                    String publisher, Integer pageCount, int totalCopies,
                    int availableCopies, int categoryId, int authorId) {

        Book book = build(0, isbn, title, publicationYear, publisher,
                pageCount, totalCopies, availableCopies, categoryId, authorId);

        return bookDao.save(book);
    }

    // Modifier un livre
    public void update(int id, String isbn, String title, Integer publicationYear,
                       String publisher, Integer pageCount, int totalCopies,
                       int availableCopies, int categoryId, int authorId) {

        get(id);
        Book book = build(id, isbn, title, publicationYear, publisher,
                pageCount, totalCopies, availableCopies, categoryId, authorId);

        if (!bookDao.update(book)) {
            throw new BusinessRuleException("La modification du livre a échoué.");
        }
    }

    // Supprimer un livre
    public void delete(int id) {

        get(id);

        if (!bookDao.deleteById(id)) {
            throw new BusinessRuleException("La suppression du livre a échoué.");
        }
    }

    // Rechercher un livre par ID
    public Book get(int id) {

        if (id <= 0) {
            throw new BusinessRuleException("Identifiant invalide.");
        }

        return bookDao.findById(id)
                .orElseThrow(() -> new BusinessRuleException("Livre introuvable : " + id));
    }

    // Afficher tous les livres
    public List<Book> listAll() {
        return bookDao.findAll();
    }

    // Construire et vérifier un livre
    private Book build(int id, String isbn, String title,
                       Integer publicationYear, String publisher, Integer pageCount,
                       int totalCopies, int availableCopies, int categoryId, int authorId) {

        if (isbn == null || isbn.trim().isEmpty()) {
            throw new BusinessRuleException("L'ISBN est obligatoire.");
        }

        if (title == null || title.trim().isEmpty()) {
            throw new BusinessRuleException("Le titre du livre est obligatoire.");
        }

        if (totalCopies < 0 || availableCopies < 0 || availableCopies > totalCopies) {
            throw new BusinessRuleException("Le nombre d'exemplaires est invalide.");
        }

        if (pageCount != null && pageCount <= 0) {
            throw new BusinessRuleException("Le nombre de pages doit être positif.");
        }

        if (publicationYear != null && publicationYear <= 0) {
            throw new BusinessRuleException("L'année de publication est invalide.");
        }

        if (categoryId <= 0 || authorId <= 0) {
            throw new BusinessRuleException("La catégorie et l'auteur sont obligatoires.");
        }

        return new Book(
                id,
                isbn.trim(),
                title.trim(),
                publicationYear,
                publisher,
                pageCount,
                totalCopies,
                availableCopies,
                null,
                null
        );
    }

}
