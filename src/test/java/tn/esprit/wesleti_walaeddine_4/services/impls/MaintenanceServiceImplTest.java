package tn.esprit.wesleti_walaeddine_4.services.impls;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.wesleti_walaeddine_4.domaine.Maintenance;
import tn.esprit.wesleti_walaeddine_4.domaine.Vehicule;
import tn.esprit.wesleti_walaeddine_4.repository.IMaintenanceRepository;
import tn.esprit.wesleti_walaeddine_4.repository.IVehiculeRepository;
import tn.esprit.wesleti_walaeddine_4.webcontroller.MaintenanceDTO;
import tn.esprit.wesleti_walaeddine_4.webcontroller.MaintenanceMapper;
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
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MaintenanceServiceImplTest {

    @Mock
    private IMaintenanceRepository repository;
    @Mock
    private MaintenanceMapper mapper;
    @Mock
    private IVehiculeRepository vehiculeRepository;

    @InjectMocks
    private MaintenanceServiceImpl service;

    private Maintenance maintenance(LocalDate debut, LocalDate fin) {
        Maintenance m = new Maintenance();
        m.setDateDebut(debut);
        m.setDateFin(fin);
        return m;
    }

    private Vehicule vehicule(Long id) {
        Vehicule v = new Vehicule();
        v.setIdVehicule(id);
        return v;
    }

    @Test
    void create_sansVehicule() {
        Maintenance m = maintenance(LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 2));
        when(repository.save(m)).thenReturn(m);

        assertSame(m, service.create(m));
        verifyNoInteractions(vehiculeRepository);
    }

    @Test
    void create_rattacheLeVehiculeExistant() {
        Maintenance m = maintenance(null, null);
        m.setVehicule(vehicule(5L));
        Vehicule charge = vehicule(5L);
        when(vehiculeRepository.findById(5L)).thenReturn(Optional.of(charge));
        when(repository.save(m)).thenReturn(m);

        Maintenance r = service.create(m);

        assertSame(charge, r.getVehicule());
    }

    @Test
    void create_refuseUnVehiculeSansIdentifiant() {
        Maintenance m = maintenance(null, null);
        m.setVehicule(vehicule(null));

        assertThrows(IllegalArgumentException.class, () -> service.create(m));
        verify(repository, never()).save(any());
    }

    @Test
    void create_leveUneExceptionSiVehiculeInconnu() {
        Maintenance m = maintenance(null, null);
        m.setVehicule(vehicule(9L));
        when(vehiculeRepository.findById(9L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.create(m));
    }

    @Test
    void create_refuseUnIdentifiant() {
        Maintenance m = maintenance(null, null);
        m.setIdMaintenance(1L);

        assertThrows(IllegalArgumentException.class, () -> service.create(m));
    }

    @Test
    void create_refuseUneDateFinAvantLeDebut() {
        Maintenance m = maintenance(LocalDate.of(2026, 2, 1), LocalDate.of(2026, 1, 1));

        assertThrows(IllegalArgumentException.class, () -> service.create(m));
    }

    @Test
    void findById_retourneLeDto() {
        Maintenance m = maintenance(null, null);
        MaintenanceDTO dto = new MaintenanceDTO();
        when(repository.findById(1L)).thenReturn(Optional.of(m));
        when(mapper.toDto(m)).thenReturn(dto);

        assertSame(dto, service.findById(1L));
    }

    @Test
    void findById_leveUneExceptionSiAbsent() {
        when(repository.findById(2L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(2L));
    }

    @Test
    void findAll_retourneLaListe() {
        when(repository.findAll()).thenReturn(List.of(new Maintenance()));

        assertEquals(1, service.findAll().size());
    }

    @Test
    void update_recopieLesAttributs() {
        Maintenance existant = maintenance(null, null);
        Maintenance nouveau = maintenance(LocalDate.of(2026, 4, 1), LocalDate.of(2026, 4, 3));
        nouveau.setDescription("Vidange");
        when(repository.findById(1L)).thenReturn(Optional.of(existant));
        when(repository.save(existant)).thenReturn(existant);

        Maintenance r = service.update(1L, nouveau);

        assertEquals(LocalDate.of(2026, 4, 1), r.getDateDebut());
        assertEquals(LocalDate.of(2026, 4, 3), r.getDateFin());
        assertEquals("Vidange", r.getDescription());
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
