package tn.esprit.wesleti_walaeddine_4.services.impls;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.wesleti_walaeddine_4.domaine.Agence;
import tn.esprit.wesleti_walaeddine_4.domaine.CategorieVehicule;
import tn.esprit.wesleti_walaeddine_4.domaine.Equipement;
import tn.esprit.wesleti_walaeddine_4.domaine.StatutVehicule;
import tn.esprit.wesleti_walaeddine_4.domaine.Vehicule;
import tn.esprit.wesleti_walaeddine_4.repository.IAgenceRepository;
import tn.esprit.wesleti_walaeddine_4.repository.IEquipementRepository;
import tn.esprit.wesleti_walaeddine_4.repository.IVehiculeRepository;
import tn.esprit.wesleti_walaeddine_4.exception.ResourceNotFoundException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VehiculeServiceImplTest {

    @Mock
    private IVehiculeRepository repository;
    @Mock
    private IAgenceRepository agenceRepository;
    @Mock
    private IEquipementRepository equipementRepository;

    @InjectMocks
    private VehiculeServiceImpl service;

    private Vehicule vehicule(String tarif) {
        Vehicule v = new Vehicule();
        if (tarif != null) {
            v.setTarifJournalier(new BigDecimal(tarif));
        }
        return v;
    }

    private Agence agence(Long id) {
        Agence a = new Agence();
        a.setIdAgence(id);
        return a;
    }

    @Test
    void create_sauvegardeUnVehiculeValide() {
        Vehicule v = vehicule("50");
        when(repository.save(v)).thenReturn(v);

        assertSame(v, service.create(v));
    }

    @Test
    void create_refuseUnIdentifiantOuUnTarifNegatif() {
        Vehicule avecId = vehicule("50");
        avecId.setIdVehicule(1L);

        assertThrows(IllegalArgumentException.class, () -> service.create(avecId));
        Vehicule invalide1 = vehicule("-5");
        assertThrows(IllegalArgumentException.class, () -> service.create(invalide1));
        verify(repository, never()).save(any());
    }

    @Test
    void findById_trouveOuLeveUneException() {
        Vehicule v = vehicule(null);
        when(repository.findById(1L)).thenReturn(Optional.of(v));
        when(repository.findById(2L)).thenReturn(Optional.empty());

        assertSame(v, service.findById(1L));
        assertThrows(ResourceNotFoundException.class, () -> service.findById(2L));
    }

    @Test
    void findAll_retourneLaListe() {
        when(repository.findAll()).thenReturn(List.of(vehicule(null)));

        assertEquals(1, service.findAll().size());
    }

    @Test
    void update_recopieLesAttributs() {
        Vehicule existant = vehicule(null);
        Vehicule nouveau = vehicule("80");
        nouveau.setImmatriculation("123 TUN 4567");
        nouveau.setMarque("Renault");
        nouveau.setModele("Clio");
        nouveau.setCategorie(CategorieVehicule.CITADINE);
        nouveau.setStatut(StatutVehicule.DISPONIBLE);
        when(repository.findById(1L)).thenReturn(Optional.of(existant));
        when(repository.save(existant)).thenReturn(existant);

        Vehicule r = service.update(1L, nouveau);

        assertEquals("Renault", r.getMarque());
        assertEquals("Clio", r.getModele());
        assertEquals("123 TUN 4567", r.getImmatriculation());
        assertEquals(CategorieVehicule.CITADINE, r.getCategorie());
        assertEquals(StatutVehicule.DISPONIBLE, r.getStatut());
        assertEquals(new BigDecimal("80"), r.getTarifJournalier());
    }

    @Test
    void deleteById_supprimeOuLeveUneException() {
        when(repository.existsById(1L)).thenReturn(true);
        when(repository.existsById(2L)).thenReturn(false);

        service.deleteById(1L);

        verify(repository).deleteById(1L);
        assertThrows(ResourceNotFoundException.class, () -> service.deleteById(2L));
    }

    @Test
    void assignToAgence_affecteLAgence() {
        Vehicule v = vehicule(null);
        Agence a = agence(3L);
        when(repository.findById(1L)).thenReturn(Optional.of(v));
        when(agenceRepository.findById(3L)).thenReturn(Optional.of(a));
        when(repository.save(v)).thenReturn(v);

        assertSame(a, service.assignToAgence(1L, 3L).getAgence());
    }

    @Test
    void assignToAgence_leveUneExceptionSiAgenceInconnue() {
        when(repository.findById(1L)).thenReturn(Optional.of(vehicule(null)));
        when(agenceRepository.findById(3L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.assignToAgence(1L, 3L));
    }

    @Test
    void assignToEquipement_ajouteLEquipement() {
        Vehicule v = vehicule(null);
        Equipement e = new Equipement();
        when(repository.findById(1L)).thenReturn(Optional.of(v));
        when(equipementRepository.findById(4L)).thenReturn(Optional.of(e));
        when(repository.save(v)).thenReturn(v);

        assertTrue(service.assignToEquipement(1L, 4L).getEquipements().contains(e));
    }

    @Test
    void assignToEquipement_leveUneExceptionSiEquipementInconnu() {
        when(repository.findById(1L)).thenReturn(Optional.of(vehicule(null)));
        when(equipementRepository.findById(4L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.assignToEquipement(1L, 4L));
    }

    @Test
    void unassignToAgence_retireLAgenceAffectee() {
        Vehicule v = vehicule(null);
        v.setAgence(agence(3L));
        when(repository.findById(1L)).thenReturn(Optional.of(v));
        when(agenceRepository.existsById(3L)).thenReturn(true);
        when(repository.save(v)).thenReturn(v);

        assertNull(service.unassignToAgence(1L, 3L).getAgence());
    }

    @Test
    void unassignToAgence_leveUneExceptionSiAgenceInconnue() {
        when(repository.findById(1L)).thenReturn(Optional.of(vehicule(null)));
        when(agenceRepository.existsById(3L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> service.unassignToAgence(1L, 3L));
    }

    @Test
    void unassignToAgence_refuseSiLeVehiculeNEstPasAffecteACetteAgence() {
        Vehicule sansAgence = vehicule(null);
        Vehicule autreAgence = vehicule(null);
        autreAgence.setAgence(agence(99L));
        when(repository.findById(1L)).thenReturn(Optional.of(sansAgence));
        when(repository.findById(2L)).thenReturn(Optional.of(autreAgence));
        when(agenceRepository.existsById(3L)).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> service.unassignToAgence(1L, 3L));
        assertThrows(IllegalArgumentException.class, () -> service.unassignToAgence(2L, 3L));
        verify(repository, never()).save(any());
    }

    @Test
    void unassignToEquipement_retireLEquipement() {
        Vehicule v = vehicule(null);
        Equipement e = new Equipement();
        v.getEquipements().add(e);
        when(repository.findById(1L)).thenReturn(Optional.of(v));
        when(equipementRepository.findById(4L)).thenReturn(Optional.of(e));
        when(repository.save(v)).thenReturn(v);

        assertTrue(service.unassignToEquipement(1L, 4L).getEquipements().isEmpty());
    }

    @Test
    void unassignToEquipement_leveUneExceptionSiEquipementInconnu() {
        when(repository.findById(1L)).thenReturn(Optional.of(vehicule(null)));
        when(equipementRepository.findById(4L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.unassignToEquipement(1L, 4L));
    }
}
