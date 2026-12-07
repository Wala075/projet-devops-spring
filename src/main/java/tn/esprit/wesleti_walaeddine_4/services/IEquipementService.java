package tn.esprit.wesleti_walaeddine_4.services;

import tn.esprit.wesleti_walaeddine_4.domaine.Equipement;

import java.util.List;

public interface IEquipementService {

    Equipement create(Equipement equipement);

    Equipement findById(Long id);

    List<Equipement> findAll();

    Equipement update(Long id, Equipement equipement);

    void deleteById(Long id);
}
