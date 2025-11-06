package tn.esprit.tpprojet.Services;

import tn.esprit.tpprojet.Entities.ProjetDetail;
import tn.esprit.tpprojet.Entities.ProjetDetailDTO;

import java.util.List;

public interface IProjetDetailServices {

    ProjetDetail ajouterProjetDetail(ProjetDetail projetDetail);
    List<ProjetDetail> afficherListeProjetDetails();
    ProjetDetail afficherProjetDetailSelonId(Long idProjetDetail);
    ProjetDetail modifierProjetDetail(ProjetDetail projetDetail);
    void supprimerProjetDetail(Long idProjetDetail);

    ProjetDetailDTO getProjetDetailDTO(Long idProjetDetail);
}
