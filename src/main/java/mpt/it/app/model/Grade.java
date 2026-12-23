package mpt.it.app.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "grades")
public class Grade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "student_name", nullable = false)
    private String studentName;

    @Column(nullable = false)
    private String subject;

    @Column(nullable = false)
    private Integer grade;

    protected Grade() {
    }

    public Grade(String studentName, String subject, Integer grade) {
        update(studentName, subject, grade);
    }

    public void update(String studentName, String subject, Integer grade) {
        this.studentName = studentName;
        this.subject = subject;
        this.grade = grade;
    }

    public Long getId() {
        return id;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getSubject() {
        return subject;
    }

    public Integer getGrade() {
        return grade;
    }
}
