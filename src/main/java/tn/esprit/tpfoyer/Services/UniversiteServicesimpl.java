package tn.esprit.tpfoyer.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.Entities.Universite;
import tn.esprit.tpfoyer.Repositories.UniversiteRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UniversiteServicesimpl implements UniversiteServices {
@Autowired
    private  UniversiteRepository universiteRepository;

    @Override
    public Universite ajouterUniversite(Universite universite) {
        return universiteRepository.save(universite);
    }

    @Override
    public List<Universite> afficherToutesLesUniversites() {
        return universiteRepository.findAll();
    }

    @Override
    public Universite afficherUniversiteParId(Long id) {
        return universiteRepository.findById(id).orElse(null);
    }

    @Override
    public Universite modifierUniversite(Universite universite) {
        return universiteRepository.save(universite);
    }

    @Override
    public void supprimerUniversite(Long id) {
        universiteRepository.deleteById(id);
    }
}
