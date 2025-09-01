package hr.algebra.vjezba6.service;

import hr.algebra.vjezba6.dto.PolaznikDTO;

import java.util.List;

public interface PolaznikService {
    List<PolaznikDTO> getAllPolaznici();
    PolaznikDTO getPolaznikById(Long id);
    PolaznikDTO save(PolaznikDTO polaznikDTO);

}
