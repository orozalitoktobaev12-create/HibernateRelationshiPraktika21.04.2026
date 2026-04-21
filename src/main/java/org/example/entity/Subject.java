package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "subjects")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Subject {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "subject_gen")
    @SequenceGenerator(name = "subject_gen" , sequenceName = "subject_seq", allocationSize = 1)
    private  Long id;
    private  String  name;

    @ManyToMany(mappedBy ="subject" )
    private List<Student> student;
}
