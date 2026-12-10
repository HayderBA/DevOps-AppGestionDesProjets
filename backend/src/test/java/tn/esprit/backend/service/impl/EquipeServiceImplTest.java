
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private EquipeServiceImpl equipeService;

    private Equipe equipe;
    private Entreprise entreprise;
    private Projet projet;
    private EquipeDTO dto;

    @BeforeEach
    void setUp() {
        equipe = new Equipe();
        equipe.setId(1L);
        equipe.setNom("Equipe Test");
        equipe.setSpecialite("Informatique");
        equipe.setProjets(new ArrayList<>());

        entreprise = new Entreprise();
        entreprise.setId(10L);

        projet = new Projet();
        projet.setId(20L);

        dto = new EquipeDTO(1L, "Equipe Test", "Informatique", null);
    }

    @Test
    void testAddEquipe() {
        when(equipeRepository.save(any(Equipe.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        EquipeDTO result = equipeService.addEquipe(dto);

        assertNotNull(result);
        assertEquals("Equipe Test", result.getNom());
        assertEquals("Informatique", result.getSpecialite());
        verify(equipeRepository).save(any(Equipe.class));
    }

    @Test
    void testAddEquipeWithEntreprise() {
        dto = new EquipeDTO(1L, "Equipe Test", "Informatique", 10L);

        when(entrepriseRepository.findById(10L))
                .thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(any(Equipe.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        EquipeDTO result = equipeService.addEquipe(dto);

        assertNotNull(result);
        assertEquals(10L, result.getEntrepriseId());
    }

    @Test
    void testAddEquipeEntrepriseNotFound() {
        dto = new EquipeDTO(1L, "Equipe Test", "Informatique", 10L);

        when(entrepriseRepository.findById(10L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> equipeService.addEquipe(dto));
    }

    @Test
    void testUpdateEquipe() {
        when(equipeRepository.save(any(Equipe.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        EquipeDTO result = equipeService.updateEquipe(dto);

        assertNotNull(result);
        assertEquals("Equipe Test", result.getNom());
        verify(equipeRepository).save(any(Equipe.class));
    }

    @Test
    void testDeleteEquipe() {
        equipeService.deleteEquipe(1L);

        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void testGetEquipeByIdFound() {
        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));

        EquipeDTO result = equipeService.getEquipeById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Equipe Test", result.getNom());
    }

    @Test
    void testGetEquipeByIdNotFound() {
        when(equipeRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertNull(equipeService.getEquipeById(1L));
    }

    @Test
    void testGetAllEquipes() {
        when(equipeRepository.findAll())
                .thenReturn(List.of(equipe));

        List<EquipeDTO> result = equipeService.getAllEquipes();

        assertEquals(1, result.size());
        assertEquals("Equipe Test", result.get(0).getNom());
    }

    @Test
    void testGetEquipesByEntreprise() {
        equipe.setEntreprise(entreprise);

        when(equipeRepository.findByEntrepriseId(10L))
                .thenReturn(List.of(equipe));

        List<EquipeDTO> result =
                equipeService.getEquipesByEntreprise(10L);

        assertEquals(1, result.size());
        assertEquals(10L, result.get(0).getEntrepriseId());
    }

    @Test
    void testAssignEquipeToEntreprise() {
        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(10L))
                .thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(any(Equipe.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        EquipeDTO result =
                equipeService.assignEquipeToEntreprise(1L, 10L);

        assertNotNull(result);
        assertEquals(10L, result.getEntrepriseId());
    }

    @Test
    void testAssignEquipeToEntrepriseEquipeNotFound() {
        when(equipeRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> equipeService.assignEquipeToEntreprise(1L, 10L));
    }

    @Test
    void testAssignEquipeToEntrepriseEntrepriseNotFound() {
        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(10L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> equipeService.assignEquipeToEntreprise(1L, 10L));
    }

    @Test
    void testAssignEquipeToProjet() {
        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));
        when(projetRepository.findById(20L))
                .thenReturn(Optional.of(projet));
        when(equipeRepository.save(any(Equipe.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        EquipeDTO result =
                equipeService.assignEquipeToProjet(1L, 20L);

        assertNotNull(result);
        assertEquals(1, equipe.getProjets().size());
        assertTrue(equipe.getProjets().contains(projet));
    }

    @Test
    void testAssignEquipeToProjetEquipeNotFound() {
        when(equipeRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> equipeService.assignEquipeToProjet(1L, 20L));
    }

    @Test
    void testAssignEquipeToProjetProjetNotFound() {
        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));
        when(projetRepository.findById(20L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> equipeService.assignEquipeToProjet(1L, 20L));
    }
}
