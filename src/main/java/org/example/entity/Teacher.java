package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "teachers")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "teacher_gen")
    @SequenceGenerator(name = "teacher_gen",sequenceName = "teacher_seq",allocationSize = 1)
    private  Long id;
    private  String name;

    @OneToMany
    private List<Subject> subject;

    @ManyToMany(mappedBy = "teachers")
    private List< Student> student;
}
