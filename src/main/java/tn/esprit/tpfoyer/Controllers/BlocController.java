package tn.esprit.tpfoyer.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.Entities.Bloc;
import tn.esprit.tpfoyer.Services.BlocServices;

import java.util.List;

@RestController
@RequestMapping("/bloc")
@AllArgsConstructor
public class BlocController {
@Autowired
    private  BlocServices blocServices;

    @PostMapping("/addBloc")
    public Bloc addBloc(@RequestBody Bloc bloc) {
        return blocServices.ajouterBloc(bloc);
    }

    @GetMapping("/getAllBlocs")
    public List<Bloc> getAllBlocs() {
        return blocServices.afficherListeBlocs();
    }

    @GetMapping("/getBlocById/{id}")
    public Bloc getBlocById(@PathVariable("id") Long idBloc) {
        return blocServices.afficherBlocSelonId(idBloc);
    }


    @PutMapping("/updateBloc")
    public Bloc updateBloc(@RequestBody Bloc bloc) {
        return blocServices.modifierBloc(bloc);
    }

    @DeleteMapping("/deleteBloc/{id}")
    public void deleteBloc(@PathVariable("id") Long idBloc) {
        blocServices.supprimerBloc(idBloc);
    }
}
