package hr.algebra.vjezba6.repository;

import hr.algebra.vjezba6.dto.PolaznikDTO;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PolaznikRepository extends JpaRepository<PolaznikDTO, Long> {

}
