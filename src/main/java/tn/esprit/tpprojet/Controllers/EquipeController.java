package tn.esprit.tpprojet.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpprojet.Entities.Equipe;
import tn.esprit.tpprojet.Entities.Projet;
import tn.esprit.tpprojet.Services.IEquipeServices;

import java.util.List;

@RestController
@RequestMapping("/Equipe")
@AllArgsConstructor
public class EquipeController {
    @Autowired
private  IEquipeServices equipeServices;
    @PostMapping("/addEquipe")
    Equipe addEquipe(@RequestBody Equipe equipe){
        return equipeServices.AjouterEquipe(equipe);
    }

    @GetMapping("/getAllEquipe")
    List<Equipe> getAllEquipe() {
        return equipeServices.afficherListeEquipe();
    }

    @GetMapping("/GetEquipeByID/{idP}")
    Equipe getEquipeByID (@PathVariable("idP") long IdEquipe){
        return equipeServices.afficherEquipeselonId(IdEquipe);
    }

    @PutMapping("/updateEquipe")
    Equipe updateEquipe(@RequestBody Equipe equipe){
        return equipeServices.modifierEquipe(equipe);
    }
    @DeleteMapping("/deleteEquipe/{idP}")
    void deleteEquipe(@PathVariable("idP") long IdEquipe){
        equipeServices.supprimerEquipe(IdEquipe);
    }
}
