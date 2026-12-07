package tn.esprit.wesleti_walaeddine_4.services;

import tn.esprit.wesleti_walaeddine_4.domaine.Reservation;

import java.util.List;

public interface IReservationService {

    Reservation create(Reservation reservation);

    Reservation findById(Long id);

    List<Reservation> findAll();

    Reservation update(Long id, Reservation reservation);

    void deleteById(Long id);
}
