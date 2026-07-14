package net.prudhome.botprudmarket.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
/*@Entity
@NoArgsConstructor @AllArgsConstructor @Getter @Setter @Builder
public class Commissions {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date date;
    private int montant;
    @ManyToOne
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Revendeur revendeur;
    @OneToOne
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Commandes commandes;
}*/

@Entity
@Table(name = "commissions")
@NoArgsConstructor @AllArgsConstructor @Getter @Setter @Builder
public class Commissions {
    @Id
    @Column(name = "Id", length = 32)
    private String id; // Changé de Long à String, suppression de @GeneratedValue

    @Column(name = "Custom_Id", length = 32, nullable = false, unique = true)
    private String customId; // AJOUT : Absent de votre ancienne entité

    @Column(name = "Date", nullable = false)
    private java.time.LocalDateTime date; // Harmonisé avec LocalDateTime

    @Column(name = "Montant", nullable = false, columnDefinition = "DECIMAL(14,2)")
    private double montant;


    @ManyToOne
    @JoinColumn(name = "Revendeur_Id", nullable = false)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Revendeur revendeur;

    @OneToOne
    @JoinColumn(name = "Commandes_Id", nullable = false)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Commandes commandes;
}

