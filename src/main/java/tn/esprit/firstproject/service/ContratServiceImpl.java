package tn.esprit.firstproject.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.firstproject.entities.Contrat;
import tn.esprit.firstproject.entities.Paiement;
import tn.esprit.firstproject.entities.Reservation;
import tn.esprit.firstproject.repository.IContratRepository;
import tn.esprit.firstproject.repository.IPaiementRepository;
import tn.esprit.firstproject.repository.IReservationRepository;
import tn.esprit.firstproject.web.exception.BusinessRuleException;
import tn.esprit.firstproject.web.exception.InvalidDataException;
import tn.esprit.firstproject.web.exception.ResourceNotFoundException;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ContratServiceImpl implements IContratService {

    private final IContratRepository contratRepository;
    private final IReservationRepository reservationRepository;
    private final IPaiementRepository paiementRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Contrat> retrieveAllContrats() {
        return contratRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Contrat retrieveContrat(Long idContrat) {
        return chargerContrat(idContrat);
    }

    @Override
    @Transactional
    public Contrat updateContrat(Contrat contrat) {
        // Seuls les attributs simples sont modifiables ici : les paiements passent par ajouter/retirer
        Contrat existant = chargerContrat(contrat.getIdContrat());
        existant.setDateSignature(contrat.getDateSignature());
        existant.setMontantTotal(contrat.getMontantTotal());
        existant.setValide(contrat.isValide());
        return existant;
    }

    @Override
    @Transactional
    public void removeContrat(Long idContrat) {
        Contrat contrat = chargerContrat(idContrat);
        Reservation reservation = contrat.getReservation();
        if (reservation != null) {
            reservation.retirerContrat();
        }
        // cascade ALL : DELETE des paiements puis DELETE du contrat
        contratRepository.delete(contrat);
    }

    @Override
    @Transactional
    public Contrat creerContrat(Long reservationId, Contrat contrat) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation introuvable : " + reservationId));
        if (reservation.getContrat() != null || contratRepository.existsByReservation_IdReservation(reservationId)) {
            throw new BusinessRuleException("La reservation " + reservationId + " possede deja un contrat");
        }

        // Les paiements reçus sont détachés puis rattachés un par un, après validation
        if (contrat.getPaiements() == null) {
            contrat.setPaiements(new HashSet<>());
        }
        Set<Paiement> paiementsRecus = Set.copyOf(contrat.getPaiements());
        paiementsRecus.forEach(contrat::removePaiement);

        contrat.setIdContrat(null);
        reservation.etablirContrat(contrat);
        contratRepository.save(contrat); // INSERT du contrat

        for (Paiement paiement : paiementsRecus) {
            verifierPaiement(paiement); // une erreur ici annule tout, y compris l'INSERT du contrat
            paiement.setIdPaiement(null);
            contrat.addPaiement(paiement); // INSERT des paiements au commit (cascade)
        }
        return contrat;
    }

    @Override
    @Transactional
    public Paiement ajouterPaiement(Long contratId, Paiement paiement) {
        Contrat contrat = chargerContrat(contratId);
        verifierPaiement(paiement);
        paiement.setIdPaiement(null);
        contrat.addPaiement(paiement); // INSERT au commit grâce à la cascade
        return paiement;
    }

    @Override
    @Transactional
    public void retirerPaiement(Long contratId, Long paiementId) {
        Contrat contrat = chargerContrat(contratId);
        Paiement paiement = contrat.getPaiements().stream()
                .filter(p -> p.getIdPaiement().equals(paiementId))
                .findFirst()
                .orElseThrow(() -> paiementRepository.existsById(paiementId)
                        ? new BusinessRuleException(
                                "Le paiement " + paiementId + " n'appartient pas au contrat " + contratId)
                        : new ResourceNotFoundException("Paiement introuvable : " + paiementId));
        contrat.removePaiement(paiement); // orphanRemoval : DELETE du paiement au commit
    }

    private Contrat chargerContrat(Long id) {
        if (id == null) {
            throw new ResourceNotFoundException("Contrat introuvable : null");
        }
        return contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat introuvable : " + id));
    }

    private void verifierPaiement(Paiement paiement) {
        if (paiement.getMontant() == null || paiement.getMontant().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidDataException("Montant de paiement invalide : " + paiement.getMontant());
        }
        if (paiement.getModePaiement() == null) {
            throw new InvalidDataException("Mode de paiement obligatoire");
        }
    }
}
