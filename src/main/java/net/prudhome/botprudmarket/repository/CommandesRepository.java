package net.prudhome.botprudmarket.repository;

import net.prudhome.botprudmarket.entities.Commandes;
import net.prudhome.botprudmarket.enums.CommandStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/*public interface CommandesRepository extends JpaRepository<Commandes, Long> {
    // Compter le nombre de commandes selon un statut précis
    long countByStatus(CommandStatus status);

    // Compter les commandes validées mais pas encore livrées et payées
    @Query("SELECT COUNT(c) FROM Commandes c WHERE c.status = :statusValidee AND c.status <> :statusLivree")
    long countValidatedNotDelivered(@Param("statusValidee") CommandStatus statusValidee,
                                    @Param("statusLivree") CommandStatus statusLivree);
}*/
// Remplacement de Long par String ici
public interface CommandesRepository extends JpaRepository<Commandes, String> {

    long countByStatus(CommandStatus status);

    @Query("SELECT COUNT(c) FROM Commandes c WHERE c.status = :statusValidee AND c.status <> :statusLivree")
    long countValidatedNotDelivered(@Param("statusValidee") CommandStatus statusValidee,
                                    @Param("statusLivree") CommandStatus statusLivree);
}


