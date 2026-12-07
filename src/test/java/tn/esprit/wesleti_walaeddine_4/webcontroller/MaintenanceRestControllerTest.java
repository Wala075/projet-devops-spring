package tn.esprit.wesleti_walaeddine_4.webcontroller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.wesleti_walaeddine_4.domaine.Maintenance;
import tn.esprit.wesleti_walaeddine_4.services.IMaintenanceService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MaintenanceRestControllerTest {

    @Mock
    private IMaintenanceService service;

    @InjectMocks
    private MaintenanceRestController controller;

    @Test
    void create_delegueAuService() {
        Maintenance m = new Maintenance();
        when(service.create(m)).thenReturn(m);

        assertSame(m, controller.create(m));
    }

    @Test
    void findAll_delegueAuService() {
        when(service.findAll()).thenReturn(List.of(new Maintenance()));

        assertEquals(1, controller.findAll().size());
    }

    @Test
    void findById_retourneLeDto() {
        MaintenanceDTO dto = new MaintenanceDTO();
        dto.setIdMaintenance(1L);
        dto.setIdVehicule(2L);
        when(service.findById(1L)).thenReturn(dto);

        MaintenanceDTO r = controller.findById(1L);

        assertEquals(1L, r.getIdMaintenance());
        assertEquals(2L, r.getIdVehicule());
    }

    @Test
    void update_delegueAuService() {
        Maintenance m = new Maintenance();
        when(service.update(1L, m)).thenReturn(m);

        assertSame(m, controller.update(1L, m));
    }

    @Test
    void deleteById_delegueAuService() {
        controller.deleteById(1L);

        verify(service).deleteById(1L);
    }
}
