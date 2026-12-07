package tn.esprit.wesleti_walaeddine_4.webcontroller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.wesleti_walaeddine_4.domaine.Reservation;
import tn.esprit.wesleti_walaeddine_4.services.IReservationService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReservationRestControllerTest {

    @Mock
    private IReservationService service;

    @InjectMocks
    private ReservationRestController controller;

    @Test
    void create_delegueAuService() {
        Reservation e = new Reservation();
        when(service.create(e)).thenReturn(e);

        assertSame(e, controller.create(e));
    }

    @Test
    void findAll_delegueAuService() {
        when(service.findAll()).thenReturn(List.of(new Reservation()));

        assertEquals(1, controller.findAll().size());
    }

    @Test
    void findById_delegueAuService() {
        Reservation e = new Reservation();
        when(service.findById(1L)).thenReturn(e);

        assertSame(e, controller.findById(1L));
    }

    @Test
    void update_delegueAuService() {
        Reservation e = new Reservation();
        when(service.update(1L, e)).thenReturn(e);

        assertSame(e, controller.update(1L, e));
    }

    @Test
    void deleteById_delegueAuService() {
        controller.deleteById(1L);

        verify(service).deleteById(1L);
    }
}
