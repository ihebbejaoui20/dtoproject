package tn.esprit.tpprojet.Services;

import tn.esprit.tpprojet.Entities.Equipe;

import java.util.List;

public interface IEquipeServices  {
        Equipe AjouterEquipe(Equipe equipe);
        List<Equipe> afficherListeEquipe();
        Equipe afficherEquipeselonId(Long IdEquipe);
        Equipe modifierEquipe(Equipe equipe);
        void supprimerEquipe(Long IdEquipe);


    }


