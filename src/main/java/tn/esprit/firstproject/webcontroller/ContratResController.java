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
import tn.esprit.firstproject.entities.Contrat;
import tn.esprit.firstproject.entities.Paiement;
import tn.esprit.firstproject.service.IContratService;

import java.util.List;

@RestController
@Tag(name = "zerzeri yasmine", description = "gestion des contrats")
@RequestMapping("/contrats")
@RequiredArgsConstructor
public class ContratResController {

    private final IContratService contratService;

    @Operation(summary = "Lister les contrats")
    @ApiResponse(responseCode = "200", description = "Liste des contrats")
    @GetMapping
    public ResponseEntity<List<Contrat>> getAllContrats() {
        return ResponseEntity.ok(contratService.retrieveAllContrats());
    }

    @Operation(summary = "Consulter un contrat et ses paiements")
    @ApiResponse(responseCode = "200", description = "Contrat trouve")
    @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    @GetMapping("/{id}")
    public ResponseEntity<Contrat> getContrat(@PathVariable Long id) {
        return ResponseEntity.ok(contratService.retrieveContrat(id));
    }

    @Operation(summary = "Modifier les attributs simples d'un contrat")
    @ApiResponse(responseCode = "200", description = "Contrat modifie")
    @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    @PutMapping("/{id}")
    public ResponseEntity<Contrat> updateContrat(@PathVariable Long id, @RequestBody Contrat contrat) {
        contrat.setIdContrat(id);
        return ResponseEntity.ok(contratService.updateContrat(contrat));
    }

    @Operation(summary = "Supprimer un contrat", description = "Ses paiements sont supprimes avec lui")
    @ApiResponse(responseCode = "204", description = "Contrat et paiements supprimes")
    @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContrat(@PathVariable Long id) {
        contratService.removeContrat(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Ajouter un paiement a un contrat")
    @ApiResponse(responseCode = "201", description = "Paiement ajoute")
    @ApiResponse(responseCode = "400", description = "Paiement invalide")
    @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    @PostMapping("/{id}/paiements")
    public ResponseEntity<Paiement> ajouterPaiement(@PathVariable Long id, @RequestBody Paiement paiement) {
        return ResponseEntity.status(HttpStatus.CREATED).body(contratService.ajouterPaiement(id, paiement));
    }

    @Operation(summary = "Retirer un paiement d'un contrat", description = "Le paiement est supprime (orphanRemoval)")
    @ApiResponse(responseCode = "204", description = "Paiement supprime")
    @ApiResponse(responseCode = "404", description = "Contrat ou paiement introuvable")
    @ApiResponse(responseCode = "409", description = "Le paiement n'appartient pas a ce contrat")
    @DeleteMapping("/{id}/paiements/{paiementId}")
    public ResponseEntity<Void> retirerPaiement(@PathVariable Long id, @PathVariable Long paiementId) {
        contratService.retirerPaiement(id, paiementId);
        return ResponseEntity.noContent().build();
    }
}
