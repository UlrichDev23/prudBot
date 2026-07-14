package net.prudhome.botprudmarket.repository;

import net.prudhome.botprudmarket.entities.Commissions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

/*public interface CommissionsRepository extends JpaRepository<Commissions, Long> {
    // Somme directe et ultra rapide du champ montant stocké dans l'entité Commissions
    @Query("SELECT SUM(c.montant) FROM Commissions c WHERE c.date >= :debut")
    Long sumCommissionsSince(@Param("debut") LocalDateTime debut);
}*/

public interface CommissionsRepository extends JpaRepository<Commissions, String> {

    // CORRECTION : Doit impérativement retourner un Double
    @Query("SELECT SUM(c.montant) FROM Commissions c WHERE c.date >= :debut")
    Double sumCommissionsSince(@Param("debut") LocalDateTime debut);
}
