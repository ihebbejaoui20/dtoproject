package tn.esprit.tpprojet.Services;

import tn.esprit.tpprojet.Entities.Projet;

import java.util.List;

public interface IProjetServices {
Projet AjouterProjet(Projet projet);
List<Projet> afficherListeProjets();
Projet afficherProjetselonId(Long idProjet);
 Projet modifierProjet(Projet projet);
void supprimerProjet(Long idProjet);


}
