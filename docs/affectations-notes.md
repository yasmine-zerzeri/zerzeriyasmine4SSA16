# Atelier 8 : affectations, desaffectations et cascade

## 1. Relations traitees

| Entites | Type | Cote proprietaire | mappedBy | Cascade | orphanRemoval | Chargement |
|---------|------|-------------------|----------|---------|---------------|------------|
| Agence - Employe | OneToMany / ManyToOne | Employe (agence_id) | agence | aucune | non | LAZY des deux cotes |
| Vehicule - Equipement | ManyToMany | Vehicule (@JoinTable) | equipements | aucune | non | LAZY des deux cotes |
| Reservation - Contrat | OneToOne | Contrat (reservation_id) | reservation | aucune | non | EAGER (defaut) |
| Contrat - Paiement | OneToMany (composition) | Paiement (contrat_id) | contrat | ALL | oui | LAZY des deux cotes |

## 2. Resultats des scenarios

| N | Scenario | HTTP attendu | HTTP obtenu | Capture |
|---|----------|--------------|-------------|---------|
| 1 | Affecter un employe puis lire l'agence | 200 | | swagger/s01a-affecter.png, s01b-agence.png, s01c-employe.png |
| 2 | Affecter deux fois le meme employe | 409 | | swagger/s02-doublon.png |
| 3 | Desaffecter puis lire l'employe | 200 | | swagger/s03a-desaffecter.png, s03b-employe.png |
| 4 | Affecter puis retirer un equipement | 200 | | swagger/s04a-ajout.png, s04b-retrait.png, s04c-equipement.png |
| 5 | Contrat avec trois paiements | 201 | | swagger/s05-contrat.png |
| 6 | Retirer un paiement | 204 | | swagger/s06a-retrait.png, s06b-contrat.png |
| 7 | Second contrat pour la meme reservation | 409 | | swagger/s07-second.png |
| 8 | Supprimer un contrat | 204 | | swagger/s08-suppression.png |
| 9 | Paiement invalide au milieu | 400 | | swagger/s09a-erreur.png, s09b-rien.png |
| 10 | Identifiant inexistant | 404 | | swagger/s10-introuvable.png |

## 3. Requetes SQL (scenarios 4, 5, 6, 9)

Coller sous chaque scenario les requetes de la console, puis comparer avec l'interpretation.

### Scenario 4

SQL observe :

Interpretation attendue : un insert puis un delete dans vehicule_equipement. Aucune ligne de la table
equipement n'est supprimee.

### Scenario 5

SQL observe :

Interpretation attendue : un insert dans contrat, puis trois insert dans paiement envoyes au commit
grace a la cascade.

### Scenario 6

SQL observe :

Interpretation attendue : un delete dans paiement, declenche par orphanRemoval apres le retrait de la
collection, sans appel au delete du repository.

### Scenario 9

SQL observe :

Interpretation attendue : l'insert du contrat peut apparaitre (identifiant IDENTITY), mais l'exception
annule la transaction : aucune ligne n'est conservee.

## 4. Questions

**1. Pourquoi synchroniser les deux cotes d'une relation bidirectionnelle ?**
Seul le cote proprietaire est ecrit en base, mais les objets en memoire ne se mettent pas a jour seuls.
Sans synchronisation, la reponse retournee dans la meme transaction peut montrer un etat different de la base.

**2. Quelle difference entre desaffecter et supprimer ?**
Desaffecter retire seulement le lien (cle etrangere a NULL ou ligne de jointure supprimee) : les deux
entites existent toujours. Supprimer efface la ligne de l'entite. Dans la composition Contrat - Paiement,
retirer un paiement le supprime, car il n'a pas de sens sans son contrat.

**3. Que garantit @Transactional sur ces operations ?**
L'atomicite : toutes les ecritures sont validees ensemble, ou toutes annulees si une RuntimeException
est levee. Les entites chargees restent suivies, donc leurs modifications sont envoyees au commit sans save.

**4. Quel cote possede la relation ManyToMany et quelle table en resulte ?**
Vehicule (il declare @JoinTable ; Equipement utilise mappedBy). La table est
vehicule_equipement (vehicule_id, equipement_id).

## 5. Anomalies SonarQube for IDE

| Fichier | Anomalie | Correction |
|---------|----------|------------|
| | | |
