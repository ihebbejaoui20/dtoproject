package tn.esprit.tpfoyer.Controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.Entities.Foyer;
import tn.esprit.tpfoyer.Services.FoyerServices;

import java.util.List;

@RestController
@RequestMapping("/foyers")
@RequiredArgsConstructor
public class FoyerController {
@Autowired
    private  FoyerServices foyerService;

    @PostMapping("/add")
    public Foyer ajouterFoyer(@RequestBody Foyer foyer) {
        return foyerService.ajouterFoyer(foyer);
    }

    @GetMapping("/all")
    public List<Foyer> afficherTousLesFoyers() {
        return foyerService.afficherTousLesFoyers();
    }

    @GetMapping("/{id}")
    public Foyer afficherFoyerParId(@PathVariable Long id) {
        return foyerService.afficherFoyerParId(id);
    }

    @PutMapping("/update")
    public Foyer modifierFoyer(@RequestBody Foyer foyer) {
        return foyerService.modifierFoyer(foyer);
    }

    @DeleteMapping("/delete/{id}")
    public void supprimerFoyer(@PathVariable Long id) {
        foyerService.supprimerFoyer(id);
    }
}
