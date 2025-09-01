package hr.algebra.vjezba6.dto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.antlr.v4.runtime.misc.NotNull;

@Entity
@Table(name = "upis")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpisDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long upisId;

    @ManyToOne
    @JoinColumn(name = "polaznik_id",nullable = false)
    private PolaznikDTO polaznik;

    @ManyToOne
    @JoinColumn(name="program_obrazovanja_id",nullable = false)
    private ProgramObrazovanjaDTO programObrazovanja;
}
