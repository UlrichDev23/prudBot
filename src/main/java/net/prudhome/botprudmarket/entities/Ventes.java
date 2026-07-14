package net.prudhome.botprudmarket.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

/*@Entity
@NoArgsConstructor @AllArgsConstructor @Getter @Setter @Builder
public class Ventes {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date date;
    private int quantiteVendu;
    private int prixVendu;
    private int prixFournisseurAuMomentDeLaVente;
    @ManyToOne
    private Produits produits;
    @ManyToOne
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Commandes commandes;
}*/
@Entity
@Table(name = "ventes")
@NoArgsConstructor @AllArgsConstructor @Getter @Setter @Builder
public class Ventes {
    @Id
    @Column(name = "Id", length = 32)
    private String id; // Changé de Long à String

    @Column(name = "Date", nullable = false)
    private java.time.LocalDateTime date; // Harmonisé avec le Repository

    @Column(name = "Quantite_Vendu", nullable = false)
    private int quantiteVendu;

    @Column(name = "Prix_Vendu", nullable = false, columnDefinition = "DECIMAL(14,2)")
    private double prixVendu;

    @Column(name = "Prix_Fournisseur_Au_Moment_De_La_Vente", nullable = false, columnDefinition = "DECIMAL(14,2)")
    private double prixFournisseurAuMomentDeLaVente;


    @ManyToOne
    @JoinColumn(name = "Produits_Id", nullable = false)
    private Produits produits;

    @ManyToOne
    @JoinColumn(name = "Commandes_Id", nullable = false)
    private Commandes commandes;
}

