package tw.edu.cycu.math.restapi_demo.Models;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "Courses")
@Getter
@Setter
// @RequiredArgsConstructor
@NoArgsConstructor
public class Course {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    @Column(name = "chinese_title", nullable = false)
    private String chineseTitle;
    @Column(name = "english_title", nullable = false)
    private String englishTitle;
    @Column(name = "credit", nullable = false)
    private Integer credit;
    @Column(name = "description", nullable = false)
    private String Description;
    @Column(name = "seats", nullable = false)
    private Integer seats;
    @Column(name="professor_id")
    private Integer professorId;

    @JsonIgnore
    @ManyToMany
    @JoinTable(
        name="Course_Student",
        joinColumns = @JoinColumn(name="course_id", referencedColumnName="id"),
        inverseJoinColumns = @JoinColumn(name="student_id", referencedColumnName = "id")
    )
    private Set<Student> students;

}
