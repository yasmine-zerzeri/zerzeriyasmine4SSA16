package tn.esprit.firstproject.webcontroller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.firstproject.entities.Agence;
import tn.esprit.firstproject.service.IAgenceService;

import java.util.List;

@RestController
@Tag(name = "zerzeri yasmine", description = "gestion des agences")
@RequestMapping("/agences")
@RequiredArgsConstructor
public class AgenceResController {

    private final IAgenceService agenceService;

    @PostMapping
    public ResponseEntity<Agence> createAgence(@RequestBody Agence agence) {
        Agence createdAgence = agenceService.addAgence(agence);
        return new ResponseEntity<>(createdAgence, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Agence>> getAllAgences() {
        return ResponseEntity.ok(agenceService.retrieveAllAgences());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Agence> getAgence(@PathVariable Long id) {
        return ResponseEntity.ok(agenceService.retrieveAgence(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Agence> updateAgence(@PathVariable Long id, @RequestBody Agence agence) {
        agence.setIdAgence(id);
        return ResponseEntity.ok(agenceService.updateAgence(agence));
    }

    @Operation(summary = "Supprimer une agence", description = "Les employes et vehicules sont desaffectes, pas supprimes")
    @ApiResponse(responseCode = "204", description = "Agence supprimee")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAgence(@PathVariable Long id) {
        agenceService.removeAgence(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Affecter un employe a une agence")
    @ApiResponse(responseCode = "200", description = "Employe affecte, agence mise a jour retournee")
    @ApiResponse(responseCode = "404", description = "Agence ou employe introuvable")
    @ApiResponse(responseCode = "409", description = "Employe deja affecte (a cette agence ou a une autre)")
    @PostMapping("/{agenceId}/employes/{employeId}")
    public ResponseEntity<Agence> affecterEmploye(@PathVariable Long agenceId, @PathVariable Long employeId) {
        return ResponseEntity.ok(agenceService.affecterEmploye(agenceId, employeId));
    }

    @Operation(summary = "Desaffecter un employe d'une agence", description = "L'employe est conserve, sans agence")
    @ApiResponse(responseCode = "200", description = "Employe desaffecte, agence mise a jour retournee")
    @ApiResponse(responseCode = "404", description = "Agence ou employe introuvable")
    @ApiResponse(responseCode = "409", description = "L'employe n'est pas affecte a cette agence")
    @DeleteMapping("/{agenceId}/employes/{employeId}")
    public ResponseEntity<Agence> desaffecterEmploye(@PathVariable Long agenceId, @PathVariable Long employeId) {
        return ResponseEntity.ok(agenceService.desaffecterEmploye(agenceId, employeId));
    }
}
