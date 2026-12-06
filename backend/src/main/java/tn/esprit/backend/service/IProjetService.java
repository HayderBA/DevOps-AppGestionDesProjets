package tn.esprit.backend.service;

import tn.esprit.backend.dto.ProjetDTO;

import java.util.List;

public interface IProjetService {
    ProjetDTO addProjet(ProjetDTO projet);
    ProjetDTO updateProjet(ProjetDTO projet);
    void deleteProjet(Long id);
    ProjetDTO getProjetById(Long id);
    List<ProjetDTO> getAllProjets();
}
