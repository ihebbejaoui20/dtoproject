package tn.esprit.tpfoyer.Entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Date;
import java.util.Set;

@Entity
@FieldDefaults(level= AccessLevel.PRIVATE) //lombok pour faciliter le codage des entites
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
//@RequiredArgsConstructor// kn theb cons sur un atribut specifiq
@EqualsAndHashCode
public class Reservation {
    @Id
    String idReservation;
    Date anneUniversitaire;
    Boolean estValide;
@ManyToMany
Set<Etudiant> etudiants;

    public String getIdReservation() {
        return idReservation;
    }

    public void setIdReservation(String idReservation) {
        this.idReservation = idReservation;
    }

    public Date getAnneUniversitaire() {
        return anneUniversitaire;
    }

    public void setAnneUniversitaire(Date anneUniversitaire) {
        this.anneUniversitaire = anneUniversitaire;
    }

    public Boolean getEstValide() {
        return estValide;
    }

    public void setEstValide(Boolean estValide) {
        this.estValide = estValide;
    }

    public Set<Etudiant> getEtudiants() {
        return etudiants;
    }

    public void setEtudiants(Set<Etudiant> etudiants) {
        this.etudiants = etudiants;
    }
}
