package tn.esprit.tpfoyer.Services;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.Entities.Bloc;
import tn.esprit.tpfoyer.Entities.BlocDTO;
import tn.esprit.tpfoyer.Repositories.BlocRepository;
import tn.esprit.tpfoyer.Services.BlocServices;

import java.util.List;

@Service
@AllArgsConstructor
public class BlocServicesimpl implements BlocServices {
@Autowired
    private  BlocRepository blocRepository;

    @Override
    public Bloc ajouterBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public List<Bloc> afficherListeBlocs() {
        return blocRepository.findAll();
    }

    @Override
    public Bloc afficherBlocSelonId(Long idBloc) {
        return blocRepository.findById(idBloc).orElse(null);
    }

    @Override
    public Bloc modifierBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public void supprimerBloc(Long idBloc) {
        blocRepository.deleteById(idBloc);
    }

    @Override
    public BlocDTO getBlocDTO(Long idBloc) {
        Bloc bloc = blocRepository.findById(idBloc).get();
return blocDTO(bloc);
    }
    private BlocDTO blocDTO( Bloc bloc) {
         BlocDTO blocDTO = new BlocDTO();
        blocDTO.setNomBloc(bloc.getNomBloc());
        blocDTO.setCapaciteBloc(bloc.getCapaciteBloc());
        return blocDTO;
    }
}
