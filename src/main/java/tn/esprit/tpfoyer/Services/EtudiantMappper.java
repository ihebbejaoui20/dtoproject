package tn.esprit.tpfoyer.Services;

import org.mapstruct.Mapper;
import tn.esprit.tpfoyer.Entities.Etudiant;
import tn.esprit.tpfoyer.Entities.EtudiantDTO;

@Mapper(componentModel = "spring")
public interface EtudiantMappper    {
    EtudiantDTO etudiantdto(Etudiant etudiant);
}
