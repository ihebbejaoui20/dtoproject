package tn.esprit.tpfoyer.Controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.Entities.Chambre;
import tn.esprit.tpfoyer.Services.ChambreServices;

import java.util.List;

@RestController
@RequestMapping("/chambres")
@RequiredArgsConstructor
public class ChambreController {
@Autowired
    private  ChambreServices chambreService;

    @PostMapping("/add")
    public Chambre ajouterChambre(@RequestBody Chambre chambre) {
        return chambreService.ajouterChambre(chambre);
    }

    @GetMapping("/all")
    public List<Chambre> afficherToutesLesChambres() {
        return chambreService.afficherToutesLesChambres();
    }

    @GetMapping("/{id}")
    public Chambre afficherChambreParId(@PathVariable Long id) {
        return chambreService.afficherChambreParId(id);
    }

    @PutMapping("/update")
    public Chambre modifierChambre(@RequestBody Chambre chambre) {
        return chambreService.modifierChambre(chambre);
    }

    @DeleteMapping("/delete/{id}")
    public void supprimerChambre(@PathVariable Long id) {
        chambreService.supprimerChambre(id);
    }
}
