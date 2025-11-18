package tn.esprit.tpprojet.Entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.HashSet;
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
public class Projet {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)

    long id;
    String nom;
    @Enumerated(EnumType.STRING)
    TypeProjet typeProjet;
    @OneToOne(cascade = CascadeType.ALL)
      ProjetDetail projetDetail;
    @ManyToMany(mappedBy = "projets")
    Set<Equipe> equipes=new HashSet<>();
}
