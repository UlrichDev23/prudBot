package net.prudhome.botprudmarket.repository;

import net.prudhome.botprudmarket.entities.Revendeur;
import org.springframework.data.jpa.repository.JpaRepository;
/*
public interface RevendeurRepository extends JpaRepository<Revendeur, Long> {
}*/
// Remplacement de Long par String ici
public interface RevendeurRepository extends JpaRepository<Revendeur, String> {
}
