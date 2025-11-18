package tn.esprit.tpprojet.Services;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tpprojet.Entities.Equipe;
import tn.esprit.tpprojet.Entities.Projet;
import tn.esprit.tpprojet.Entities.ProjetDTO;
import tn.esprit.tpprojet.Entities.ProjetDetail;
import tn.esprit.tpprojet.Repositories.EquipeRepository;
import tn.esprit.tpprojet.Repositories.ProjetDetailRepository;
import tn.esprit.tpprojet.Repositories.ProjetRepository;

import java.util.List;

@Service
@AllArgsConstructor

public class ProjetServicesImpl implements IProjetServices {
    @Autowired
    private  ProjetRepository projetRepository;
    @Autowired
    private ProjectMapper projectMapper;
    @Autowired
    private ProjetDetailRepository projetDetailRepository;
@Autowired
private EquipeRepository equipeRepository;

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
/// dto autoomatiq
    @Override
    public ProjetDTO afficherProjetDto(long IdProjet) {
        Projet projet= projetRepository.findById(IdProjet).get();
        return projectMapper.projetDTO(projet);
    }

    @Override
    public void assignProjetdetailstoprojet(long idProjet, long idProjetDetail) {
        Projet projet= projetRepository.findById(idProjet).get();
        ProjetDetail projetDetail= projetDetailRepository.findById(idProjetDetail).get();
        //affecter projetdetail fils a projet pere
        projet.setProjetDetail(projetDetail);
        projetRepository.save(projet);
    }

    @Override
    public void assignprojettoequipe(long idequipe, long idProjet) {
        Projet projet= projetRepository.findById(idProjet).get();
Equipe equipe= equipeRepository.findById(idProjet).get();
//afecter projet fils au pere equipe
        equipe.getProjets().add(projet);
        equipeRepository.save(equipe);
    }

    @Override
    public void assignprojetdetailtoprojet(Projet p, long idProjetDetail) {
        ProjetDetail projetDetail = projetDetailRepository.findById(idProjetDetail).get();
        p.setProjetDetail(projetDetail);
        projetRepository.save(p);
    }


    @Override
    public void desacprojetdetaildeprojet(long idProjet) {
        Projet projet = projetRepository.findById(idProjet).orElse(null);
        if (projet != null) {
            projet.setProjetDetail(null);
            projetRepository.save(projet);
        }
    }

    @Override
    public void desafcetprProjetFromAllEquipes(long equipeId, long projetId) {
        Projet projet = projetRepository.findById(projetId).orElse(null);
        Equipe equipe = equipeRepository.findById(equipeId).orElse(null);

        equipe.getProjets().remove(projet);
        equipeRepository.save(equipe);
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
