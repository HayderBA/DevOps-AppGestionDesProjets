
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetServiceImpl projetService;

    private Projet projet;
    private ProjetDTO dto;

    @BeforeEach
    void setUp() {
        projet = new Projet();
        projet.setId(1L);
        projet.setSujet("Projet de test");

        dto = new ProjetDTO(1L, "Projet de test");
    }

    @Test
    void testAddProjet() {
        when(projetRepository.save(any(Projet.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ProjetDTO result = projetService.addProjet(dto);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Projet de test", result.getSujet());
        verify(projetRepository).save(any(Projet.class));
    }

    @Test
    void testUpdateProjet() {
        when(projetRepository.save(any(Projet.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ProjetDTO result = projetService.updateProjet(dto);

        assertNotNull(result);
        assertEquals("Projet de test", result.getSujet());
        verify(projetRepository).save(any(Projet.class));
    }

    @Test
    void testDeleteProjet() {
        projetService.deleteProjet(1L);

        verify(projetRepository).deleteById(1L);
    }

    @Test
    void testGetProjetByIdFound() {
        when(projetRepository.findById(1L))
                .thenReturn(Optional.of(projet));

        ProjetDTO result = projetService.getProjetById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Projet de test", result.getSujet());
    }

    @Test
    void testGetProjetByIdNotFound() {
        when(projetRepository.findById(1L))
                .thenReturn(Optional.empty());

        ProjetDTO result = projetService.getProjetById(1L);

        assertNull(result);
    }

    @Test
    void testGetAllProjets() {
        when(projetRepository.findAll())
                .thenReturn(List.of(projet));

        List<ProjetDTO> result = projetService.getAllProjets();

        assertEquals(1, result.size());
        assertEquals("Projet de test", result.get(0).getSujet());
        verify(projetRepository).findAll();
    }
}
