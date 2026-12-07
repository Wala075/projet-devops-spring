package tn.esprit.wesleti_walaeddine_4.services.impls;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.wesleti_walaeddine_4.domaine.Reservation;
import tn.esprit.wesleti_walaeddine_4.domaine.StatutReservation;
import tn.esprit.wesleti_walaeddine_4.repository.IReservationRepository;
import tn.esprit.wesleti_walaeddine_4.exception.ResourceNotFoundException;

import java.time.LocalDate;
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
class ReservationServiceImplTest {

    @Mock
    private IReservationRepository repository;

    @InjectMocks
    private ReservationServiceImpl service;

    private Reservation reservation(LocalDate debut, LocalDate fin) {
        Reservation r = new Reservation();
        r.setDateDebut(debut);
        r.setDateFin(fin);
        return r;
    }

    @Test
    void create_accepteDesDatesCoherentesOuAbsentes() {
        Reservation ok = reservation(LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 5));
        Reservation sansDates = reservation(null, null);
        when(repository.save(ok)).thenReturn(ok);
        when(repository.save(sansDates)).thenReturn(sansDates);

        assertSame(ok, service.create(ok));
        assertSame(sansDates, service.create(sansDates));
    }

    @Test
    void create_refuseUnIdentifiant() {
        Reservation r = reservation(null, null);
        r.setIdReservation(1L);

        assertThrows(IllegalArgumentException.class, () -> service.create(r));
    }

    @Test
    void create_refuseUneDateFinAvantLeDebut() {
        Reservation r = reservation(LocalDate.of(2026, 2, 1), LocalDate.of(2026, 1, 1));

        assertThrows(IllegalArgumentException.class, () -> service.create(r));
        verify(repository, never()).save(any());
    }

    @Test
    void findById_trouveOuLeveUneException() {
        Reservation r = reservation(null, null);
        when(repository.findById(1L)).thenReturn(Optional.of(r));
        when(repository.findById(2L)).thenReturn(Optional.empty());

        assertSame(r, service.findById(1L));
        assertThrows(ResourceNotFoundException.class, () -> service.findById(2L));
    }

    @Test
    void findAll_retourneLaListe() {
        when(repository.findAll()).thenReturn(List.of(new Reservation()));

        assertEquals(1, service.findAll().size());
    }

    @Test
    void update_recopieLesAttributs() {
        Reservation existant = reservation(null, null);
        Reservation nouveau = reservation(LocalDate.of(2026, 3, 1), LocalDate.of(2026, 3, 4));
        nouveau.setStatut(StatutReservation.CONFIRMEE);
        when(repository.findById(1L)).thenReturn(Optional.of(existant));
        when(repository.save(existant)).thenReturn(existant);

        Reservation r = service.update(1L, nouveau);

        assertEquals(LocalDate.of(2026, 3, 1), r.getDateDebut());
        assertEquals(LocalDate.of(2026, 3, 4), r.getDateFin());
        assertEquals(StatutReservation.CONFIRMEE, r.getStatut());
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
