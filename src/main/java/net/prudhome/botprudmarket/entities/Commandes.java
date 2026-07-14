package net.prudhome.botprudmarket.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;
import net.prudhome.botprudmarket.enums.CommandStatus;

import java.util.Date;
import java.util.List;
/*
@Entity
@NoArgsConstructor @AllArgsConstructor @Getter @Setter @Builder
public class Commandes {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date date;
    @Enumerated(EnumType.STRING)
    private CommandStatus status;
    @ManyToOne
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Revendeur revendeur;
    @OneToMany(mappedBy = "commandes")
    private List<Ventes> ventes;
    @OneToOne(mappedBy = "commandes")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Commissions commissions;
}
*/

@Entity
@Table(name = "commandes")
@NoArgsConstructor @AllArgsConstructor @Getter @Setter @Builder
public class Commandes {
    @Id
    @Column(name = "Id", length = 32)
    private String id; // Changé de Long à String, suppression de @GeneratedValue

    @Column(name = "Custom_Id", length = 32, nullable = false, unique = true)
    private String customId; // AJOUT : Absent de votre ancienne entité

    @Column(name = "Date", nullable = false)
    private java.time.LocalDateTime date; // Harmonisé avec l'utilisation moderne de LocalDateTime

    @Column(name = "Status", length = 64, nullable = false)
    @Enumerated(EnumType.STRING)
    private CommandStatus status;

    @ManyToOne
    @JoinColumn(name = "Revendeur_Id", nullable = false)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Revendeur revendeur;

    @OneToMany(mappedBy = "commandes")
    private List<Ventes> ventes;

    @OneToOne(mappedBy = "commandes")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Commissions commissions;
}
