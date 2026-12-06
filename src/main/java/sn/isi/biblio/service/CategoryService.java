package sn.isi.biblio.service;

import sn.isi.biblio.dao.CategoryDao;
import sn.isi.biblio.exception.BusinessRuleException;
import sn.isi.biblio.model.Category;

import java.util.List;

public class CategoryService {

    private final CategoryDao categoryDao;

    public CategoryService(CategoryDao categoryDao) {
        this.categoryDao = categoryDao;
    }

    // Ajouter une catégorie
    public Category add(String label) {

        Category category = build(0, label);

        return categoryDao.save(category);
    }
    // Modifier une catégorie
    public void update(int id, String label) {

        get(id);

        Category category = build(id, label);

        if (!categoryDao.update(category)) {
            throw new BusinessRuleException("La modification de la catégorie a échoué.");
        }
    }
    // Supprimer une catégorie
    public void delete(int id) {

        get(id);

        if (!categoryDao.deleteById(id)) {
            throw new BusinessRuleException("La suppression de la catégorie a échoué.");
        }
    }
    // Rechercher une catégorie par ID
    public Category get(int id) {

        if (id <= 0) {
            throw new BusinessRuleException("Identifiant invalide.");
        }

        return categoryDao.findById(id)
                .orElseThrow(() -> new BusinessRuleException("Catégorie introuvable : " + id));
    }

    // Afficher toutes les catégories
    public List<Category> listAll() {
        return categoryDao.findAll();
    }
    // Construire et vérifier une catégorie
    private Category build(int id, String label) {

        if (label == null || label.trim().isEmpty()) {
            throw new BusinessRuleException("Le nom de la catégorie est obligatoire.");
        }

        return new Category(id, label.trim());
    }

}
