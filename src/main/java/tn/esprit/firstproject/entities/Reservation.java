package tn.esprit.firstproject.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReservation;

    private LocalDate dateDebut;
    private LocalDate dateFin;

    @Enumerated(EnumType.STRING)
    private StatutReservation statut;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    @ManyToOne
    @JoinColumn(name = "vehicule_id")
    private Vehicule vehicule;

    @JsonIgnore
    @OneToOne(mappedBy = "reservation")
    private Contrat contrat;

    public void etablirContrat(Contrat nouveauContrat) {
        this.contrat = nouveauContrat;
        nouveauContrat.setReservation(this);
    }

    public void retirerContrat() {
        if (contrat != null) {
            contrat.setReservation(null);
            contrat = null;
        }
    }
}
