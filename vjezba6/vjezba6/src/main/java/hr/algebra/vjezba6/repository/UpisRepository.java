package hr.algebra.vjezba6.repository;

import hr.algebra.vjezba6.dto.UpisDTO;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UpisRepository extends JpaRepository<UpisDTO, Long> {

}
