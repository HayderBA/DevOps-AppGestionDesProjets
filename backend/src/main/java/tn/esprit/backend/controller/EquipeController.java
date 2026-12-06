
package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

@RestController
@RequestMapping("/equipe")
@AllArgsConstructor
public class EquipeController {

    IEquipeService equipeService;

    @PostMapping("/add")
    public EquipeDTO addEquipe(@RequestBody EquipeDTO equipe) {
        return equipeService.addEquipe(equipe);
    }

    @PutMapping("/update")
    public EquipeDTO updateEquipe(@RequestBody EquipeDTO equipe) {
        return equipeService.updateEquipe(equipe);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEquipe(@PathVariable Long id) {
        equipeService.deleteEquipe(id);
    }

    @GetMapping("/get/{id}")
    public EquipeDTO getEquipeById(@PathVariable Long id) {
        return equipeService.getEquipeById(id);
    }

    @GetMapping("/all")
    public List<EquipeDTO> getAllEquipes() {
        return equipeService.getAllEquipes();
    }

    @GetMapping("/by-entreprise/{entrepriseId}")
    public List<EquipeDTO> getEquipesByEntreprise(@PathVariable Long entrepriseId) {
        return equipeService.getEquipesByEntreprise(entrepriseId);
    }

    @PutMapping("/assign-entreprise/{equipeId}/{entrepriseId}")
    public EquipeDTO assignEquipeToEntreprise(
            @PathVariable Long equipeId,
            @PathVariable Long entrepriseId) {
        return equipeService.assignEquipeToEntreprise(equipeId, entrepriseId);
    }

    @PutMapping("/assign-projet/{equipeId}/{projetId}")
    public EquipeDTO assignEquipeToProjet(
            @PathVariable Long equipeId,
            @PathVariable Long projetId) {
        return equipeService.assignEquipeToProjet(equipeId, projetId);
    }
}

