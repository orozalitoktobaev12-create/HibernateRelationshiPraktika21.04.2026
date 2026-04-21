package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "studentCards")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class StudentCard {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "studentCard_gen")
    @SequenceGenerator(name = "studentCard_gen" , sequenceName = "studentCard_seq", allocationSize = 1)
    private  Long id;
    private  String cardNumber;
    @OneToOne
    private  Student student;
}
