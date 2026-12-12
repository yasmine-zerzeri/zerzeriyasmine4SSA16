package tn.esprit.firstproject.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.firstproject.entities.Agence;
import tn.esprit.firstproject.entities.Employe;
import tn.esprit.firstproject.repository.IAgenceRepository;
import tn.esprit.firstproject.repository.IEmployeRepository;
import tn.esprit.firstproject.web.exception.BusinessRuleException;
import tn.esprit.firstproject.web.exception.ResourceNotFoundException;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgenceService {

    private final IAgenceRepository agenceRepository;
    private final IEmployeRepository employeRepository;

    @Override
    @Transactional
    public Agence addAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Agence> retrieveAllAgences() {
        return agenceRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Agence retrieveAgence(Long idAgence) {
        return chargerAgence(idAgence);
    }

    @Override
    @Transactional
    public Agence updateAgence(Agence agence) {
        if (agence.getIdAgence() == null || !agenceRepository.existsById(agence.getIdAgence())) {
            throw new ResourceNotFoundException("Agence introuvable : " + agence.getIdAgence());
        }
        return agenceRepository.save(agence);
    }

    @Override
    @Transactional
    public void removeAgence(Long idAgence) {
        Agence agence = chargerAgence(idAgence);
        // Désaffecter n'est pas supprimer : employés et véhicules sont conservés, sans agence
        Set.copyOf(agence.getEmployes()).forEach(agence::removeEmploye);
        Set.copyOf(agence.getVehicules()).forEach(agence::removeVehicule);
        agenceRepository.delete(agence);
    }

    @Override
    @Transactional
    public Agence affecterEmploye(Long agenceId, Long employeId) {
        Agence agence = chargerAgence(agenceId);
        Employe employe = chargerEmploye(employeId);
        Agence agenceActuelle = employe.getAgence();
        if (agenceActuelle != null) {
            if (agenceActuelle.getIdAgence().equals(agenceId)) {
                throw new BusinessRuleException(
                        "L'employe " + employeId + " est deja affecte a l'agence " + agenceId);
            }
            throw new BusinessRuleException("L'employe " + employeId + " est deja affecte a l'agence "
                    + agenceActuelle.getIdAgence() + " : le desaffecter d'abord");
        }
        agence.addEmploye(employe); // synchronise les deux côtés, UPDATE envoyé au commit
        return agence;
    }

    @Override
    @Transactional
    public Agence desaffecterEmploye(Long agenceId, Long employeId) {
        Agence agence = chargerAgence(agenceId);
        Employe employe = chargerEmploye(employeId);
        if (employe.getAgence() == null || !employe.getAgence().getIdAgence().equals(agenceId)) {
            throw new BusinessRuleException(
                    "L'employe " + employeId + " n'est pas affecte a l'agence " + agenceId);
        }
        agence.removeEmploye(employe); // agence_id passe à NULL, l'employé est conservé
        return agence;
    }

    private Agence chargerAgence(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence introuvable : " + id));
    }

    private Employe chargerEmploye(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employe introuvable : " + id));
    }
}
