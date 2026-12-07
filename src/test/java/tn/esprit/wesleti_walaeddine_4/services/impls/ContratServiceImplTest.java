package tn.esprit.wesleti_walaeddine_4.services.impls;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.wesleti_walaeddine_4.domaine.Contrat;
import tn.esprit.wesleti_walaeddine_4.repository.IContratRepository;
import tn.esprit.wesleti_walaeddine_4.exception.ResourceNotFoundException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ContratServiceImplTest {

    @Mock
    private IContratRepository repository;

    @InjectMocks
    private ContratServiceImpl service;

    private Contrat contrat(String montant) {
        Contrat c = new Contrat();
        if (montant != null) {
            c.setMontantTotal(new BigDecimal(montant));
        }
        return c;
    }

    @Test
    void create_accepteUnMontantPositifOuAbsent() {
        Contrat c = contrat("100");
        Contrat sansMontant = contrat(null);
        when(repository.save(c)).thenReturn(c);
        when(repository.save(sansMontant)).thenReturn(sansMontant);

        assertSame(c, service.create(c));
        assertSame(sansMontant, service.create(sansMontant));
    }

    @Test
    void create_refuseUnIdentifiant() {
        Contrat c = contrat("100");
        c.setIdContrat(1L);

        assertThrows(IllegalArgumentException.class, () -> service.create(c));
    }

    @Test
    void create_refuseUnMontantNegatif() {
        Contrat invalide1 = contrat("-1");
        assertThrows(IllegalArgumentException.class, () -> service.create(invalide1));
        verify(repository, never()).save(any());
    }

    @Test
    void findById_trouveOuLeveUneException() {
        Contrat c = contrat("10");
        when(repository.findById(1L)).thenReturn(Optional.of(c));
        when(repository.findById(2L)).thenReturn(Optional.empty());

        assertSame(c, service.findById(1L));
        assertThrows(ResourceNotFoundException.class, () -> service.findById(2L));
    }

    @Test
    void findAll_retourneLaListe() {
        when(repository.findAll()).thenReturn(List.of(contrat("1"), contrat("2")));

        assertEquals(2, service.findAll().size());
    }

    @Test
    void update_recopieLesAttributs() {
        Contrat existant = contrat("10");
        Contrat nouveau = contrat("500");
        nouveau.setDateSignature(LocalDate.of(2026, 5, 5));
        nouveau.setValide(true);
        when(repository.findById(1L)).thenReturn(Optional.of(existant));
        when(repository.save(existant)).thenReturn(existant);

        Contrat r = service.update(1L, nouveau);

        assertEquals(new BigDecimal("500"), r.getMontantTotal());
        assertEquals(LocalDate.of(2026, 5, 5), r.getDateSignature());
        assertTrue(r.isValide());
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
