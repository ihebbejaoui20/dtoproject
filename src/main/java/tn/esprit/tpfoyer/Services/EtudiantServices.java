package tn.esprit.tpfoyer.Services;

import tn.esprit.tpfoyer.Entities.Etudiant;
import tn.esprit.tpfoyer.Entities.EtudiantDTO;

import java.util.List;

public interface EtudiantServices {
    Etudiant ajouterEtudiant(Etudiant etudiant);
    List<Etudiant> afficherTousLesEtudiants();
    Etudiant afficherEtudiantParId(Long id);
    Etudiant modifierEtudiant(Etudiant etudiant);
    void supprimerEtudiant(Long id);

    EtudiantDTO afficherEtudiantDto(long id);

}