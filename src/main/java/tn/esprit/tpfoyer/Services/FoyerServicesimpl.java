package tn.esprit.tpfoyer.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.Entities.Foyer;
import tn.esprit.tpfoyer.Repositories.FoyerRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FoyerServicesimpl implements FoyerServices {
@Autowired
    private  FoyerRepository foyerRepository;

    @Override
    public Foyer ajouterFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    @Override
    public List<Foyer> afficherTousLesFoyers() {
        return foyerRepository.findAll();
    }

    @Override
    public Foyer afficherFoyerParId(Long id) {
        return foyerRepository.findById(id).orElse(null);
    }

    @Override
    public Foyer modifierFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    @Override
    public void supprimerFoyer(Long id) {
        foyerRepository.deleteById(id);
    }
}
