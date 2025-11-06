package tn.esprit.tpprojet.Services;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tpprojet.Entities.Projet;
import tn.esprit.tpprojet.Entities.ProjetDTO;
import tn.esprit.tpprojet.Repositories.ProjetRepository;

import java.util.List;

@Service
@AllArgsConstructor

public class ProjetServicesImpl implements IProjetServices {
    @Autowired
    private  ProjetRepository projetRepository;
    @Autowired
    private ProjectMapper projectMapper;


    @Override
    public Projet AjouterProjet(Projet projet) {
        return projetRepository.save(projet);
    }

    @Override
    public List<Projet> afficherListeProjets() {
        return projetRepository.findAll();
    }

    @Override
    public Projet afficherProjetselonId(Long idProjet) {
        return projetRepository.findById(idProjet).get();
    }

    @Override
    public ProjetDTO afficherProjetDto(long IdProjet) {
        Projet projet= projetRepository.findById(IdProjet).get();
        return projectMapper.projetDTO(projet);
    }

    @Override
    public Projet modifierProjet(Projet projet) {
        return projetRepository.save(projet);
    }

    @Override
    public void supprimerProjet(Long IdProjet) {
projetRepository.deleteById(IdProjet);
    }
}
