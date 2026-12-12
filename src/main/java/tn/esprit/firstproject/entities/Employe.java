package tn.esprit.firstproject.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEmploye;

    private String nom;
    private String prenom;

    @Enumerated(EnumType.STRING)
    private RoleEmploye role;

    @JsonBackReference("agence-employes")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "agence_id")
    private Agence agence;

    // Rend le lien visible cote employe dans le JSON, sans reserialiser l'agence (pas de boucle)
    @JsonProperty(value = "agenceId", access = JsonProperty.Access.READ_ONLY)
    public Long getAgenceId() {
        return agence == null ? null : agence.getIdAgence();
    }
}