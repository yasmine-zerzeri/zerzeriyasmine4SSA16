package tn.esprit.firstproject.webcontroller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.firstproject.entities.Paiement;
import tn.esprit.firstproject.service.IPaiementService;

import java.util.List;

@RestController
@Tag(name = "zerzeri yasmine", description = "consultation des paiements (lecture seule)")
@RequestMapping("/paiements")
@RequiredArgsConstructor
public class PaiementResController {

    private final IPaiementService paiementService;

    @Operation(summary = "Lister tous les paiements")
    @ApiResponse(responseCode = "200", description = "Liste des paiements")
    @GetMapping
    public ResponseEntity<List<Paiement>> getAllPaiements() {
        return ResponseEntity.ok(paiementService.retrieveAllPaiements());
    }

    @Operation(summary = "Consulter un paiement")
    @ApiResponse(responseCode = "200", description = "Paiement trouve")
    @ApiResponse(responseCode = "404", description = "Paiement introuvable")
    @GetMapping("/{id}")
    public ResponseEntity<Paiement> getPaiement(@PathVariable Long id) {
        return ResponseEntity.ok(paiementService.retrievePaiement(id));
    }
}
