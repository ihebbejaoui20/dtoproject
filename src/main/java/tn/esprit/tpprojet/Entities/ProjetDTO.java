package tn.esprit.tpprojet.Entities;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProjetDTO {
    String libelle;
    public String getLibelle() {
        return libelle;

    }
    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }
}
