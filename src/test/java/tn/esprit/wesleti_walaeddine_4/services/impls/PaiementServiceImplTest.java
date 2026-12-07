package tn.esprit.wesleti_walaeddine_4.services.impls;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.wesleti_walaeddine_4.domaine.Paiement;
import tn.esprit.wesleti_walaeddine_4.repository.IPaiementRepository;
import tn.esprit.wesleti_walaeddine_4.exception.ResourceNotFoundException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PaiementServiceImplTest {

    @Mock
    private IPaiementRepository repository;

    @InjectMocks
    private PaiementServiceImpl service;

    @Test
    void findById_trouveOuLeveUneException() {
        Paiement p = new Paiement();
        when(repository.findById(1L)).thenReturn(Optional.of(p));
        when(repository.findById(2L)).thenReturn(Optional.empty());

        assertSame(p, service.findById(1L));
        assertThrows(ResourceNotFoundException.class, () -> service.findById(2L));
    }

    @Test
    void findAll_retourneLaListe() {
        when(repository.findAll()).thenReturn(List.of(new Paiement(), new Paiement()));

        assertEquals(2, service.findAll().size());
    }
}
