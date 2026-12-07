package tn.esprit.wesleti_walaeddine_4.services.impls;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.wesleti_walaeddine_4.domaine.Equipement;
import tn.esprit.wesleti_walaeddine_4.repository.IEquipementRepository;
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
class EquipementServiceImplTest {

    @Mock
    private IEquipementRepository repository;

    @InjectMocks
    private EquipementServiceImpl service;

    private Equipement equipement(String libelle) {
        Equipement e = new Equipement();
        e.setLibelle(libelle);
        return e;
    }

    @Test
    void create_sauvegardeUnEquipementValide() {
        Equipement e = equipement("GPS");
        when(repository.save(e)).thenReturn(e);

        assertSame(e, service.create(e));
    }

    @Test
    void create_refuseUnIdentifiantOuUnLibelleVide() {
        Equipement avecId = equipement("GPS");
        avecId.setIdEquipement(1L);

        assertThrows(IllegalArgumentException.class, () -> service.create(avecId));
        Equipement invalide1 = equipement(" ");
        assertThrows(IllegalArgumentException.class, () -> service.create(invalide1));
        verify(repository, never()).save(any());
    }

    @Test
    void findById_trouveOuLeveUneException() {
        Equipement e = equipement("GPS");
        when(repository.findById(1L)).thenReturn(Optional.of(e));
        when(repository.findById(2L)).thenReturn(Optional.empty());

        assertSame(e, service.findById(1L));
        assertThrows(ResourceNotFoundException.class, () -> service.findById(2L));
    }

    @Test
    void findAll_retourneLaListe() {
        when(repository.findAll()).thenReturn(List.of(equipement("GPS")));

        assertEquals(1, service.findAll().size());
    }

    @Test
    void update_recopieLeLibelle() {
        Equipement existant = equipement("Ancien");
        when(repository.findById(1L)).thenReturn(Optional.of(existant));
        when(repository.save(existant)).thenReturn(existant);

        assertEquals("Siege bebe", service.update(1L, equipement("Siege bebe")).getLibelle());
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
