package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.mapper.VehiculeMapper;
import tn.esprit.autoloc.service.VehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeDTO;
import tn.esprit.autoloc.web.dto.VehiculeInputDTO;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
public class VehiculeController {

    private final VehiculeService vehiculeService;
    private final VehiculeMapper vehiculeMapper;

    public VehiculeController(VehiculeService vehiculeService, VehiculeMapper vehiculeMapper) {
        this.vehiculeService = vehiculeService;
        this.vehiculeMapper = vehiculeMapper;
    }

    @GetMapping
    @Operation(summary = "Lister les véhicules")
    public List<VehiculeDTO> findAll() {
        return toDtos(vehiculeService.findAll());
    }

    @GetMapping("/recherche/marque")
    @Operation(summary = "Rechercher les véhicules par marque")
    public List<VehiculeDTO> findByMarque(@RequestParam String marque) {
        return toDtos(vehiculeService.findByMarque(marque));
    }

    @GetMapping("/recherche/categorie")
    @Operation(summary = "Rechercher les véhicules par catégorie")
    public List<VehiculeDTO> findByCategorie(@RequestParam CategorieVehicule categorie) {
        return toDtos(vehiculeService.findByCategorie(categorie));
    }

    @GetMapping("/recherche/disponibles")
    @Operation(summary = "Rechercher les véhicules disponibles")
    public List<VehiculeDTO> findDisponibles() {
        return toDtos(vehiculeService.findByStatut(StatutVehicule.DISPONIBLE));
    }

    @GetMapping("/recherche/marque-contient")
    @Operation(summary = "Rechercher les véhicules par marque partielle")
    public List<VehiculeDTO> searchByMarque(@RequestParam String texte) {
        return toDtos(vehiculeService.searchByMarque(texte));
    }

    @GetMapping("/recherche/modele-commence-par")
    @Operation(summary = "Rechercher les véhicules par préfixe de modèle")
    public List<VehiculeDTO> findByModelePrefix(@RequestParam String prefixe) {
        return toDtos(vehiculeService.findByModelePrefix(prefixe));
    }

    @GetMapping("/recherche/tarif/superieur-a-100")
    @Operation(summary = "Rechercher les véhicules dont le tarif dépasse 100 DT")
    public List<VehiculeDTO> findTarifAbove100() {
        return toDtos(vehiculeService.findByTarifJournalierGreaterThan(BigDecimal.valueOf(100)));
    }

    @GetMapping("/recherche/tarif/inferieur-a-50")
    @Operation(summary = "Rechercher les véhicules dont le tarif est inférieur à 50 DT")
    public List<VehiculeDTO> findTarifBelow50() {
        return toDtos(vehiculeService.findByTarifJournalierLessThan(BigDecimal.valueOf(50)));
    }

    @GetMapping("/recherche/tarif/superieur-ou-egal-a-80")
    @Operation(summary = "Rechercher les véhicules dont le tarif est au moins 80 DT")
    public List<VehiculeDTO> findTarifAtLeast80() {
        return toDtos(vehiculeService.findByTarifJournalierGreaterThanEqual(BigDecimal.valueOf(80)));
    }

    @GetMapping("/recherche/marque-disponible")
    @Operation(summary = "Rechercher les véhicules disponibles par marque")
    public List<VehiculeDTO> findByMarqueAndAvailable(@RequestParam String marque) {
        return toDtos(vehiculeService.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE));
    }

    @GetMapping("/recherche/categorie-suv-berline")
    @Operation(summary = "Rechercher les véhicules SUV ou berlines")
    public List<VehiculeDTO> findSuvOrBerline() {
        return toDtos(vehiculeService.findByCategories(
                List.of(CategorieVehicule.SUV, CategorieVehicule.BERLINE)));
    }

    @GetMapping("/recherche/marque-tarif-inferieur-a-100")
    @Operation(summary = "Rechercher les véhicules par marque avec tarif inférieur à 100 DT")
    public List<VehiculeDTO> findByMarqueAndTarifBelow100(@RequestParam String marque) {
        return toDtos(vehiculeService.findByMarqueAndTarifJournalierLessThan(
                marque, BigDecimal.valueOf(100)));
    }

    @GetMapping("/recherche/disponibles/tarif-croissant")
    @Operation(summary = "Lister les véhicules disponibles par tarif croissant")
    public List<VehiculeDTO> findAvailableByTarifAscending() {
        return toDtos(vehiculeService.findDisponiblesOrderByTarifAsc());
    }

    @GetMapping("/recherche/tarif-decroissant")
    @Operation(summary = "Lister les véhicules par tarif décroissant")
    public List<VehiculeDTO> findByTarifDescending() {
        return toDtos(vehiculeService.findAllOrderByTarifDesc());
    }

    @GetMapping("/agence/{idAgence}")
    @Operation(summary = "Véhicules d'une agence (JPQL)")
    public List<VehiculeDTO> getVehiculesByAgence(@PathVariable Long idAgence) {
        return toDtos(vehiculeService.getVehiculesByAgence(idAgence));
    }

    @GetMapping("/statistiques/par-agence")
    @Operation(summary = "Nombre de véhicules par agence (JPQL)")
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un véhicule")
    public VehiculeDTO findById(@PathVariable Long id) {
        return vehiculeMapper.toDto(vehiculeService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Créer un véhicule")
    public ResponseEntity<VehiculeDTO> create(@RequestBody VehiculeInputDTO input) {
        Vehicule created = vehiculeService.ajouter(vehiculeMapper.toEntity(input));
        return ResponseEntity.ok(vehiculeMapper.toDto(created));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un véhicule")
    public VehiculeDTO update(@PathVariable Long id, @RequestBody VehiculeInputDTO input) {
        Vehicule updated = vehiculeService.modifier(id, vehiculeMapper.toEntity(input));
        return vehiculeMapper.toDto(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un véhicule")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        vehiculeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/affecter-agence/{idAgence}")
    @Operation(summary = "Rattacher un véhicule à une agence (@ManyToOne)")
    public ResponseEntity<VehiculeDTO> affecterAgence(@PathVariable Long id,
                                                       @PathVariable Long idAgence) {
        Vehicule updated = vehiculeService.affecterVehicule(id, idAgence);
        return ResponseEntity.ok(vehiculeMapper.toDto(updated));
    }

    @PutMapping("/{id}/equipements/{idEquipement}")
    @Operation(summary = "Installer un équipement sur un véhicule (@ManyToMany)")
    public ResponseEntity<VehiculeDTO> affecterEquipement(@PathVariable Long id,
                                                           @PathVariable Long idEquipement) {
        Vehicule updated = vehiculeService.affecterEquipement(id, idEquipement);
        return ResponseEntity.ok(vehiculeMapper.toDto(updated));
    }

    @DeleteMapping("/{id}/equipements/{idEquipement}")
    @Operation(summary = "Retirer un équipement d'un véhicule (@ManyToMany)")
    public ResponseEntity<VehiculeDTO> desaffecterEquipement(@PathVariable Long id,
                                                              @PathVariable Long idEquipement) {
        Vehicule updated = vehiculeService.desaffecterEquipement(id, idEquipement);
        return ResponseEntity.ok(vehiculeMapper.toDto(updated));
    }

    private List<VehiculeDTO> toDtos(Collection<Vehicule> vehicules) {
        return vehicules.stream().map(vehiculeMapper::toDto).toList();
    }
}
