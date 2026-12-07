package tn.esprit.wesleti_walaeddine_4.webcontroller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.wesleti_walaeddine_4.domaine.Paiement;
import tn.esprit.wesleti_walaeddine_4.services.IPaiementService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PaiementRestControllerTest {

    @Mock
    private IPaiementService service;

    @InjectMocks
    private PaiementRestController controller;

    @Test
    void findAll_delegueAuService() {
        when(service.findAll()).thenReturn(List.of(new Paiement()));

        assertEquals(1, controller.findAll().size());
    }

    @Test
    void findById_delegueAuService() {
        Paiement p = new Paiement();
        when(service.findById(1L)).thenReturn(p);

        assertSame(p, controller.findById(1L));
    }
}
