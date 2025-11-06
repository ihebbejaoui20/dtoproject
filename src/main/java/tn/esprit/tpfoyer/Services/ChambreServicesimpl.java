package tn.esprit.tpfoyer.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.Entities.Chambre;
import tn.esprit.tpfoyer.Repositories.ChambreRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChambreServicesimpl implements ChambreServices {
@Autowired
    private  ChambreRepository chambreRepository;

    @Override
    public Chambre ajouterChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public List<Chambre> afficherToutesLesChambres() {
        return chambreRepository.findAll();
    }

    @Override
    public Chambre afficherChambreParId(Long id) {
        return chambreRepository.findById(id).orElse(null);
    }

    @Override
    public Chambre modifierChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public void supprimerChambre(Long id) {
        chambreRepository.deleteById(id);
    }
}
