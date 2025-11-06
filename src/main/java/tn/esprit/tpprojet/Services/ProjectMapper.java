package tn.esprit.tpprojet.Services;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.tpprojet.Entities.Projet;
import tn.esprit.tpprojet.Entities.ProjetDTO;

@Mapper (componentModel = "spring")
public interface ProjectMapper {
@Mapping(target ="libelle",source = "nom")
    ProjetDTO projetDTO(Projet projet);

}
