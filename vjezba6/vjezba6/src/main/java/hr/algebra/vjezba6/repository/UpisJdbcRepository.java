package hr.algebra.vjezba6.repository;

import hr.algebra.vjezba6.dto.PolaznikDTO;
import hr.algebra.vjezba6.dto.ProgramObrazovanjaDTO;
import hr.algebra.vjezba6.dto.UpisDTO;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UpisJdbcRepository {

    private final JdbcTemplate jdbcTemplate;

    public UpisJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private RowMapper<UpisDTO> upisRowMapper = (rs, rowNum) -> {
        PolaznikDTO polaznik = new PolaznikDTO(rs.getLong("polaznik_id"), null, null);
        ProgramObrazovanjaDTO program = new ProgramObrazovanjaDTO(rs.getLong("program_obrazovanja_id"), null, null);
        return new UpisDTO(rs.getLong("upis_id"), polaznik, program);
    };

    public List<UpisDTO> findAll() {
        return jdbcTemplate.query("SELECT * FROM upis", upisRowMapper);
    }

    public Optional<UpisDTO> findById(Long id) {
        String sql = "SELECT * FROM upis WHERE upis_id = ?";
        List<UpisDTO> result = jdbcTemplate.query(sql, upisRowMapper, id);
        return result.stream().findFirst();
    }

    public int save(UpisDTO upis) {
        String sql = "INSERT INTO upis (polaznik_id, program_obrazovanja_id) VALUES (?, ?)";
        return jdbcTemplate.update(sql,
                upis.getPolaznik().getPolaznikId(),
                upis.getProgramObrazovanja().getProgramObrazovanjaId());
    }

}
