package tn.esprit.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

@Service
@AllArgsConstructor
public class ProjetServiceImpl implements IProjetService {

    ProjetRepository projetRepository;

    private ProjetDTO convertToDTO(Projet projet) {
        return new ProjetDTO(projet.getId(), projet.getSujet());
    }

    private Projet convertToEntity(ProjetDTO dto) {
        Projet projet = new Projet();
        projet.setId(dto.getId());
        projet.setSujet(dto.getSujet());
        return projet;
    }

    @Override
    public ProjetDTO addProjet(ProjetDTO projet) {
        return convertToDTO(projetRepository.save(convertToEntity(projet)));
    }

    @Override
    public ProjetDTO updateProjet(ProjetDTO projet) {
        return convertToDTO(projetRepository.save(convertToEntity(projet)));
    }

    @Override
    public void deleteProjet(Long id) {
        projetRepository.deleteById(id);
    }

    @Override
    public ProjetDTO getProjetById(Long id) {
        return projetRepository.findById(id)
                .map(this::convertToDTO)
                .orElse(null);
    }

    @Override
    public List<ProjetDTO> getAllProjets() {
        return projetRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }
}
