package task.school;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "course")
public class Course
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(length = 500)
    private String description;

    @ManyToMany(mappedBy = "enrolledCourses")
    private Set<Student> students = new HashSet<>();

    public Course(String name, String description)
    {
        this.name = name;
        this.description = description;
    }

    @Override
    public String toString()
    {
        return "Course(id=" + id + ", name=" + name + ", description=" + description + ")";
    }
}
