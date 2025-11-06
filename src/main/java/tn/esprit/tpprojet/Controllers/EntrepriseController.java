package tn.esprit.tpprojet.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpprojet.Entities.Entreprise;
import tn.esprit.tpprojet.Services.IEntreprisesServices;

import java.util.List;

@RestController
@RequestMapping("/Entreprise")
@AllArgsConstructor
public class EntrepriseController {
@Autowired
    private  IEntreprisesServices entrepriseServices;

    @PostMapping("/addEntreprise")
    public Entreprise addEntreprise(@RequestBody Entreprise entreprise) {
        return entrepriseServices.AjouterEntreprise(entreprise);
    }

    @GetMapping("/getAllEntreprises")
    public List<Entreprise> getAllEntreprises() {
        return entrepriseServices.afficherListeEntreprises();
    }

    @GetMapping("/getEntrepriseById/{id}")
    public Entreprise getEntrepriseById(@PathVariable("id") long idEntreprise) {
        return entrepriseServices.afficherEntrepriseSelonId(idEntreprise);
    }

    @PutMapping("/updateEntreprise")
    public Entreprise updateEntreprise(@RequestBody Entreprise entreprise) {
        return entrepriseServices.modifierEntreprise(entreprise);
    }

    @DeleteMapping("/deleteEntreprise/{id}")
    public void deleteEntreprise(@PathVariable("id") long idEntreprise) {
        entrepriseServices.supprimerEntreprise(idEntreprise);
    }
}
