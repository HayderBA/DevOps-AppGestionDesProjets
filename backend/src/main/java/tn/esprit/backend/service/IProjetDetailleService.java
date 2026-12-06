package tn.esprit.backend.service;

import tn.esprit.backend.dto.ProjetDetailleDTO;

import java.util.List;

public interface IProjetDetailleService {

    ProjetDetailleDTO addProjetDetaille(ProjetDetailleDTO projetDetaille);
    ProjetDetailleDTO updateProjetDetaille(ProjetDetailleDTO projetDetaille);
    void deleteProjetDetaille(Long id);
    ProjetDetailleDTO getProjetDetailleById(Long id);
    List<ProjetDetailleDTO> getAllProjetsDetailles();
    List<ProjetDetailleDTO> getProjetDetaillesByProjet(Long projetId);
    ProjetDetailleDTO assignProjetDetailleToProjet(Long projetDetailleId, Long projetId);
}
