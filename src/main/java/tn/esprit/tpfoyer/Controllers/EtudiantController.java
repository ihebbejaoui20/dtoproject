package tn.esprit.tpfoyer.Controllers;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.Entities.Etudiant;
import tn.esprit.tpfoyer.Entities.EtudiantDTO;
import tn.esprit.tpfoyer.Services.EtudiantServices;
import tn.esprit.tpfoyer.Services.EtudiantServices;

import java.util.List;

@RestController
@RequestMapping("/etudiants")
@RequiredArgsConstructor
@Tag(name="gestion etudiant")

public class EtudiantController {
@Autowired
    private  EtudiantServices etudiantService;

    @PostMapping("/add")
    public Etudiant ajouterEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantService.ajouterEtudiant(etudiant);
    }

    @GetMapping("/all")
    public List<Etudiant> afficherTousLesEtudiants() {
        return etudiantService.afficherTousLesEtudiants();
    }

    @GetMapping("/{id}")
    public EtudiantDTO afficherEtudiantParId(@PathVariable Long id) {
        return etudiantService.afficherEtudiantDto(id);
    }

    @PutMapping("/update")
    public Etudiant modifierEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantService.modifierEtudiant(etudiant);
    }

    @DeleteMapping("/delete/{id}")
    public void supprimerEtudiant(@PathVariable Long id) {
        etudiantService.supprimerEtudiant(id);
    }
}
