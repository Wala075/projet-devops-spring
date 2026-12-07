package tn.esprit.wesleti_walaeddine_4.services;

import tn.esprit.wesleti_walaeddine_4.domaine.Vehicule;

import java.util.List;

public interface IVehiculeService {

    Vehicule create(Vehicule vehicule);

    Vehicule findById(Long id);

    List<Vehicule> findAll();

    Vehicule update(Long id, Vehicule vehicule);

    void deleteById(Long id);

    // Affecter un vehicule a une agence
    Vehicule assignToAgence(Long idVehicule, Long idAgence);

    Vehicule assignToEquipement(Long idVehicule, Long idEquipement);

    // Retirer un vehicule de son agence
    Vehicule unassignToAgence(Long idVehicule, Long idAgence);

    Vehicule unassignToEquipement(Long idVehicule, Long idEquipement);
}
