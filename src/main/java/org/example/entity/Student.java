package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "students")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "student_gen")
    @SequenceGenerator(name = "student_gen", sequenceName = "student_seq", allocationSize = 1)
    private  Long id;
    private  String name;

    @ManyToOne
    private  Classroom  classroom;

    @ManyToMany
    private List<Subject> subject;

    @OneToOne(mappedBy = "student")
    private  StudentCard studentCard;

    @ManyToMany
    private  List<Teacher>  teachers;




}
