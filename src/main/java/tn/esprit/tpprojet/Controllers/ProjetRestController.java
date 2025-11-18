package tn.esprit.tpprojet.Controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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

    @Operation(description = "Affecter un Projet à une Équipe")
    @PutMapping("/{idProjet}/assignToEquipe/{idEquipe}")
    public ResponseEntity<String> assignProjetToEquipe(
            @PathVariable("idProjet") long idProjet,
            @PathVariable("idEquipe") long idEquipe) {

        try {
            projetService.assignprojettoequipe(idEquipe, idProjet);
            return ResponseEntity.ok("Projet affecté à l'équipe avec succès !");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur lors de l'affectation : " + e.getMessage());
        }
    }
    @PutMapping("/assignProjetDetail/{idProjetDetail}")
    public String assignProjetDetailToProjet(@RequestBody Projet projet,
                                             @PathVariable long idProjetDetail) {
        projetService.assignprojetdetailtoprojet(projet, idProjetDetail);
        return " Le ProjetDetail d'ID " + idProjetDetail +
                " a été affecté au Projet '" + projet.getNom() + "' avec succès.";
    }


    @Operation(description = "Affecter un ProjetDetail à un Projet")
    @PutMapping("/{idProjet}/assignProjetDetail/{idProjetDetail}")
    public ResponseEntity<String> assignProjetDetailToProjet(
            @PathVariable("idProjet") long idProjet,
            @PathVariable("idProjetDetail") long idProjetDetail) {

        try {
            projetService.assignProjetdetailstoprojet(idProjet, idProjetDetail);
            return ResponseEntity.ok("ProjetDetail affecté au Projet avec succès !");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur lors de l'affectation : " + e.getMessage());
        }
    }
    @PutMapping("/desaffecterProjetDeEquipe/{equipeId}/{projetId}")
    public void  desaffecterProjetDeEquipe(
            @PathVariable long equipeId,
            @PathVariable long projetId) {

        projetService.desafcetprProjetFromAllEquipes(equipeId, projetId);
    }
    @PutMapping("/desaffecterProjetDetail/{idProjet}")
    public void desaffecterProjetDetail(@PathVariable long idProjet) {
        projetService.desacprojetdetaildeprojet(idProjet);
    }

}
