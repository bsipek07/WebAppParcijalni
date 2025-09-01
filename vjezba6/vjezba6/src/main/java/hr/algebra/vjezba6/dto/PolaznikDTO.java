package hr.algebra.vjezba6.dto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "polaznik")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PolaznikDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long polaznikId;

    private String ime;
    private String prezime;

}
