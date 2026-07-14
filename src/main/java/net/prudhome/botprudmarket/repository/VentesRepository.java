package net.prudhome.botprudmarket.repository;

import net.prudhome.botprudmarket.entities.Ventes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

/*public interface VentesRepository extends JpaRepository<Ventes, Long> {
    // Calcule le Chiffre d'Affaires total (Quantité * Prix Vendu par le revendeur) depuis une date
    @Query("SELECT SUM(v.quantiteVendu * v.prixVendu) FROM Ventes v WHERE v.date >= :debut")
    Long calculateTotalRevenueSince(@Param("debut") LocalDateTime debut);

    // Classement complet : Retourne le revendeur et son chiffre d'affaires généré, trié par CA décroissant
    @Query("SELECT v.commandes.revendeur, SUM(v.quantiteVendu * v.prixVendu) as ca " +
            "FROM Ventes v " +
            "WHERE v.date >= :debut " +
            "GROUP BY v.commandes.revendeur " +
            "ORDER BY ca DESC")
    List<Object[]> rankRevendeursByRevenueSince(@Param("debut") LocalDateTime debut);
}
*/

// Remplacement de Long par String ici
public interface VentesRepository extends JpaRepository<Ventes, String> {

    // CORRECTION : Changer Long par Double ici
    @Query("SELECT SUM(v.quantiteVendu * v.prixVendu) FROM Ventes v WHERE v.date >= :debut")
    Double calculateTotalRevenueSince(@Param("debut") LocalDateTime debut);

    // CORRECTION : S'assurer que le calcul de l'agrégation dans le classement est traité en Double dans le Service
    @Query("SELECT v.commandes.revendeur, SUM(v.quantiteVendu * v.prixVendu) as ca " +
            "FROM Ventes v " +
            "WHERE v.date >= :debut " +
            "GROUP BY v.commandes.revendeur " +
            "ORDER BY ca DESC")
    List<Object[]> rankRevendeursByRevenueSince(@Param("debut") LocalDateTime debut);
}

