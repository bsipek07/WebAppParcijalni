package hr.algebra.vjezba6.controller;

import hr.algebra.vjezba6.dto.PolaznikDTO;
import hr.algebra.vjezba6.service.PolaznikService;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/polaznici")
public class PolaznikController {

    private final PolaznikService polaznikService;

    public PolaznikController(PolaznikService polaznikService) {
        this.polaznikService = polaznikService;
    }

    @GetMapping
    public List<PolaznikDTO> getAllPolaznici(){
        return polaznikService.getAllPolaznici();
    }

    @GetMapping("/{id}")
    public PolaznikDTO getPolaznikById(@PathVariable Long id){
        return polaznikService.getPolaznikById(id);
    }

    @PostMapping
    public PolaznikDTO createPolaznik(@RequestBody @Valid PolaznikDTO polaznikDTO){
        return polaznikService.save(polaznikDTO);
    }

}
