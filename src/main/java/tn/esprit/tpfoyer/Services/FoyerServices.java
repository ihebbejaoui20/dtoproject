package tn.esprit.tpfoyer.Services;

import tn.esprit.tpfoyer.Entities.Foyer;
import java.util.List;

public interface FoyerServices {
    Foyer ajouterFoyer(Foyer foyer);
    List<Foyer> afficherTousLesFoyers();
    Foyer afficherFoyerParId(Long id);
    Foyer modifierFoyer(Foyer foyer);
    void supprimerFoyer(Long id);
}
