package net.prudhome.botprudmarket.service;
/*
public interface CommandeService {
    String creerCommandeSimulee(Long revendeurId, Long productId, int quantite, int prixVendu);
}
*/
public interface CommandeService {
    // Les identifiants passent de Long à String pour correspondre aux formats MongoDB/MySQL
    String creerCommandeSimulee(String revendeurId, String productId, int quantite, int prixVendu);
}
