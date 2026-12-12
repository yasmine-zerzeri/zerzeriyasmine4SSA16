package tn.esprit.firstproject.service;

import tn.esprit.firstproject.entities.CategorieVehicule;
import tn.esprit.firstproject.entities.StatutVehicule;
import tn.esprit.firstproject.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.firstproject.web.dto.VehiculeRequestDTO;
import tn.esprit.firstproject.web.dto.VehiculeResponseDTO;
import tn.esprit.firstproject.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeService {

    VehiculeResponseDTO findById(Long id);

    List<VehiculeResumeDTO> findAll();

    VehiculeResponseDTO create(VehiculeRequestDTO dto);

    VehiculeResponseDTO update(Long id, VehiculeRequestDTO dto);

    void delete(Long id);

    VehiculeResponseDTO assignVehiculeToAgence(Long idVehicule, Long idAgence);

    VehiculeResponseDTO affecterEquipement(Long vehiculeId, Long equipementId);

    VehiculeResponseDTO desaffecterEquipement(Long vehiculeId, Long equipementId);

    List<VehiculeResumeDTO> findByMarque(String marque);

    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);

    List<VehiculeResumeDTO> findByTarifEntre(BigDecimal min, BigDecimal max);

    List<VehiculeResumeDTO> findByModeleContenant(String motCle);

    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);

    boolean existsByImmatriculation(String immatriculation);

    long countByStatut(StatutVehicule statut);

    List<VehiculeResumeDTO> findTroisMoinsChers();

    List<VehiculeResumeDTO> findByAgence(Long agenceId);

    List<VehiculeResumeDTO> findSansAgence();

    List<VehiculeResumeDTO> findByVilleAgence(String ville);

    List<VehiculeResumeDTO> findByEquipement(String libelle);

    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);

    List<VehiculeResumeDTO> findReservesParClient(Long clientId);

    List<VehiculeResumeDTO> findJamaisReserves();

    List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date);

    List<NbVehiculesAgenceDTO> compterParAgence();
}
