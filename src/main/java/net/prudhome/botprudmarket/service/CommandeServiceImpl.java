package net.prudhome.botprudmarket.service;

import lombok.RequiredArgsConstructor;
import net.prudhome.botprudmarket.entities.*;
import net.prudhome.botprudmarket.enums.CommandStatus;
import net.prudhome.botprudmarket.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
/*
@Service
@Transactional
@RequiredArgsConstructor
public class CommandeServiceImpl implements CommandeService{

    private final CommandesRepository commandesRepository;
    private final VentesRepository ventesRepository;
    private final ProduitsRepository produitsRepository;
    private final RevendeurRepository revendeurRepository;
    private final CommissionsRepository commissionsRepository;

    @Override
    public String creerCommandeSimulee(Long revendeurId, Long produitId, int quantite, int prixVendu) {


        Revendeur revendeur = revendeurRepository.findById(revendeurId)
                .orElseThrow(() -> new RuntimeException("Revendeur non trouvé"));

        Produits produit = produitsRepository.findById(produitId)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));

        // 1. Création de la commande
        Commandes commande = Commandes.builder()
                .date(new Date())
                .status(CommandStatus.CREE)
                .revendeur(revendeur)
                .build();
        commandesRepository.save(commande);

        // 2. Création de la vente en FIGEANT le prix fournisseur actuel
        Ventes vente = Ventes.builder()
                .date(new Date())
                .quantiteVendu(quantite)
                .prixVendu(prixVendu)
                .prixFournisseurAuMomentDeLaVente(produit.getPrixFournisseur()) // SÉCURITÉ HISTORIQUE
                .produits(produit)
                .commandes(commande)
                .build();
        ventesRepository.save(vente);

        // 3. Calcul de la commission immédiate (Marge = Prix Vendu - Prix Fournisseur) * Quantité
        int montantMarge = (prixVendu - produit.getPrixFournisseur()) * quantite;

        Commissions commission = Commissions.builder()
                .date(new Date())
                .montant(montantMarge)
                .revendeur(revendeur)
                .commandes(commande)
                .build();
        commissionsRepository.save(commission);
       return "Commande " + commande.getId() + " enregistrée avec une commission de " + montantMarge + " FCFA.";
    }
}
*/
@Service
@Transactional
@RequiredArgsConstructor
public class CommandeServiceImpl implements CommandeService {

    private final CommandesRepository commandesRepository;
    private final VentesRepository ventesRepository;
    private final ProduitsRepository produitsRepository;
    private final RevendeurRepository revendeurRepository;
    private final CommissionsRepository commissionsRepository;

    @Override
    public String creerCommandeSimulee(String revendeurId, String produitId, int quantite, int prixVendu) {

        // Recherche avec des IDs de type String
        Revendeur revendeur = revendeurRepository.findById(revendeurId)
                .orElseThrow(() -> new RuntimeException("Revendeur non trouvé"));

        Produits produit = produitsRepository.findById(produitId)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));

        // Génération manuelle des identifiants uniques de 32 caractères
        String commandeId = java.util.UUID.randomUUID().toString().replace("-", "");
        String customCommandeId = java.util.UUID.randomUUID().toString().replace("-", "");
        String venteId = java.util.UUID.randomUUID().toString().replace("-", "");
        String commissionId = java.util.UUID.randomUUID().toString().replace("-", "");
        String customCommissionId = java.util.UUID.randomUUID().toString().replace("-", "");

        // 1. Création de la commande
        Commandes commande = Commandes.builder()
                .id(commandeId)
                .customId(customCommandeId)
                .date(java.time.LocalDateTime.now()) // Changé Date en LocalDateTime
                .status(CommandStatus.Created)
                .revendeur(revendeur)
                .build();
        commandesRepository.save(commande);

        // 2. Création de la vente en FIGEANT le prix fournisseur actuel
        Ventes vente = Ventes.builder()
                .id(venteId)
                .date(java.time.LocalDateTime.now())
                .quantiteVendu(quantite)
                .prixVendu(prixVendu) // Hibernate gère la conversion automatique int -> double
                .prixFournisseurAuMomentDeLaVente(produit.getPrixFournisseur())
                .produits(produit)
                .commandes(commande)
                .build();
        ventesRepository.save(vente);

        // 3. Calcul de la commission immédiate
        double montantMarge = (prixVendu - produit.getPrixFournisseur()) * quantite;

        Commissions commission = Commissions.builder()
                .id(commissionId)
                .customId(customCommissionId)
                .date(java.time.LocalDateTime.now())
                .montant(montantMarge)
                .revendeur(revendeur)
                .commandes(commande)
                .build();
        commissionsRepository.save(commission);

        return "Commande " + commande.getId() + " enregistrée avec une commission de " + montantMarge + " FCFA.";
    }
}
