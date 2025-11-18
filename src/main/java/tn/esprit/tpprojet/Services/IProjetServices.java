package tn.esprit.tpprojet.Services;

import tn.esprit.tpprojet.Entities.Projet;
import tn.esprit.tpprojet.Entities.ProjetDTO;
import tn.esprit.tpprojet.Entities.ProjetDetail;
import tn.esprit.tpprojet.Entities.ProjetDetailDTO;

import java.util.List;

public interface IProjetServices {
Projet AjouterProjet(Projet projet);
List<Projet> afficherListeProjets();
Projet afficherProjetselonId(Long idProjet);
Projet modifierProjet(Projet projet);
void supprimerProjet(Long idProjet);

ProjetDTO afficherProjetDto(long idProjet);
void assignProjetdetailstoprojet(long idProjet, long idProjetDetail);
void assignprojettoequipe(long idequipe,long idProjet);
void assignprojetdetailtoprojet( Projet p, long idProjetDetail);
void desacprojetdetaildeprojet(long idProjet);
void desafcetprProjetFromAllEquipes(long idequipe , long projetId);
}
