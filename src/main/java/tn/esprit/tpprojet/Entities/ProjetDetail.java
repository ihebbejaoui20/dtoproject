package tn.esprit.tpprojet.Entities;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Entity
@FieldDefaults(level= AccessLevel.PRIVATE) //lombok pour faciliter le codage des entites
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
//@RequiredArgsConstructor// kn theb cons sur un atribut specifiq
@EqualsAndHashCode
public class ProjetDetail {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)

    long id;
    String description;
    String technolgie;
    long cout;
    LocalDate dateDebut;
    @OneToOne(mappedBy = "projetDetail")
    Projet projet;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTechnolgie() {
        return technolgie;
    }

    public void setTechnolgie(String technolgie) {
        this.technolgie = technolgie;
    }

    public long getCout() {
        return cout;
    }

    public void setCout(long cout) {
        this.cout = cout;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Projet getProjet() {
        return projet;
    }

    public void setProjet(Projet projet) {
        this.projet = projet;
    }
}
