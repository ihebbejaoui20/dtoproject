package tn.esprit.tpprojet.Services;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tpprojet.Entities.Entreprise;
import tn.esprit.tpprojet.Repositories.EntrepriseRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class IEntrepriseServicesimpl implements IEntreprisesServices {

    //private final EntrepriseRepository entrepriseRepository;
    @Autowired
    private  EntrepriseRepository repo;
/*
    public void  setRepository(EntrepriseRepository repo) {
        this.repo = repo;
    }*/

    @Override
    public Entreprise AjouterEntreprise(Entreprise entreprise) {
        return repo.save(entreprise);
    }

    @Override
    public List<Entreprise> afficherListeEntreprises() {
        return repo.findAll();
    }

    @Override
    public Entreprise afficherEntrepriseSelonId(Long idEntreprise) {
        return repo.findById(idEntreprise).orElse(null);
    }

    @Override
    public Entreprise modifierEntreprise(Entreprise entreprise) {
        return repo.save(entreprise);
    }

    @Override
    public void supprimerEntreprise(Long idEntreprise) {
        repo.deleteById(idEntreprise);
    }
}
