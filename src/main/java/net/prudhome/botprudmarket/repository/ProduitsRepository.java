package net.prudhome.botprudmarket.repository;

import net.prudhome.botprudmarket.entities.Produits;
import org.springframework.data.jpa.repository.JpaRepository;

/*public interface ProduitsRepository extends JpaRepository<Produits, Long> {
}*/

// Remplacement de Long par String ici
public interface ProduitsRepository extends JpaRepository<Produits, String> {
}

