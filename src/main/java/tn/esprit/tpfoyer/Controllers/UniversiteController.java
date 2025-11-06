package tn.esprit.tpfoyer.Controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.Entities.Universite;
import tn.esprit.tpfoyer.Services.UniversiteServices;

import java.util.List;

@RestController
@RequestMapping("/universites")
@RequiredArgsConstructor
public class UniversiteController {
@Autowired
    private  UniversiteServices universiteService;

    @PostMapping("/add")
    public Universite ajouterUniversite(@RequestBody Universite universite) {
        return universiteService.ajouterUniversite(universite);
    }

    @GetMapping("/all")
    public List<Universite> afficherToutesLesUniversites() {
        return universiteService.afficherToutesLesUniversites();
    }

    @GetMapping("/{id}")
    public Universite afficherUniversiteParId(@PathVariable Long id) {
        return universiteService.afficherUniversiteParId(id);
    }

    @PutMapping("/update")
    public Universite modifierUniversite(@RequestBody Universite universite) {
        return universiteService.modifierUniversite(universite);
    }

    @DeleteMapping("/delete/{id}")
    public void supprimerUniversite(@PathVariable Long id) {
        universiteService.supprimerUniversite(id);
    }
}
