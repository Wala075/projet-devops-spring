package tn.esprit.wesleti_walaeddine_4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.wesleti_walaeddine_4.domaine.Contrat;

public interface IContratRepository extends JpaRepository<Contrat, Long> {
}
