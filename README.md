# AutoLoc

API REST de gestion d'une agence de location de véhicules (Spring Boot, Spring Data JPA, MySQL).
Documentation interactive : Swagger UI à `http://localhost:8081/swagger-ui/index.html`.

## Recherches (atelier Spring Data JPA — méthodes dérivées)

Les recherches ci-dessous utilisent des méthodes dérivées des repositories (aucune requête JPQL ni SQL native). Les
dates sont au format ISO `yyyy-MM-dd`; les catégories et statuts sont les noms
des enums du projet. Les routes sont aussi consultables dans Swagger UI à
`/swagger-ui/index.html`.

### Véhicules

| Route | Paramètres | Résultat |
|---|---|---|
| `GET /api/vehicules/recherche/marque` | `marque` | Marque exacte, sans distinction de casse |
| `GET /api/vehicules/recherche/categorie` | `categorie` | Catégorie exacte |
| `GET /api/vehicules/recherche/disponibles` | — | Statut `DISPONIBLE` |
| `GET /api/vehicules/recherche/marque-contient` | `texte` | Marque contenant le texte, sans distinction de casse |
| `GET /api/vehicules/recherche/modele-commence-par` | `prefixe` | Modèle commençant par le préfixe |
| `GET /api/vehicules/recherche/tarif/superieur-a-100` | — | Tarif supérieur à 100 DT |
| `GET /api/vehicules/recherche/tarif/inferieur-a-50` | — | Tarif inférieur à 50 DT |
| `GET /api/vehicules/recherche/tarif/superieur-ou-egal-a-80` | — | Tarif supérieur ou égal à 80 DT |
| `GET /api/vehicules/recherche/marque-disponible` | `marque` | Marque exacte et statut `DISPONIBLE` |
| `GET /api/vehicules/recherche/categorie-suv-berline` | — | Catégorie `SUV` ou `BERLINE` |
| `GET /api/vehicules/recherche/marque-tarif-inferieur-a-100` | `marque` | Marque exacte et tarif inférieur à 100 DT |
| `GET /api/vehicules/recherche/disponibles/tarif-croissant` | — | Véhicules disponibles, tarif croissant |
| `GET /api/vehicules/recherche/tarif-decroissant` | — | Tous les véhicules, tarif décroissant |

### Agences

| Route | Paramètres | Résultat |
|---|---|---|
| `GET /api/agences/recherche/ville` | `ville` | Ville exacte, sans distinction de casse |
| `GET /api/agences/recherche/nom-contient` | `texte` | Nom contenant le texte, sans distinction de casse |
| `GET /api/agences/recherche/nom-termine-par` | `suffixe` | Nom se terminant par le suffixe |

### Réservations et maintenances

| Route | Paramètres | Résultat |
|---|---|---|
| `GET /api/reservations/recherche/date-debut-apres` | `date` | Date de début postérieure à la date donnée |
| `GET /api/reservations/recherche/date-fin-avant` | `date` | Date de fin antérieure à la date donnée |
| `GET /api/maintenances/recherche/date-fin-entre` | `debut`, `fin` | Date de fin comprise entre les deux dates |

## Requêtes JPQL (atelier JPQL — `@Query`)

Ces requêtes sont écrites avec `@Query` dans les repositories, appelées par les services, puis exposées par les contrôleurs.

| Route | Paramètres | Résultat | Repository |
|---|---|---|---|
| `GET /api/vehicules/agence/{idAgence}` | `idAgence` (chemin) | Véhicules d'une agence (DTO) | `VehiculeRepository.getVehiculesByAgence` |
| `GET /api/vehicules/statistiques/par-agence` | — | Nombre de véhicules par agence, paires `[idAgence, nombre]` | `VehiculeRepository.countVehiculesByAgence` |
| `GET /api/reservations/par-client/{idClient}` | `idClient` (chemin) | Réservations d'un client | `ReservationRepository.getReservationsByClient` |
| `GET /api/reservations/statistiques/par-client` | — | Nombre de réservations par client, paires `[idClient, nombre]` | `ReservationRepository.countReservationsByClient` |

## Affectations et désaffectations (relations JPA)

| Scénario | Relation | Route | Effet en base |
|---|---|---|---|
| Employé → agence | `@ManyToOne` | `PUT /api/employes/{id}/affecter/{idAgence}` | Met à jour `employe.agence_id` |
| Employé : retrait d'agence | `@ManyToOne` | `PUT /api/employes/{id}/desaffecter` | `employe.agence_id` devient `NULL` |
| Véhicule → agence | `@ManyToOne` | `PUT /api/vehicules/{id}/affecter-agence/{idAgence}` | Met à jour `vehicule.agence_id` |
| Installer un équipement | `@ManyToMany` | `PUT /api/vehicules/{id}/equipements/{idEquipement}` | Ajoute une ligne dans `vehicule_equipement` |
| Retirer un équipement | `@ManyToMany` | `DELETE /api/vehicules/{id}/equipements/{idEquipement}` | Supprime la ligne de `vehicule_equipement` |

Erreurs : `404` si un identifiant n'existe pas, `400` si l'opération est incohérente
(employé sans agence à désaffecter, équipement déjà installé ou absent).

## Tarification (patron Strategy)

| Route | Paramètres | Résultat |
|---|---|---|
| `GET /api/tarification/types` | — | Politiques disponibles : `STANDARD`, `WEEKEND`, `LONGUE_DUREE`, `ENTREPRISE` |
| `GET /api/tarification` | `type`, `vehiculeId`, `jours` | Montant total de la location |

## DTO (MapStruct)

Les véhicules ne sont plus exposés sous forme d'entité JPA :

- `VehiculeInputDTO` : corps des requêtes `POST` et `PUT` (sans identifiant ni relation).
- `VehiculeDTO` : réponse (avec `nomAgence` et `libellesEquipements`).
- `VehiculeMapper` : conversion entité ↔ DTO.

## Organisation du code

| Dossier | Rôle |
|---|---|
| `domain` | Entités JPA et énumérations |
| `repository` | Repositories Spring Data JPA (méthodes dérivées et `@Query`) |
| `service` | Logique métier, validation (`VehiculeValidator`), journalisation |
| `tarification` | Stratégies de calcul tarifaire |
| `document` | Génération de factures (PDF, Excel) via `FactureFactory` |
| `mapper`, `web/dto` | Conversion entité ↔ DTO |
| `web/controller` | Contrôleurs REST et gestion des erreurs |
