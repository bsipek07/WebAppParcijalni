package hr.algebra.vjezba6.service;

import hr.algebra.vjezba6.dto.PolaznikDTO;
import hr.algebra.vjezba6.repository.PolaznikRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PolaznikServiceImpl implements PolaznikService {

    private final PolaznikRepository polaznikRepository;

    public PolaznikServiceImpl(PolaznikRepository polaznikRepository) {
        this.polaznikRepository = polaznikRepository;
    }

    @Override
    public List<PolaznikDTO> getAllPolaznici() {
        return polaznikRepository.findAll()
                .stream()
                .map(p -> new PolaznikDTO(p.getPolaznikId(), p.getIme(), p.getPrezime()))
                .collect(Collectors.toList());
    }

    @Override
    public PolaznikDTO getPolaznikById(Long id) {
        return polaznikRepository.findById(id)
                .map(p -> new PolaznikDTO(p.getPolaznikId(), p.getIme(), p.getPrezime()))
                .orElseThrow(() -> new RuntimeException("Polaznik not found"));
    }

    @Override
    public PolaznikDTO save(PolaznikDTO dto){
        PolaznikDTO entity = new PolaznikDTO();
        entity.setIme(dto.getIme());
        entity.setPrezime(dto.getPrezime());

        PolaznikDTO saved = polaznikRepository.save(entity);

        return new PolaznikDTO(saved.getPolaznikId(), saved.getIme(), saved.getPrezime());
    }
}
