package net.prudhome.botprudmarket.web;

import lombok.RequiredArgsConstructor;
import net.prudhome.botprudmarket.service.CommandeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/*@RestController
@RequestMapping("/api/commandes")
@RequiredArgsConstructor
public class CommandeRestController {

    // On injecte uniquement l'interface de la couche Service (Bonne pratique)
    private final CommandeService commandeService;

    /**
     * Endpoint pour créer une commande simulée avec calcul automatique de la commission.
     * URL de test : POST http://localhost:8080/api/commandes/creer
     */
    /*@PostMapping("/creer")
    public ResponseEntity<String> creerCommandeSimulee(
            @RequestParam Long revendeurId,
            @RequestParam Long produitId,
            @RequestParam int quantite,
            @RequestParam int prixVendu) {

        // Appelle la logique métier codée dans votre Service
        String resultat = commandeService.creerCommandeSimulee(revendeurId, produitId, quantite, prixVendu);

        return ResponseEntity.ok(resultat);
    }
}*/

@RestController
@RequestMapping("/api/commandes")
@RequiredArgsConstructor
public class CommandeRestController {

    private final CommandeService commandeService;

    /**
     * Endpoint pour créer une commande simulée avec calcul automatique de la commission.
     * URL de test : POST http://localhost:8080/api/commandes/creer
     */
    @PostMapping("/creer")
    public ResponseEntity<String> creerCommandeSimulee(
            @RequestParam String revendeurId, // Changé de Long à String
            @RequestParam String produitId,   // Changé de Long à String
            @RequestParam int quantite,
            @RequestParam int prixVendu) {

        String resultat = commandeService.creerCommandeSimulee(revendeurId, produitId, quantite, prixVendu);
        return ResponseEntity.ok(resultat);
    }
}
