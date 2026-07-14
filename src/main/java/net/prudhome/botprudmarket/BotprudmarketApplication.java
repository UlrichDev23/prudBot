package net.prudhome.botprudmarket;

import net.prudhome.botprudmarket.entities.*;
import net.prudhome.botprudmarket.enums.CommandStatus;
import net.prudhome.botprudmarket.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class BotprudmarketApplication {

	public static void main(String[] args) {
		SpringApplication.run(BotprudmarketApplication.class, args);

	}

	//@Bean
	/*CommandLineRunner start(ProduitsRepository produitsRepository,
							RevendeurRepository revendeurRepository,
							CommandesRepository commandesRepository,
							CommissionsRepository commissionsRepository,
							VentesRepository ventesRepository){
		return args -> {
			// 1. Insertion des Produits
			Produits p1 = Produits.builder()
					.nom("Casque Oraimo boompoppro")
					.description("ANC Autonomie 80 heures")
					.stock(5)
					.prixFournisseur(25000)
					.build();
			produitsRepository.save(p1);
			Produits p2 = Produits.builder()
					.nom("Ecouteur sans fil spacebuds2")
					.description("ANC Autonomie 40 heures")
					.stock(4)
					.prixFournisseur(25000)
					.build();
			produitsRepository.save(p2);
			Produits p3 = Produits.builder()
					.nom("Clavier HP à fil")
					.description("Clavier filaire pour PC")
					.stock(10)
					.prixFournisseur(4000)
					.build();
			produitsRepository.save(p3);
			Produits p4 = Produits.builder()
					.nom("Clavier sans fil")
					.description("Clavier sans fil pour PC")
					.stock(10)
					.prixFournisseur(8000)
					.build();
			produitsRepository.save(p4);

			// 2. Insertion d'un Revendeur
			Revendeur r1 = Revendeur.builder()
					.nom("AFOUTOU")
					.prenom("Tony")
					.email("carterstore03@gmail.com")
					.telephone(91371851)
					.build();
			revendeurRepository.save(r1);
			Revendeur r2 = Revendeur.builder()
					.nom("HOUNTONDJI")
					.prenom("Prudhomme")
					.email("hountondjiprudhomme3@gmail.com")
					.telephone(96164328)
					.build();
			revendeurRepository.save(r2);

			// 3. Insertion d'une Commande liée au Revendeur
			Commandes cmd1 = Commandes.builder()
					.date(new Date())
					.status(CommandStatus.CREE) // Modifiez selon vos enums réels
					.revendeur(r1)
					.build();
			commandesRepository.save(cmd1);
			Commandes cmd2 = Commandes.builder()
					.date(new Date())
					.status(CommandStatus.VALIDEE) // Modifiez selon vos enums réels
					.revendeur(r2)
					.build();
			commandesRepository.save(cmd2);
			// 4. Insertion d'une Vente (Ligne de commande) liée au Produit et à la Commande
			Ventes vente1 = Ventes.builder()
					.date(new Date())
					.quantiteVendu(2)
					.prixVendu(45000)
					.produits(p1)
					.commandes(cmd1)
					.build();
			ventesRepository.save(vente1);
			Ventes vente2 = Ventes.builder()
					.date(new Date())
					.quantiteVendu(2)
					.prixVendu(35000)
					.produits(p2)
					.commandes(cmd2)
					.build();
			ventesRepository.save(vente2);

			// 5. Insertion d'une Commission liée au Revendeur et à la Commande
			Commissions commission1 = Commissions.builder()
					.date(new Date())
					.revendeur(r1)
					.commandes(cmd1)
					.build();
			commissionsRepository.save(commission1);
			Commissions commission2 = Commissions.builder()
					.date(new Date())
					.revendeur(r2)
					.commandes(cmd2)
					.build();
			commissionsRepository.save(commission2);
		};
	}*/

}
