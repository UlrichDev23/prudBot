package net.prudhome.botprudmarket.service;

import net.prudhome.botprudmarket.entities.Revendeur;

import java.util.Map;
/*
public interface StatistiqueService {
    long getChiffreAffairesMoisEnCours();
    Revendeur getMeilleurRevendeurDuMois();
    Map<String, Long> getClassementRevendeursMoisEnCours();
    long getCommissionTotaleSemaineEnCours();
    long countCommandesCreees();
    long countCommandesValideesNonLivrees();
}
*/

public interface StatistiqueService {
    double getChiffreAffairesMoisEnCours(); // Long -> double
    Revendeur getMeilleurRevendeurDuMois();
    Map<String, Double> getClassementRevendeursMoisEnCours(); // Long -> Double
    double getCommissionTotaleSemaineEnCours(); // Long -> double
    long countCommandesCreees();
    long countCommandesValideesNonLivrees();
}
