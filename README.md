# AutoLoc

## Recherches (atelier Spring Data JPA)

Les recherches ci-dessous utilisent des méthodes dérivées des repositories. Les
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