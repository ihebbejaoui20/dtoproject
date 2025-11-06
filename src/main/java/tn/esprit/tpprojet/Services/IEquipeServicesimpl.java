package tn.esprit.tpprojet.Services;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tpprojet.Entities.Equipe;
import tn.esprit.tpprojet.Entities.Projet;
import tn.esprit.tpprojet.Repositories.EquipeRepository;
import tn.esprit.tpprojet.Repositories.ProjetRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class IEquipeServicesimpl implements IEquipeServices {
    @Autowired
    private  EquipeRepository EquipeRepository;





    @Override
    public Equipe AjouterEquipe(Equipe equipe) {
        return EquipeRepository.save(equipe);
    }

    @Override
    public List<Equipe> afficherListeEquipe() {
        return EquipeRepository.findAll();
    }

    @Override
    public Equipe afficherEquipeselonId(Long IdEquipe) {
        return EquipeRepository.findById(IdEquipe).get();
    }

    @Override
    public Equipe modifierEquipe(Equipe equipe) {
        return EquipeRepository.save(equipe);
    }

    @Override
    public void supprimerEquipe(Long IdEquipe) {
        EquipeRepository.deleteById(IdEquipe);
    }
}
