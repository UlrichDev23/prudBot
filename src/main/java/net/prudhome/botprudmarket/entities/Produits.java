package net.prudhome.botprudmarket.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

/*@Entity
@NoArgsConstructor @AllArgsConstructor @Getter @Setter @Builder
public class Produits {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String description;
    private int stock;
    private int prixFournisseur;
    @OneToMany(mappedBy = "produits")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private List<Ventes> ventes;
}*/

@Entity
@Table(name = "produits")
@NoArgsConstructor @AllArgsConstructor @Getter @Setter @Builder
public class Produits {
    @Id
    @Column(name = "Id", length = 32)
    private String id; // Changé de Long à String, suppression de @GeneratedValue

    @Column(name = "Custom_Id", length = 32, nullable = false, unique = true)
    private String customId; // AJOUT : Absent de votre ancienne entité

    @Column(name = "Nom", nullable = false)
    private String nom;

    @Column(name = "Description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "Stock", nullable = false)
    private int stock;

    @Column(name = "Prix_Fournisseur", nullable = false, columnDefinition = "DECIMAL(14,2)")
    private double prixFournisseur;


    @OneToMany(mappedBy = "produits")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private List<Ventes> ventes;
}

