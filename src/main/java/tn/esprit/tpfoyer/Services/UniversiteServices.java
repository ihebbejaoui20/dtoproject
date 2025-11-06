package tn.esprit.tpfoyer.Services;

import tn.esprit.tpfoyer.Entities.Universite;
import java.util.List;

public interface UniversiteServices {
    Universite ajouterUniversite(Universite universite);
    List<Universite> afficherToutesLesUniversites();
    Universite afficherUniversiteParId(Long id);
    Universite modifierUniversite(Universite universite);
    void supprimerUniversite(Long id);
}
