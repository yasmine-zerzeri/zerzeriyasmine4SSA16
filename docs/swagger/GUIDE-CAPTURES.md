# Atelier 8 : ordre des tests et captures

Swagger UI : http://localhost:8080/api/swagger-ui/index.html

Chaque capture doit montrer la requete (URL), le code HTTP et le corps de la reponse.
Enregistrer les images dans ce dossier avec les noms indiques.
Les ids ci-dessous (1, 2...) sont des exemples : utiliser ceux renvoyes par vos POST.

## Preparation (sans capture)

POST /agences

    {"nom":"Agence Tunis","ville":"Tunis","adresse":"Av. Bourguiba","telephone":"71000000"}

POST /employes

    {"nom":"Ben Ali","prenom":"Sami","role":"AGENT"}

POST /equipements

    {"libelle":"GPS"}

POST /vehicules (changer l'immatriculation si elle existe deja, agenceId = id de l'agence)

    {"immatriculation":"220TU4501","marque":"Peugeot","modele":"208","categorie":"CITADINE","tarifJournalier":90,"agenceId":1}

POST /clients

    {"nom":"Trabelsi","prenom":"Amal","email":"amal@example.com","telephone":"20000000","numPermis":"P12345","dateInscription":"2026-12-10"}

POST /reservations, DEUX fois (reservation A puis reservation B)

    {"dateDebut":"2026-12-15","dateFin":"2026-12-18","statut":"CONFIRMEE","client":{"idClient":1},"vehicule":{"idVehicule":1}}

## Scenarios (dans cet ordre)

| N | Requete | Attendu | Capture |
|---|---------|---------|---------|
| 1 | POST /agences/{agenceId}/employes/{employeId} | 200 | s01a-affecter.png |
| 1 | GET /agences/{agenceId} puis GET /employes/{employeId} (voir agenceId) | 200 | s01b-agence.png, s01c-employe.png |
| 2 | Rejouer le POST du scenario 1 | 409 | s02-doublon.png |
| 3 | DELETE /agences/{agenceId}/employes/{employeId} | 200 | s03a-desaffecter.png |
| 3 | GET /employes/{employeId} (agenceId = null) | 200 | s03b-employe.png |
| 4 | POST /vehicules/{id}/equipements/{equipementId} | 200 | s04a-ajout.png + logs |
| 4 | DELETE /vehicules/{id}/equipements/{equipementId} | 200 | s04b-retrait.png + logs |
| 4 | GET /equipements/{equipementId} (toujours la) | 200 | s04c-equipement.png |
| 9 | POST /reservations/{B}/contrat avec le corps invalide | 400 | s09a-erreur.png + logs |
| 9 | GET /contrats (aucun contrat pour B) | 200 | s09b-rien.png |
| 5 | POST /reservations/{A}/contrat avec trois paiements | 201 | s05-contrat.png + logs |
| 6 | DELETE /contrats/{id}/paiements/{paiementId} | 204 | s06a-retrait.png + logs |
| 6 | GET /contrats/{id} (deux paiements) | 200 | s06b-contrat.png |
| 7 | POST /reservations/{A}/contrat a nouveau | 409 | s07-second.png |
| 8 | DELETE /contrats/{id} | 204 | s08-suppression.png + logs |
| 10 | POST /agences/999/employes/1 | 404 | s10-introuvable.png |

Logs = capture de la console IntelliJ avec les requetes SQL (demandees pour 4, 5, 6 et 9).

## Corps du scenario 5

    {
      "dateSignature": "2026-12-10",
      "montantTotal": 270,
      "valide": true,
      "paiements": [
        {"montant": 90, "datePaiement": "2026-12-10", "modePaiement": "CARTE"},
        {"montant": 90, "datePaiement": "2026-12-11", "modePaiement": "ESPECES"},
        {"montant": 90, "datePaiement": "2026-12-12", "modePaiement": "VIREMENT"}
      ]
    }

## Corps du scenario 9 (un montant negatif)

    {
      "dateSignature": "2026-12-10",
      "montantTotal": 180,
      "valide": true,
      "paiements": [
        {"montant": 90, "datePaiement": "2026-12-10", "modePaiement": "CARTE"},
        {"montant": -50, "datePaiement": "2026-12-11", "modePaiement": "ESPECES"}
      ]
    }
