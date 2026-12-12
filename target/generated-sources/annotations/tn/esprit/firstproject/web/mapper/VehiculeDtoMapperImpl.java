package tn.esprit.firstproject.web.mapper;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import tn.esprit.firstproject.entities.Agence;
import tn.esprit.firstproject.entities.CategorieVehicule;
import tn.esprit.firstproject.entities.Equipement;
import tn.esprit.firstproject.entities.StatutVehicule;
import tn.esprit.firstproject.entities.Vehicule;
import tn.esprit.firstproject.web.dto.VehiculeRequestDTO;
import tn.esprit.firstproject.web.dto.VehiculeResponseDTO;
import tn.esprit.firstproject.web.dto.VehiculeResumeDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-12T12:01:46+0100",
    comments = "version: 1.6.3, compiler: javac, environment: Java 17.0.14 (JetBrains s.r.o.)"
)
@Component
public class VehiculeDtoMapperImpl implements VehiculeMapper {

    @Override
    public VehiculeResponseDTO toDto(Vehicule vehicule) {
        if ( vehicule == null ) {
            return null;
        }

        Long id = null;
        String agenceNom = null;
        List<String> libellesEquipements = null;
        String immatriculation = null;
        String marque = null;
        String modele = null;
        CategorieVehicule categorie = null;
        BigDecimal tarifJournalier = null;
        StatutVehicule statut = null;

        id = vehicule.getIdVehicule();
        agenceNom = vehiculeAgenceNom( vehicule );
        libellesEquipements = equipementSetToStringList( vehicule.getEquipements() );
        immatriculation = vehicule.getImmatriculation();
        marque = vehicule.getMarque();
        modele = vehicule.getModele();
        categorie = vehicule.getCategorie();
        tarifJournalier = vehicule.getTarifJournalier();
        statut = vehicule.getStatut();

        VehiculeResponseDTO vehiculeResponseDTO = new VehiculeResponseDTO( id, immatriculation, marque, modele, categorie, tarifJournalier, statut, agenceNom, libellesEquipements );

        return vehiculeResponseDTO;
    }

    @Override
    public VehiculeResumeDTO toResumeDto(Vehicule vehicule) {
        if ( vehicule == null ) {
            return null;
        }

        Long id = null;
        String immatriculation = null;
        String marque = null;
        String modele = null;

        id = vehicule.getIdVehicule();
        immatriculation = vehicule.getImmatriculation();
        marque = vehicule.getMarque();
        modele = vehicule.getModele();

        VehiculeResumeDTO vehiculeResumeDTO = new VehiculeResumeDTO( id, immatriculation, marque, modele );

        return vehiculeResumeDTO;
    }

    @Override
    public List<VehiculeResumeDTO> toResumeDtoList(List<Vehicule> vehicules) {
        if ( vehicules == null ) {
            return null;
        }

        List<VehiculeResumeDTO> list = new ArrayList<VehiculeResumeDTO>( vehicules.size() );
        for ( Vehicule vehicule : vehicules ) {
            list.add( toResumeDto( vehicule ) );
        }

        return list;
    }

    @Override
    public Vehicule toEntity(VehiculeRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Vehicule vehicule = new Vehicule();

        vehicule.setImmatriculation( dto.immatriculation() );
        vehicule.setMarque( dto.marque() );
        vehicule.setModele( dto.modele() );
        vehicule.setCategorie( dto.categorie() );
        vehicule.setTarifJournalier( dto.tarifJournalier() );

        vehicule.setStatut( StatutVehicule.DISPONIBLE );

        return vehicule;
    }

    @Override
    public void updateEntity(VehiculeRequestDTO dto, Vehicule vehicule) {
        if ( dto == null ) {
            return;
        }

        vehicule.setImmatriculation( dto.immatriculation() );
        vehicule.setMarque( dto.marque() );
        vehicule.setModele( dto.modele() );
        vehicule.setCategorie( dto.categorie() );
        vehicule.setTarifJournalier( dto.tarifJournalier() );
    }

    private String vehiculeAgenceNom(Vehicule vehicule) {
        Agence agence = vehicule.getAgence();
        if ( agence == null ) {
            return null;
        }
        return agence.getNom();
    }

    protected List<String> equipementSetToStringList(Set<Equipement> set) {
        if ( set == null ) {
            return null;
        }

        List<String> list = new ArrayList<String>( set.size() );
        for ( Equipement equipement : set ) {
            list.add( toLibelle( equipement ) );
        }

        return list;
    }
}
