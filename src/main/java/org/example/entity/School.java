package org.example.entity;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;
@Entity
@Table(name = "schools")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString

public class School{
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "school_gen")
    @SequenceGenerator(name = "school_gen",sequenceName = "school_seq",allocationSize = 1)
    private  Long id;
    private  String name;

    @OneToMany
    private List<Classroom> classroom;
}
