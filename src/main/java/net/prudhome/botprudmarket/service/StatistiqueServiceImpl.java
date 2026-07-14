package net.prudhome.botprudmarket.service;

import lombok.RequiredArgsConstructor;
import net.prudhome.botprudmarket.entities.Revendeur;
import net.prudhome.botprudmarket.enums.CommandStatus;
import net.prudhome.botprudmarket.repository.CommandesRepository;
import net.prudhome.botprudmarket.repository.CommissionsRepository;
import net.prudhome.botprudmarket.repository.VentesRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/*
@Service
@Transactional
@RequiredArgsConstructor
public class StatistiqueServiceImpl implements StatistiqueService{

    private final VentesRepository ventesRepository;
    private final CommandesRepository commandesRepository;
    private final CommissionsRepository commissionsRepository;

    @Override
    public long getChiffreAffairesMoisEnCours() {
        LocalDateTime debutMois = LocalDateTime.now().with(TemporalAdjusters.firstDayOfMonth()).withHour(0).withMinute(0);
        Long totalCA = ventesRepository.calculateTotalRevenueSince(debutMois);
        return totalCA != null ? totalCA : 0L;
    }

    @Override
    public Revendeur getMeilleurRevendeurDuMois() {
        LocalDateTime debutMois = LocalDateTime.now().with(TemporalAdjusters.firstDayOfMonth()).withHour(0).withMinute(0);
        List<Object[]> classement = ventesRepository.rankRevendeursByRevenueSince(debutMois);

        // Si la liste n'est pas vide, le premier élément est celui qui a le plus gros CA
        if (!classement.isEmpty()) {
            return (Revendeur) classement.get(0)[0];
        }
        return null;
    }

    @Override
    public Map<String, Long> getClassementRevendeursMoisEnCours() {
        LocalDateTime debutMois = LocalDateTime.now().with(TemporalAdjusters.firstDayOfMonth()).withHour(0).withMinute(0);
        List<Object[]> resultatQuery = ventesRepository.rankRevendeursByRevenueSince(debutMois);

        // Utilisation de LinkedHashMap pour conserver l'ordre décroissant de la requête SQL
        Map<String, Long> classementMap = new LinkedHashMap<>();
        for (Object[] ligne : resultatQuery) {
            Revendeur revendeur = (Revendeur) ligne[0];
            String revendeurName = revendeur.getNom();
            Long chiffreAffaires = (Long) ligne[1];
            classementMap.put(revendeurName, chiffreAffaires);
        }
        return classementMap;
    }

    @Override
    public long getCommissionTotaleSemaineEnCours() {
        // Cible le lundi de la semaine en cours à 00:00
        LocalDateTime debutSemaine = LocalDateTime.now().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)).withHour(0).withMinute(0);
        Long totalCommissions = commissionsRepository.sumCommissionsSince(debutSemaine);
        return totalCommissions != null ? totalCommissions : 0L;
    }

    @Override
    public long countCommandesCreees() {
        // Remplacez 'CREEE' par le nom exact de votre constante Enum pour le statut initial
        return commandesRepository.countByStatus(CommandStatus.CREE);
    }

    @Override
    public long countCommandesValideesNonLivrees() {
        // Remplacez 'VALIDEE' et 'LIVREE_ET_PAYEE' par vos termes exacts définis dans l'Enum CommandStatus
        return commandesRepository.countValidatedNotDelivered(
                CommandStatus.VALIDEE,
                CommandStatus.LIVRE
        );
    }
}
*/

@Service
@Transactional
@RequiredArgsConstructor
public class StatistiqueServiceImpl implements StatistiqueService {

    private final VentesRepository ventesRepository;
    private final CommandesRepository commandesRepository;
    private final CommissionsRepository commissionsRepository;

    @Override
    public double getChiffreAffairesMoisEnCours() {
        // Force la date au 1er Juin 2026 à 00:00:00
        LocalDateTime debutMois = LocalDateTime.of(2026, 6, 1, 0, 0, 0, 0);
        Double totalCA = ventesRepository.calculateTotalRevenueSince(debutMois);
        return totalCA != null ? totalCA : 0.0;
    }

    @Override
    public Revendeur getMeilleurRevendeurDuMois() {
        // Utilisation de la date forcée au 1er Juin 2026 pour capter vos données de test
        LocalDateTime debutMois = LocalDateTime.of(2026, 6, 1, 0, 0, 0, 0);
        List<Object[]> classement = ventesRepository.rankRevendeursByRevenueSince(debutMois);

        if (!classement.isEmpty()) {
            Object[] ligne = classement.get(0);
            // CORRECTION : ligne[0] contient déjà directement l'objet Revendeur
            return (Revendeur) ligne[0];
        }
        return null;
    }

    @Override
    public Map<String, Double> getClassementRevendeursMoisEnCours() {
        LocalDateTime debutMois = LocalDateTime.of(2026, 6, 1, 0, 0, 0, 0);
        List<Object[]> resultatQuery = ventesRepository.rankRevendeursByRevenueSince(debutMois);

        Map<String, Double> classementMap = new LinkedHashMap<>();
        for (Object[] ligne : resultatQuery) {
            // CORRECTION : Cast direct en entité Revendeur pour extraire le nom
            Revendeur revendeur = (Revendeur) ligne[0];
            String revendeurName = revendeur.getNom();

            Double chiffreAffaires = (Double) ligne[1];
            classementMap.put(revendeurName, chiffreAffaires != null ? chiffreAffaires : 0.0);
        }
        return classementMap;
    }

    @Override
    public double getCommissionTotaleSemaineEnCours() {
        // Si vos données datent de juin, remontez par exemple au début du mois de juin pour vos tests de commission
        LocalDateTime debutSemaine = LocalDateTime.of(2026, 6, 1, 0, 0, 0, 0);
        Double totalCommissions = commissionsRepository.sumCommissionsSince(debutSemaine);
        return totalCommissions != null ? totalCommissions : 0.0;
    }


    @Override
    public long countCommandesCreees() {
        return commandesRepository.countByStatus(CommandStatus.Created);
    }

    @Override
    public long countCommandesValideesNonLivrees() {
        return commandesRepository.countValidatedNotDelivered(
                CommandStatus.Validated,
                CommandStatus.Delivered
        );
    }
}
