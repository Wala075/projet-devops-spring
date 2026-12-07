package tn.esprit.wesleti_walaeddine_4.webcontroller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.wesleti_walaeddine_4.domaine.Vehicule;
import tn.esprit.wesleti_walaeddine_4.services.IVehiculeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VehiculeRestControllerTest {

    @Mock
    private IVehiculeService service;

    @InjectMocks
    private VehiculeRestController controller;

    @Test
    void create_delegueAuService() {
        Vehicule e = new Vehicule();
        when(service.create(e)).thenReturn(e);

        assertSame(e, controller.create(e));
    }

    @Test
    void findAll_delegueAuService() {
        when(service.findAll()).thenReturn(List.of(new Vehicule()));

        assertEquals(1, controller.findAll().size());
    }

    @Test
    void findById_delegueAuService() {
        Vehicule e = new Vehicule();
        when(service.findById(1L)).thenReturn(e);

        assertSame(e, controller.findById(1L));
    }

    @Test
    void update_delegueAuService() {
        Vehicule e = new Vehicule();
        when(service.update(1L, e)).thenReturn(e);

        assertSame(e, controller.update(1L, e));
    }

    @Test
    void deleteById_delegueAuService() {
        controller.deleteById(1L);

        verify(service).deleteById(1L);
    }

    @Test
    void assignToAgence_delegueAuService() {
        Vehicule v = new Vehicule();
        when(service.assignToAgence(1L, 2L)).thenReturn(v);

        assertSame(v, controller.assignToAgence(1L, 2L));
    }

    @Test
    void assignToEquipement_delegueAuService() {
        Vehicule v = new Vehicule();
        when(service.assignToEquipement(1L, 2L)).thenReturn(v);

        assertSame(v, controller.assignToEquipement(1L, 2L));
    }

    @Test
    void unassignToAgence_delegueAuService() {
        Vehicule v = new Vehicule();
        when(service.unassignToAgence(1L, 2L)).thenReturn(v);

        assertSame(v, controller.unassignToAgence(1L, 2L));
    }

    @Test
    void unassignToEquipement_delegueAuService() {
        Vehicule v = new Vehicule();
        when(service.unassignToEquipement(1L, 2L)).thenReturn(v);

        assertSame(v, controller.unassignToEquipement(1L, 2L));
    }
}
