package net.prudhome.botprudmarket.web;

import lombok.RequiredArgsConstructor;
import net.prudhome.botprudmarket.entities.Revendeur;
import net.prudhome.botprudmarket.service.StatistiqueService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
/*
@RestController
@RequestMapping("/api/stats")
@RequiredArgsConstructor
public class StatistiqueRestController {

    private final StatistiqueService statistiqueService;

    // 1. Chiffre d'affaires total du mois en cours
    @GetMapping("/chiffre-affaires-mois")
    public ResponseEntity<Long> getChiffreAffairesMois() {
        return ResponseEntity.ok(statistiqueService.getChiffreAffairesMoisEnCours());
    }

    // 2. Revendeur qui a généré le plus de ventes ce mois-ci
    @GetMapping("/meilleur-revendeur")
    public ResponseEntity<Revendeur> getMeilleurRevendeur() {
        Revendeur revendeur = statistiqueService.getMeilleurRevendeurDuMois();
        if (revendeur == null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(revendeur);
    }

    // 3. Classement des revendeurs par chiffre d'affaires décroissant
    @GetMapping("/classement-revendeurs")
    public ResponseEntity<Map<String, Long>> getClassementRevendeurs() {
        return ResponseEntity.ok(statistiqueService.getClassementRevendeursMoisEnCours());
    }

    // 4. Commission totale générée cette semaine
    @GetMapping("/commissions-semaine")
    public ResponseEntity<Long> getCommissionsSemaine() {
        return ResponseEntity.ok(statistiqueService.getCommissionTotaleSemaineEnCours());
    }

    // 5. Nombre de commandes actuellement au statut "Créée"
    @GetMapping("/commandes-creees")
    public ResponseEntity<Long> countCommandesCreees() {
        return ResponseEntity.ok(statistiqueService.countCommandesCreees());
    }

    // 6. Nombre de commandes "Validée" mais non encore "Livrée et payée"
    @GetMapping("/commandes-en-cours-livraison")
    public ResponseEntity<Long> countCommandesValideesNonLivrees() {
        return ResponseEntity.ok(statistiqueService.countCommandesValideesNonLivrees());
    }
}*/

@RestController
@RequestMapping("/api/stats")
@RequiredArgsConstructor
public class StatistiqueRestController {

    private final StatistiqueService statistiqueService;

    // 1. Chiffre d'affaires total du mois en cours
    @GetMapping("/chiffre-affaires-mois")
    public ResponseEntity<Double> getChiffreAffairesMois() { // Long -> Double
        return ResponseEntity.ok(statistiqueService.getChiffreAffairesMoisEnCours());
    }

    // 2. Revendeur qui a généré le plus de ventes ce mois-ci
    @GetMapping("/meilleur-revendeur")
    public ResponseEntity<Revendeur> getMeilleurRevendeur() {
        Revendeur revendeur = statistiqueService.getMeilleurRevendeurDuMois();
        if (revendeur == null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(revendeur);
    }

    // 3. Classement des revendeurs par chiffre d'affaires décroissant
    @GetMapping("/classement-revendeurs")
    public ResponseEntity<Map<String, Double>> getClassementRevendeurs() { // Map<String, Long> -> Map<String, Double>
        return ResponseEntity.ok(statistiqueService.getClassementRevendeursMoisEnCours());
    }

    // 4. Commission totale générée cette semaine
    @GetMapping("/commissions-semaine")
    public ResponseEntity<Double> getCommissionsSemaine() { // Long -> Double
        return ResponseEntity.ok(statistiqueService.getCommissionTotaleSemaineEnCours());
    }

    // 5. Nombre de commandes actuellement au statut "Créée"
    @GetMapping("/commandes-creees")
    public ResponseEntity<Long> countCommandesCreees() { // Reste Long (COUNT SQL)
        return ResponseEntity.ok(statistiqueService.countCommandesCreees());
    }

    // 6. Nombre de commandes "Validée" mais non encore "Livrée et payée"
    @GetMapping("/commandes-en-cours-livraison")
    public ResponseEntity<Long> countCommandesValideesNonLivrees() { // Reste Long (COUNT SQL)
        return ResponseEntity.ok(statistiqueService.countCommandesValideesNonLivrees());
    }
}

