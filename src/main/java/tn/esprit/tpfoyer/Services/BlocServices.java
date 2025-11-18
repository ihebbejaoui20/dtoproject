package tn.esprit.tpfoyer.Services;

import tn.esprit.tpfoyer.Entities.Bloc;
import tn.esprit.tpfoyer.Entities.BlocDTO;

import java.util.List;

public interface BlocServices {

    Bloc ajouterBloc(Bloc bloc);
    List<Bloc> afficherListeBlocs();
    Bloc afficherBlocSelonId(Long idBloc);
    Bloc modifierBloc(Bloc bloc);
    void supprimerBloc(Long idBloc);

    BlocDTO getBlocDTO(Long idBloc);

}
