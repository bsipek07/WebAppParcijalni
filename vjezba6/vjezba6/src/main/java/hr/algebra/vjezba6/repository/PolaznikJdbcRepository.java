package hr.algebra.vjezba6.repository;

import hr.algebra.vjezba6.dto.PolaznikDTO;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PolaznikJdbcRepository {

    private final JdbcTemplate jdbcTemplate;

    public PolaznikJdbcRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate=jdbcTemplate;
    }

    private RowMapper<PolaznikDTO> polaznikDTORowMapper =(rs, rowNum) ->
            new PolaznikDTO(
                    rs.getLong("polaznik_id"),
                    rs.getString("ime"),
                    rs.getString("prezime")
            );

    public List<PolaznikDTO> findAll(){
        return jdbcTemplate.query("SELECT * FROM polaznik",polaznikDTORowMapper);
    }
    public Optional<PolaznikDTO> findById(Long id){
        String sql = "SELECT * FROM polaznik WHERE polaznik_id = ?";
        List<PolaznikDTO> result = jdbcTemplate.query(sql,polaznikDTORowMapper,id);
        return result.stream().findFirst();
    }
    public int save(PolaznikDTO polaznikDTO){
        String sql = "INSERT INTO polaznik(ime,prezime) VALUES (?,?)";
        return  jdbcTemplate.update(sql,polaznikDTO.getIme(),polaznikDTO.getPrezime());
    }
}
