package tn.esprit.tpfoyer.Entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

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
public class Bloc {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)

    long idBloc;
    String nomBloc;
    long capaciteBloc;
@ManyToOne
    Foyer foyer;
@OneToMany(mappedBy = "b")
Set<Chambre> chmpr;

    public long getIdBloc() {
        return idBloc;
    }

    public void setIdBloc(long idBloc) {
        this.idBloc = idBloc;
    }

    public String getNomBloc() {
        return nomBloc;
    }

    public void setNomBloc(String nomBloc) {
        this.nomBloc = nomBloc;
    }

    public long getCapaciteBloc() {
        return capaciteBloc;
    }

    public void setCapaciteBloc(long capaciteBloc) {
        this.capaciteBloc = capaciteBloc;
    }

    public Foyer getFoyer() {
        return foyer;
    }

    public void setFoyer(Foyer foyer) {
        this.foyer = foyer;
    }

    public Set<Chambre> getChmpr() {
        return chmpr;
    }

    public void setChmpr(Set<Chambre> chmpr) {
        this.chmpr = chmpr;
    }
}
