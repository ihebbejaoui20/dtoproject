package tn.esprit.tpprojet.Controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpprojet.Entities.Projet;
import tn.esprit.tpprojet.Entities.ProjetDTO;
import tn.esprit.tpprojet.Services.IProjetServices;

import java.util.List;

@RestController
@RequestMapping("/Projet")
@Tag(name="gestion projet")
@AllArgsConstructor

public class ProjetRestController {
    @Autowired
   private  IProjetServices projetService;
    @Operation(description = "ajout des projet")
   @PostMapping("/addProjet")
   Projet addProjet(@RequestBody Projet projet){
       return projetService.AjouterProjet(projet);
   }

    @GetMapping("/getAllProjets")
    List<Projet> getAllProjets() {
        return projetService.afficherListeProjets();
    }

    @GetMapping("/GetProjetsByID/{idP}")
    ProjetDTO getProjetByID (@PathVariable("idP") long IdProjet){
        return projetService.afficherProjetDto(IdProjet);
    }

    @PutMapping("/updateProjet")
    Projet updateProjet(@RequestBody Projet projet){
        return projetService.modifierProjet(projet);
    }
    @DeleteMapping("/deleteProjet/{idP}")
    void deleteProjet(@PathVariable("idP") long IdProjet){
       projetService.supprimerProjet(IdProjet);
    }
}
