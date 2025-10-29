package uz.pdp.hospitaldemoproject.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "sickness")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Sickness {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "comment",columnDefinition = "TEXT")
    private String comment;
}
