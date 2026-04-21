package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "classrooms")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Classroom {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "classroom_gen")
    @SequenceGenerator(name = "classroom_gen",sequenceName = "classroom_seq",allocationSize = 1)
    private  Long id;
    private String name;

    @ManyToOne
    private  School school;

    @OneToMany(mappedBy = "classroom")
    private List< Student> student;

}
