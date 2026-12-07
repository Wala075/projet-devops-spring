package tn.esprit.wesleti_walaeddine_4.services.impls;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.wesleti_walaeddine_4.domaine.Agence;
import tn.esprit.wesleti_walaeddine_4.repository.IAgenceRepository;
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
class AgenceServiceImplTest {

    @Mock
    private IAgenceRepository repository;

    @InjectMocks
    private AgenceServiceImpl service;

    private Agence agence(String nom) {
        Agence a = new Agence();
        a.setNom(nom);
        return a;
    }

    @Test
    void create_sauvegardeUneAgenceValide() {
        Agence a = agence("Tunis");
        when(repository.save(a)).thenReturn(a);

        assertSame(a, service.create(a));
    }

    @Test
    void create_refuseUnIdentifiant() {
        Agence a = agence("Tunis");
        a.setIdAgence(1L);

        assertThrows(IllegalArgumentException.class, () -> service.create(a));
        verify(repository, never()).save(any());
    }

    @Test
    void create_refuseUnNomVide() {
        Agence invalide1 = agence(null);
        assertThrows(IllegalArgumentException.class, () -> service.create(invalide1));
        Agence invalide2 = agence("  ");
        assertThrows(IllegalArgumentException.class, () -> service.create(invalide2));
    }

    @Test
    void findById_trouveOuLeveUneException() {
        Agence a = agence("Tunis");
        when(repository.findById(1L)).thenReturn(Optional.of(a));
        when(repository.findById(2L)).thenReturn(Optional.empty());

        assertSame(a, service.findById(1L));
        assertThrows(ResourceNotFoundException.class, () -> service.findById(2L));
    }

    @Test
    void findAll_retourneLaListe() {
        when(repository.findAll()).thenReturn(List.of(agence("A")));

        assertEquals(1, service.findAll().size());
    }

    @Test
    void update_recopieLesAttributs() {
        Agence existant = agence("Ancien");
        Agence nouveau = agence("Nouveau");
        nouveau.setVille("Sfax");
        nouveau.setAdresse("Rue 1");
        nouveau.setTelephone("71000000");
        when(repository.findById(1L)).thenReturn(Optional.of(existant));
        when(repository.save(existant)).thenReturn(existant);

        Agence r = service.update(1L, nouveau);

        assertEquals("Nouveau", r.getNom());
        assertEquals("Sfax", r.getVille());
        assertEquals("Rue 1", r.getAdresse());
        assertEquals("71000000", r.getTelephone());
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
