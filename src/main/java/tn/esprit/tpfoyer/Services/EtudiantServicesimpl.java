package tn.esprit.tpfoyer.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.Entities.Etudiant;
import tn.esprit.tpfoyer.Repositories.EtudiantRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EtudiantServicesimpl implements EtudiantServices {
@Autowired
    private  EtudiantRepository etudiantRepository;

    @Override
    public Etudiant ajouterEtudiant(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    @Override
    public List<Etudiant> afficherTousLesEtudiants() {
        return etudiantRepository.findAll();
    }

    @Override
    public Etudiant afficherEtudiantParId(Long id) {
        return etudiantRepository.findById(id).orElse(null);
    }

    @Override
    public Etudiant modifierEtudiant(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    @Override
    public void supprimerEtudiant(Long id) {
        etudiantRepository.deleteById(id);
    }
}
