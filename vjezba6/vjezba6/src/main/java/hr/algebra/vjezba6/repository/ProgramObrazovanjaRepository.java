package hr.algebra.vjezba6.repository;

import hr.algebra.vjezba6.dto.ProgramObrazovanjaDTO;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProgramObrazovanjaRepository extends JpaRepository<ProgramObrazovanjaDTO, Long> {

}
