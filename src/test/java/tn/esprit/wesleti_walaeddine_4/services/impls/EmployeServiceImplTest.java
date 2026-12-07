package tn.esprit.wesleti_walaeddine_4.services.impls;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.wesleti_walaeddine_4.domaine.Employe;
import tn.esprit.wesleti_walaeddine_4.domaine.RoleEmploye;
import tn.esprit.wesleti_walaeddine_4.repository.IEmployeRepository;
import tn.esprit.wesleti_walaeddine_4.exception.ResourceNotFoundException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeServiceImplTest {

    @Mock
    private IEmployeRepository repository;

    @InjectMocks
    private EmployeServiceImpl service;

    private Employe employe(String nom, String prenom, RoleEmploye role) {
        Employe e = new Employe();
        e.setNom(nom);
        e.setPrenom(prenom);
        e.setRole(role);
        return e;
    }

    @Test
    void create_sauvegardeUnEmployeValide() {
        Employe e = employe("Ben", "Sami", RoleEmploye.AGENT);
        when(repository.save(e)).thenReturn(e);

        assertSame(e, service.create(e));
    }

    @Test
    void create_refuseUnIdentifiant() {
        Employe e = employe("Ben", "Sami", RoleEmploye.AGENT);
        e.setIdEmploye(1L);

        assertThrows(IllegalArgumentException.class, () -> service.create(e));
    }

    @Test
    void create_refuseLesChampsObligatoiresManquants() {
        Employe invalide1 = employe("", "Sami", RoleEmploye.AGENT);
        assertThrows(IllegalArgumentException.class, () -> service.create(invalide1));
        Employe invalide2 = employe("Ben", null, RoleEmploye.AGENT);
        assertThrows(IllegalArgumentException.class, () -> service.create(invalide2));
        Employe invalide3 = employe("Ben", "Sami", null);
        assertThrows(IllegalArgumentException.class, () -> service.create(invalide3));
        verify(repository, never()).save(any());
    }

    @Test
    void findById_trouveOuLeveUneException() {
        Employe e = employe("Ben", "Sami", RoleEmploye.MANAGER);
        when(repository.findById(1L)).thenReturn(Optional.of(e));
        when(repository.findById(2L)).thenReturn(Optional.empty());

        assertSame(e, service.findById(1L));
        assertThrows(ResourceNotFoundException.class, () -> service.findById(2L));
    }

    @Test
    void findAll_retourneLaListe() {
        when(repository.findAll()).thenReturn(List.of(new Employe()));

        assertEquals(1, service.findAll().size());
    }

    @Test
    void update_recopieLesAttributs() {
        Employe existant = employe("A", "B", RoleEmploye.AGENT);
        Employe nouveau = employe("C", "D", RoleEmploye.MANAGER);
        when(repository.findById(1L)).thenReturn(Optional.of(existant));
        when(repository.save(existant)).thenReturn(existant);

        Employe r = service.update(1L, nouveau);

        assertEquals("C", r.getNom());
        assertEquals("D", r.getPrenom());
        assertEquals(RoleEmploye.MANAGER, r.getRole());
    }

    @Test
    void deleteById_supprimeOuLeveUneException() {
        when(repository.existsById(1L)).thenReturn(true);
        when(repository.existsById(2L)).thenReturn(false);

        service.deleteById(1L);

        verify(repository).deleteById(1L);
        assertThrows(ResourceNotFoundException.class, () -> service.deleteById(2L));
    }
}
