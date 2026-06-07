package lk.ijse.therapy_center.entity;

import javax.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "therapy_program")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TherapyProgram {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "program_id")
    private int id;

    @Column(name = "program_name")
    private String name;

    private String duration;
    private double fee;

    @OneToMany(mappedBy = "therapyProgram", cascade = CascadeType.ALL)
    private List<Registration> registrations;

    @OneToMany(mappedBy = "program", cascade = CascadeType.ALL)
    private List<Payment> payments;

}
