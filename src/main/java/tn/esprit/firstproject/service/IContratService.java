package tn.esprit.firstproject.service;

import tn.esprit.firstproject.entities.Contrat;
import tn.esprit.firstproject.entities.Paiement;

import java.util.List;

public interface IContratService {

    List<Contrat> retrieveAllContrats();

    Contrat retrieveContrat(Long idContrat);

    Contrat updateContrat(Contrat contrat);

    void removeContrat(Long idContrat);

    Contrat creerContrat(Long reservationId, Contrat contrat);

    Paiement ajouterPaiement(Long contratId, Paiement paiement);

    void retirerPaiement(Long contratId, Long paiementId);
}
