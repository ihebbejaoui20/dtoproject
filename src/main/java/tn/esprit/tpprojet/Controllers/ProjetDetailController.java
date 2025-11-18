package tn.esprit.tpprojet.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpprojet.Entities.ProjetDetail;
import tn.esprit.tpprojet.Entities.ProjetDetailDTO;
import tn.esprit.tpprojet.Services.IProjetDetailServices;

import java.util.List;

@RestController
@RequestMapping("/projetDetail")
@AllArgsConstructor
public class ProjetDetailController {
@Autowired
    private  IProjetDetailServices projetDetailServices;

    @PostMapping("/addProjetDetail")
    public ProjetDetail addProjetDetail(@RequestBody ProjetDetail projetDetail) {
        return projetDetailServices.ajouterProjetDetail(projetDetail);
    }

    // 📋 Récupérer tous les projets detail
    @GetMapping("/getAllProjetDetails")
    public List<ProjetDetail> getAllProjetDetails() {
        return projetDetailServices.afficherListeProjetDetails();
    }

    // 🔍 Récupérer un projet detail par son ID dto
    @GetMapping("/getProjetDetailById/{id}")
    public ProjetDetailDTO getProjetDetailById(@PathVariable("id") Long idProjetDetail) {
        return projetDetailServices.getProjetDetailDTO(idProjetDetail);
    }

    // ✏️ Modifier un projet detail
    @PutMapping("/updateProjetDetail")
    public ProjetDetail updateProjetDetail(@RequestBody ProjetDetail projetDetail) {
        return projetDetailServices.modifierProjetDetail(projetDetail);
    }

    // ❌ Supprimer un projet detail
    @DeleteMapping("/deleteProjetDetail/{id}")
    public void deleteProjetDetail(@PathVariable("id") Long idProjetDetail) {
        projetDetailServices.supprimerProjetDetail(idProjetDetail);
    }
}
