package hr.algebra.vjezba6.controller;

import hr.algebra.vjezba6.dto.UpisDTO;
import hr.algebra.vjezba6.service.UpisiService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/upisi")
public class UpisController {

    private final UpisiService upisiService;

    public UpisController(UpisiService upisiService){
        this.upisiService = upisiService;
    }

    @GetMapping
    public List<UpisDTO> getALlUpisi(){
        return upisiService.getAllUpisi();
    }

    @GetMapping("/{id}")
    public UpisDTO getUpisById(@PathVariable Long id){
        return upisiService.getUpisById(id);
    }

    @GetMapping("/detalji")
    public List<UpisDTO> getAllUpisiWithDetails(){
        return upisiService.getAllUpisiWithDetails();
    }

    @PostMapping
    public UpisDTO createUpis(@RequestBody @Valid UpisDTO upisDTO){
        return upisiService.save(upisDTO);
    }
}
