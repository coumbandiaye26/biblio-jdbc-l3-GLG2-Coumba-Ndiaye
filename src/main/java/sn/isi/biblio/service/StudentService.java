package sn.isi.biblio.service;

import sn.isi.biblio.dao.StudentDao;
import sn.isi.biblio.exception.BusinessRuleException;
import sn.isi.biblio.model.Student;

import java.util.List;
import java.util.Set;

public class StudentService {

    private static final Set<String> LEVELS = Set.of("L1", "L2", "L3", "M1", "M2");

    private final StudentDao studentDao;

    // Injection du DAO par constructeur
    public StudentService(StudentDao studentDao) {
        this.studentDao = studentDao;
    }
    // Ajouter un étudiant
    public Student add(String studentNumber, String lastName,
                       String firstName, String email,
                       String program, String level) {

        Student student = build(
                0, studentNumber, lastName,
                firstName, email, program, level
        );

        return studentDao.save(student);
    }

    // Modifier un étudiant
    public void update(int id, String studentNumber,
                       String lastName, String firstName,
                       String email, String program, String level) {

        // Vérifier que l'étudiant existe
        get(id);
        Student student = build(
                id, studentNumber, lastName,
                firstName, email, program, level
        );

        if (!studentDao.update(student)) {
            throw new BusinessRuleException("La modification de l'étudiant a échoué.");
        }
    }
    // Supprimer un étudiant
    public void delete(int id) {

        get(id);
        if (!studentDao.deleteById(id)) {
            throw new BusinessRuleException("La suppression de l'étudiant a échoué.");
        }
    }
    // Rechercher un étudiant par son identifiant
    public Student get(int id) {

        if (id <= 0) {
            throw new BusinessRuleException("Identifiant invalide.");
        }

        return studentDao.findById(id)
                .orElseThrow(() ->
                        new BusinessRuleException("Étudiant introuvable : " + id));
    }
    // Afficher tous les étudiants
    public List<Student> listAll() {
        return studentDao.findAll();
    }

    // Construire et vérifier un étudiant
    private Student build(int id, String studentNumber,
                          String lastName, String firstName,
                          String email, String program, String level) {

        // Vérifier le matricule
        if (studentNumber == null || studentNumber.trim().isEmpty()) {
            throw new BusinessRuleException("Le matricule est obligatoire.");
        }

        // Vérifier le nom
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new BusinessRuleException("Le nom est obligatoire.");
        }

        // Vérifier le prénom
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new BusinessRuleException("Le prénom est obligatoire.");
        }
        // Vérifier l'email
        if (email == null ||
                !email.trim().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {

            throw new BusinessRuleException("Format d'email invalide.");
        }

        // Vérifier le niveau
        if (level == null || !LEVELS.contains(level.trim().toUpperCase())) {
            throw new BusinessRuleException("Niveau invalide : L1, L2, L3, M1 ou M2.");
        }

        // Construire l'objet Student
        return new Student(
                id,
                studentNumber.trim(),
                lastName.trim(),
                firstName.trim(),
                email.trim(),
                program == null ? null : program.trim(),
                level.trim().toUpperCase()
        );
    }
}
