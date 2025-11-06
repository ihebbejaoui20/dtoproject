package tn.esprit.tpprojet.Services;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tpprojet.Entities.ProjetDetail;
import tn.esprit.tpprojet.Repositories.ProjetDetailRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class IProjetDetailServicesimpl implements IProjetDetailServices {
@Autowired
    private ProjetDetailRepository projetDetailRepository;

    @Override
    public ProjetDetail ajouterProjetDetail(ProjetDetail projetDetail) {
        return projetDetailRepository.save(projetDetail);
    }

    @Override
    public List<ProjetDetail> afficherListeProjetDetails() {
        return projetDetailRepository.findAll();
    }

    @Override
    public ProjetDetail afficherProjetDetailSelonId(Long idProjetDetail) {
        return projetDetailRepository.findById(idProjetDetail).orElse(null);
    }

    @Override
    public ProjetDetail modifierProjetDetail(ProjetDetail projetDetail) {
        return projetDetailRepository.save(projetDetail);
    }

    @Override
    public void supprimerProjetDetail(Long idProjetDetail) {
        projetDetailRepository.deleteById(idProjetDetail);
    }
}
