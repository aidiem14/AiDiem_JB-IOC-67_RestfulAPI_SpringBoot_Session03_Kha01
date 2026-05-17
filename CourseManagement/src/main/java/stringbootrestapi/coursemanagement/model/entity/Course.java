package stringbootrestapi.coursemanagement.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "courses")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder

public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "course_id")
    private Long id;

    @Column(name = "course_title", length = 255, nullable = false,  unique = true)
    private String title;

    @Column(name = "course_status", length = 50,  nullable = false)
    private String status;

    @ManyToOne
    @JoinColumn(name = "instructor_id",  nullable = false)
    private Instructor instructorId;
}