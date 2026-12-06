package sn.isi.biblio.service;

import sn.isi.biblio.dao.AuthorDao;
import sn.isi.biblio.exception.BusinessRuleException;
import sn.isi.biblio.model.Author;

import java.util.List;

public class AuthorService {

    private final AuthorDao authorDao;

    public AuthorService(AuthorDao authorDao) {
        this.authorDao = authorDao;
    }

    // Ajouter un auteur
    public Author add(String lastName, String firstName, String nationality) {

        Author author = build(0, lastName, firstName, nationality);

        return authorDao.save(author);
    }

    // Modifier un auteur
    public void update(int id, String lastName, String firstName, String nationality) {

        get(id);
        Author author = build(id, lastName, firstName, nationality);

        if (!authorDao.update(author)) {
            throw new BusinessRuleException("La modification de l'auteur a échoué.");
        }
    }
    // Supprimer un auteur
    public void delete(int id) {

        get(id);
        if (!authorDao.deleteById(id)) {
            throw new BusinessRuleException("La suppression de l'auteur a échoué.");
        }
    }

    // Rechercher un auteur par ID
    public Author get(int id) {

        if (id <= 0) {
            throw new BusinessRuleException("Identifiant invalide.");
        }

        return authorDao.findById(id)
                .orElseThrow(() -> new BusinessRuleException("Auteur introuvable : " + id));
    }

    // Afficher tous les auteurs
    public List<Author> listAll() {
        return authorDao.findAll();
    }

    // Construire et vérifier un auteur
    private Author build(int id, String lastName, String firstName, String nationality) {

        if (lastName == null || lastName.trim().isEmpty()) {
            throw new BusinessRuleException("Le nom de l'auteur est obligatoire.");
        }

        if (firstName == null || firstName.trim().isEmpty()) {
            throw new BusinessRuleException("Le prénom de l'auteur est obligatoire.");
        }
        return new Author(
                id,
                lastName.trim(),
                firstName.trim(),
                nationality == null ? null : nationality.trim()
        );
    }

}
