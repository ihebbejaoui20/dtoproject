package tn.esprit.tpfoyer.Services;

import tn.esprit.tpfoyer.Entities.Chambre;
import java.util.List;

public interface ChambreServices {
    Chambre ajouterChambre(Chambre chambre);
    List<Chambre> afficherToutesLesChambres();
    Chambre afficherChambreParId(Long id);
    Chambre modifierChambre(Chambre chambre);
    void supprimerChambre(Long id);
}
