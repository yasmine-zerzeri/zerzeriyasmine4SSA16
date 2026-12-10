package tn.esprit.firstproject.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.firstproject.entities.Equipement;
import tn.esprit.firstproject.entities.Vehicule;
import tn.esprit.firstproject.web.dto.VehiculeRequestDTO;
import tn.esprit.firstproject.web.dto.VehiculeResponseDTO;
import tn.esprit.firstproject.web.dto.VehiculeResumeDTO;

import java.util.List;

@Mapper(componentModel = "spring", implementationName = "VehiculeDtoMapperImpl")
public interface VehiculeMapper {

    @Mapping(source = "idVehicule", target = "id")
    @Mapping(source = "agence.nom", target = "agenceNom")
    @Mapping(source = "equipements", target = "libellesEquipements")
    VehiculeResponseDTO toDto(Vehicule vehicule);

    @Mapping(source = "idVehicule", target = "id")
    VehiculeResumeDTO toResumeDto(Vehicule vehicule);

    List<VehiculeResumeDTO> toResumeDtoList(List<Vehicule> vehicules);

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "statut", constant = "DISPONIBLE")
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Vehicule toEntity(VehiculeRequestDTO dto);

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "statut", ignore = true)
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    void updateEntity(VehiculeRequestDTO dto, @MappingTarget Vehicule vehicule);

    default String toLibelle(Equipement equipement) {
        return equipement.getLibelle();
    }
}
