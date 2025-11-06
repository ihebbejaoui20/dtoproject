package tn.esprit.tpprojet.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tpprojet.Entities.ProjetDetail;
import tn.esprit.tpprojet.Entities.ProjetDetailDTO;
import tn.esprit.tpprojet.Repositories.ProjetDetailRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class IProjetDetailServicesimpl implements IProjetDetailServices {

    private final ProjetDetailRepository projetDetailRepository;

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

    @Override
    public ProjetDetailDTO getProjetDetailDTO(Long idProjetDetail) {
        ProjetDetail projetDetail = projetDetailRepository.findById(idProjetDetail).get();
        return projetDetailDTO(projetDetail);
    }

    private ProjetDetailDTO projetDetailDTO(ProjetDetail projetDetail) {
        ProjetDetailDTO projetDetailDTO = new ProjetDetailDTO();
        projetDetailDTO.setTechnology(projetDetail.getTechnolgie());
        projetDetailDTO.setDescription(projetDetail.getDescription());
        return projetDetailDTO;
    }
}
