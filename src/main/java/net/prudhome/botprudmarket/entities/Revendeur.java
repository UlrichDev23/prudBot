package net.prudhome.botprudmarket.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
/*
@Entity
@NoArgsConstructor @AllArgsConstructor @Getter @Setter @Builder
public class Revendeur {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private int telephone;
    @OneToMany(mappedBy = "revendeur")
    private List<Commandes> commandes;
    @OneToMany(mappedBy = "revendeur")
    private List<Commissions> commissions;

}*/

@Entity
@Table(name = "revendeur")
@NoArgsConstructor @AllArgsConstructor @Getter @Setter @Builder
public class Revendeur {
    @Id
    @Column(name = "Id", length = 32)
    private String id;

    @Column(name = "Nom", nullable = false)
    private String nom;

    @Column(name = "Email")
    private String email;

    @Column(name = "Telephone")
    private String telephone;

    @OneToMany(mappedBy = "revendeur")
    @com.fasterxml.jackson.annotation.JsonIgnore // AJOUT : Empêche la sérialisation des commandes
    private List<Commandes> commandes;

    @OneToMany(mappedBy = "revendeur")
    @com.fasterxml.jackson.annotation.JsonIgnore // AJOUT : Empêche la sérialisation des commissions
    private List<Commissions> commissions;
}
