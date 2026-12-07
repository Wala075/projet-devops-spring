package tn.esprit.wesleti_walaeddine_4.services;

import tn.esprit.wesleti_walaeddine_4.domaine.Maintenance;
import tn.esprit.wesleti_walaeddine_4.webcontroller.MaintenanceDTO;

import java.util.List;

public interface IMaintenanceService {

    Maintenance create(Maintenance maintenance);

    MaintenanceDTO findById(Long id);

    List<Maintenance> findAll();

    Maintenance update(Long id, Maintenance maintenance);

    void deleteById(Long id);
}
