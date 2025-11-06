package tn.esprit.tpprojet.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.tpprojet.Entities.Entreprise;
@Repository
public interface EntrepriseRepository extends JpaRepository<Entreprise, Long> {
}
