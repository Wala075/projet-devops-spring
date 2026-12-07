package tn.esprit.wesleti_walaeddine_4.services;

import tn.esprit.wesleti_walaeddine_4.domaine.Paiement;

import java.util.List;

/**
 * Lecture seule : un paiement est créé, modifié ou retiré uniquement via son Contrat
 * (composition Contrat <>--- Paiement, cascade ALL + orphanRemoval).
 */
public interface IPaiementService {

    Paiement findById(Long id);

    List<Paiement> findAll();
}
