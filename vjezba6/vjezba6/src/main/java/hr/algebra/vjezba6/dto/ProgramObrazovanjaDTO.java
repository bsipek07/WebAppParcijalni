package hr.algebra.vjezba6.dto;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Table(name = "program_obrazovanja")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProgramObrazovanjaDTO {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long programObrazovanjaId;
    private String nazivPrograma;
    private String csvet;
}
