package tn.esprit.wesleti_walaeddine_4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.wesleti_walaeddine_4.domaine.Client;

public interface IClientRepository extends JpaRepository<Client, Long> {
}
