package tn.esprit.tpprojet.Entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.boot.autoconfigure.web.WebProperties;

import java.util.Set;

@Entity
@FieldDefaults(level=AccessLevel.PRIVATE) //lombok pour faciliter le codage des entites
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
//@RequiredArgsConstructor// kn theb cons sur un atribut specifiq
@EqualsAndHashCode
public class Entreprise {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    long idEntreprise;
    String nom;
    String prenom;
    @OneToMany
    Set<Equipe> equipes  ;

    public long getIdEntreprise() {
        return idEntreprise;
    }

    public void setIdEntreprise(long idEntreprise) {
        this.idEntreprise = idEntreprise;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Set<Equipe> getEquipes() {
        return equipes;
    }

    public void setEquipes(Set<Equipe> equipes) {
        this.equipes = equipes;
    }
}
