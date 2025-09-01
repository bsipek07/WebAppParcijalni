package hr.algebra.vjezba6.repository;

import hr.algebra.vjezba6.dto.ProgramObrazovanjaDTO;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ProgramObrazovanjaJdbcRepository {


    private final JdbcTemplate jdbcTemplate;

    public ProgramObrazovanjaJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private RowMapper<ProgramObrazovanjaDTO> programRowMapper = (rs, rowNum) ->
            new ProgramObrazovanjaDTO(
                    rs.getLong("program_obrazovanja_id"),
                    rs.getString("naziv_programa"),
                    rs.getString("csvet")
            );

    public List<ProgramObrazovanjaDTO> findAll() {
        return jdbcTemplate.query("SELECT * FROM program_obrazovanja", programRowMapper);
    }

    public Optional<ProgramObrazovanjaDTO> findById(Long id) {
        String sql = "SELECT * FROM program_obrazovanja WHERE program_obrazovanja_id = ?";
        List<ProgramObrazovanjaDTO> result = jdbcTemplate.query(sql, programRowMapper, id);
        return result.stream().findFirst();
    }

    public int save(ProgramObrazovanjaDTO program) {
        String sql = "INSERT INTO program_obrazovanja (naziv_programa, csvet) VALUES (?, ?)";
        return jdbcTemplate.update(sql, program.getNazivPrograma(), program.getCsvet());
    }

}

