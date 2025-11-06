package tn.esprit.tpprojet.Services;

import tn.esprit.tpprojet.Entities.Entreprise;
import java.util.List;

public interface IEntreprisesServices {

    Entreprise AjouterEntreprise(Entreprise entreprise);
    List<Entreprise> afficherListeEntreprises();
    Entreprise afficherEntrepriseSelonId(Long idEntreprise);
    Entreprise modifierEntreprise(Entreprise entreprise);
    void supprimerEntreprise(Long idEntreprise);

}
