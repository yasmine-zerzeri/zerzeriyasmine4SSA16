package tn.esprit.firstproject.service;

import tn.esprit.firstproject.entities.Paiement;

import java.util.List;

/**
 * Lecture seule : un paiement ne se cree et ne se retire qu'a travers son contrat (IContratService).
 */
public interface IPaiementService {

    List<Paiement> retrieveAllPaiements();

    Paiement retrievePaiement(Long idPaiement);
}
