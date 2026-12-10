
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    private ProjetDetailleRepository projetDetailleRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetDetailleServiceImpl service;

    private Projet projet;
    private ProjetDetaille detaille;
    private ProjetDetailleDTO dto;

    @BeforeEach
    void setUp() {
        projet = new Projet();
        projet.setId(1L);

        detaille = new ProjetDetaille();
        detaille.setId(1L);
        detaille.setDescription("Application web");
        detaille.setTechnologie("Spring Boot");
        detaille.setCoutProvisoire(5000.0);
        detaille.setDateDebut(LocalDate.of(2026, 1, 1));
        detaille.setProjet(projet);

        dto = ProjetDetailleDTO.builder()
                .id(1L)
                .description("Application web")
                .technologie("Spring Boot")
                .coutProvisoire(5000.0)
                .dateDebut(LocalDate.of(2026, 1, 1))
                .projetId(1L)
                .build();
    }

    @Test
    void addProjetDetailleAvecProjet() {
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(any(ProjetDetaille.class)))
                .thenReturn(detaille);

        ProjetDetailleDTO result = service.addProjetDetaille(dto);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals(1L, result.getProjetId());
        assertEquals("Application web", result.getDescription());
    }

    @Test
    void addProjetDetailleSansProjet() {
        dto.setProjetId(null);

        ProjetDetaille sansProjet = new ProjetDetaille();
        sansProjet.setId(2L);
        sansProjet.setDescription("Projet indépendant");

        when(projetDetailleRepository.save(any(ProjetDetaille.class)))
                .thenReturn(sansProjet);

        ProjetDetailleDTO result = service.addProjetDetaille(dto);

        assertNotNull(result);
        assertNull(result.getProjetId());
    }

    @Test
    void addProjetDetailleProjetIntrouvable() {
        when(projetRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> service.addProjetDetaille(dto));

        verify(projetDetailleRepository, never()).save(any());
    }

    @Test
    void updateProjetDetailleAvecProjet() {
        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(detaille));
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(detaille)).thenReturn(detaille);

        dto.setDescription("Description modifiée");

        ProjetDetailleDTO result = service.updateProjetDetaille(dto);

        assertEquals("Description modifiée", result.getDescription());
        assertEquals(1L, result.getProjetId());
    }

    @Test
    void updateProjetDetailleSansProjet() {
        dto.setProjetId(null);

        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(detaille));
        when(projetDetailleRepository.save(detaille)).thenReturn(detaille);

        ProjetDetailleDTO result = service.updateProjetDetaille(dto);

        assertNotNull(result);
        assertEquals(1L, result.getProjetId());
        verify(projetRepository, never()).findById(any());
    }

    @Test
    void updateProjetDetailleIntrouvable() {
        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> service.updateProjetDetaille(dto));
    }

    @Test
    void updateProjetDetailleProjetIntrouvable() {
        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(detaille));
        when(projetRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> service.updateProjetDetaille(dto));
    }

    @Test
    void deleteProjetDetaille() {
        service.deleteProjetDetaille(1L);

        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getProjetDetailleByIdTrouve() {
        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(detaille));

        ProjetDetailleDTO result = service.getProjetDetailleById(1L);

        assertNotNull(result);
        assertEquals("Spring Boot", result.getTechnologie());
        assertEquals(1L, result.getProjetId());
    }

    @Test
    void getProjetDetailleByIdIntrouvable() {
        when(projetDetailleRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertNull(service.getProjetDetailleById(99L));
    }

    @Test
    void getAllProjetsDetailles() {
        when(projetDetailleRepository.findAll())
                .thenReturn(List.of(detaille));

        List<ProjetDetailleDTO> result = service.getAllProjetsDetailles();

        assertEquals(1, result.size());
        assertEquals("Application web", result.get(0).getDescription());
    }

    @Test
    void getProjetDetaillesByProjet() {
        when(projetDetailleRepository.findByProjetId(1L))
                .thenReturn(List.of(detaille));

        List<ProjetDetailleDTO> result =
                service.getProjetDetaillesByProjet(1L);

        assertEquals(1, result.size());
        assertEquals(1L, result.get(0).getProjetId());
    }

    @Test
    void assignProjetDetailleToProjet() {
        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(detaille));
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(detaille)).thenReturn(detaille);

        ProjetDetailleDTO result =
                service.assignProjetDetailleToProjet(1L, 1L);

        assertNotNull(result);
        assertEquals(1L, result.getProjetId());
        verify(projetDetailleRepository).save(detaille);
    }

    @Test
    void assignProjetDetailleIntrouvable() {
        when(projetDetailleRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> service.assignProjetDetailleToProjet(99L, 1L));
    }

    @Test
    void assignProjetIntrouvable() {
        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(detaille));
        when(projetRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> service.assignProjetDetailleToProjet(1L, 99L));
    }
}
