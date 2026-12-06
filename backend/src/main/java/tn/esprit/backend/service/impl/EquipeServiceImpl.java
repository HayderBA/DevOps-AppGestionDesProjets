
package tn.esprit.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

@Service
@AllArgsConstructor
public class EquipeServiceImpl implements IEquipeService {

    EquipeRepository equipeRepository;
    EntrepriseRepository entrepriseRepository;
    ProjetRepository projetRepository;

    private EquipeDTO convertToDTO(Equipe equipe) {
        return new EquipeDTO(
                equipe.getId(),
                equipe.getNom(),
                equipe.getSpecialite(),
                equipe.getEntreprise() != null
                        ? equipe.getEntreprise().getId()
                        : null
        );
    }

    private Equipe convertToEntity(EquipeDTO dto) {
        Equipe equipe = new Equipe();
        equipe.setId(dto.getId());
        equipe.setNom(dto.getNom());
        equipe.setSpecialite(dto.getSpecialite());

        if (dto.getEntrepriseId() != null) {
            Entreprise entreprise = entrepriseRepository
                    .findById(dto.getEntrepriseId())
                    .orElseThrow(() -> new RuntimeException("Entreprise introuvable"));
            equipe.setEntreprise(entreprise);
        }

        return equipe;
    }

    @Override
    public EquipeDTO addEquipe(EquipeDTO dto) {
        return convertToDTO(equipeRepository.save(convertToEntity(dto)));
    }

    @Override
    public EquipeDTO updateEquipe(EquipeDTO dto) {
        return convertToDTO(equipeRepository.save(convertToEntity(dto)));
    }

    @Override
    public void deleteEquipe(Long id) {
        equipeRepository.deleteById(id);
    }

    @Override
    public EquipeDTO getEquipeById(Long id) {
        return equipeRepository.findById(id)
                .map(this::convertToDTO)
                .orElse(null);
    }

    @Override
    public List<EquipeDTO> getAllEquipes() {
        return equipeRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    public List<EquipeDTO> getEquipesByEntreprise(Long entrepriseId) {
        return equipeRepository.findByEntrepriseId(entrepriseId)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    public EquipeDTO assignEquipeToEntreprise(Long equipeId, Long entrepriseId) {
        Equipe equipe = equipeRepository.findById(equipeId)
                .orElseThrow(() -> new RuntimeException("Equipe introuvable"));

        Entreprise entreprise = entrepriseRepository.findById(entrepriseId)
                .orElseThrow(() -> new RuntimeException("Entreprise introuvable"));

        equipe.setEntreprise(entreprise);
        return convertToDTO(equipeRepository.save(equipe));
    }

    @Override
    public EquipeDTO assignEquipeToProjet(Long equipeId, Long projetId) {
        Equipe equipe = equipeRepository.findById(equipeId)
                .orElseThrow(() -> new RuntimeException("Equipe introuvable"));

        Projet projet = projetRepository.findById(projetId)
                .orElseThrow(() -> new RuntimeException("Projet introuvable"));

        equipe.getProjets().add(projet);
        return convertToDTO(equipeRepository.save(equipe));
    }
}
