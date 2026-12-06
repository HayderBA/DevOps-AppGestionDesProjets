
package tn.esprit.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@Service
@AllArgsConstructor
public class ProjetDetailleServiceImpl implements IProjetDetailleService {

    private final ProjetDetailleRepository projetDetailleRepository;
    private final ProjetRepository projetRepository;

    private ProjetDetailleDTO convertToDTO(ProjetDetaille detaille) {
        return ProjetDetailleDTO.builder()
                .id(detaille.getId())
                .description(detaille.getDescription())
                .technologie(detaille.getTechnologie())
                .coutProvisoire(detaille.getCoutProvisoire())
                .dateDebut(detaille.getDateDebut())
                .projetId(detaille.getProjet() != null
                        ? detaille.getProjet().getId() : null)
                .build();
    }

    private ProjetDetaille convertToEntity(ProjetDetailleDTO dto) {
        ProjetDetaille detaille = new ProjetDetaille();
        detaille.setId(dto.getId());
        detaille.setDescription(dto.getDescription());
        detaille.setTechnologie(dto.getTechnologie());
        detaille.setCoutProvisoire(dto.getCoutProvisoire());
        detaille.setDateDebut(dto.getDateDebut());

        if (dto.getProjetId() != null) {
            Projet projet = projetRepository.findById(dto.getProjetId())
                    .orElseThrow(() -> new RuntimeException("Projet introuvable"));
            detaille.setProjet(projet);
        }

        return detaille;
    }

    @Override
    public ProjetDetailleDTO addProjetDetaille(ProjetDetailleDTO dto) {
        return convertToDTO(
                projetDetailleRepository.save(convertToEntity(dto)));
    }

    @Override
    public ProjetDetailleDTO updateProjetDetaille(ProjetDetailleDTO dto) {
        ProjetDetaille existing = projetDetailleRepository.findById(dto.getId())
                .orElseThrow(() -> new RuntimeException("Projet détaillé introuvable"));

        existing.setDescription(dto.getDescription());
        existing.setTechnologie(dto.getTechnologie());
        existing.setCoutProvisoire(dto.getCoutProvisoire());
        existing.setDateDebut(dto.getDateDebut());

        if (dto.getProjetId() != null) {
            Projet projet = projetRepository.findById(dto.getProjetId())
                    .orElseThrow(() -> new RuntimeException("Projet introuvable"));
            existing.setProjet(projet);
        }

        return convertToDTO(projetDetailleRepository.save(existing));
    }

    @Override
    public void deleteProjetDetaille(Long id) {
        projetDetailleRepository.deleteById(id);
    }

    @Override
    public ProjetDetailleDTO getProjetDetailleById(Long id) {
        return projetDetailleRepository.findById(id)
                .map(this::convertToDTO)
                .orElse(null);
    }

    @Override
    public List<ProjetDetailleDTO> getAllProjetsDetailles() {
        return projetDetailleRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    public List<ProjetDetailleDTO> getProjetDetaillesByProjet(Long projetId) {
        return projetDetailleRepository.findByProjetId(projetId)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    public ProjetDetailleDTO assignProjetDetailleToProjet(
            Long projetDetailleId, Long projetId) {

        ProjetDetaille detaille = projetDetailleRepository
                .findById(projetDetailleId)
                .orElseThrow(() -> new RuntimeException("Projet détaillé introuvable"));

        Projet projet = projetRepository.findById(projetId)
                .orElseThrow(() -> new RuntimeException("Projet introuvable"));

        detaille.setProjet(projet);

        return convertToDTO(projetDetailleRepository.save(detaille));
    }
}
