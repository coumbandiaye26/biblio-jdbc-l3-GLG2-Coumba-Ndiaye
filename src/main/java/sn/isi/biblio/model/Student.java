package sn.isi.biblio.model;

public class Student {
    private int id;
    private String studentNumber;
    private String lastName;
    private String firstName;
    private String email;
    private String program;
    private String level;

    public Student(int id, String studentNumber, String lastName, String firstName, String email,
                   String program, String level) {
        this.id = id;
        this.studentNumber = studentNumber;
        this.lastName = lastName;
        this.firstName = firstName;
        this.email = email;
        this.program = program;
        this.level = level;
    }

    public int getId() {
        return id;
    }
    public String getStudentNumber() {
        return studentNumber;
    }
    public String getLastName() {
        return lastName;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getEmail() {
        return email;
    }
    public String getProgram() {
        return program;
    }
    public String getLevel() {
        return level;
    }

    public void setId(int id) {
        this.id = id;
    }
    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setProgram(String program) {
        this.program = program;
    }
    public void setLevel(String level) {
        this.level = level;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", studentNumber='" + studentNumber + '\'' +
                ", lastName='" + lastName + '\'' +
                ", firstName='" + firstName + '\'' +
                ", email='" + email + '\'' +
                ", program='" + program + '\'' +
                ", level='" + level + '\'' +
                '}';
    }
}
