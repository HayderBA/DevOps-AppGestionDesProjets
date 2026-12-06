
package tn.esprit.backend.service;

import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Equipe;

import java.util.List;

public interface IEquipeService {
    EquipeDTO addEquipe(EquipeDTO equipe);
    EquipeDTO updateEquipe(EquipeDTO equipe);
    void deleteEquipe(Long id);
    EquipeDTO getEquipeById(Long id);
    List<EquipeDTO> getAllEquipes();
    List<EquipeDTO> getEquipesByEntreprise(Long entrepriseId);
    EquipeDTO assignEquipeToEntreprise(Long equipeId, Long entrepriseId);
    EquipeDTO assignEquipeToProjet(Long equipeId, Long projetId);
}

