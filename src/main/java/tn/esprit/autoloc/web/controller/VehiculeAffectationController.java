package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.mapper.VehiculeMapper;
import tn.esprit.autoloc.service.VehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeDTO;

@RestController
@RequestMapping("/api/vehicules")
public class VehiculeAffectationController {

    private final VehiculeService vehiculeService;
    private final VehiculeMapper vehiculeMapper;

    public VehiculeAffectationController(VehiculeService vehiculeService,
                                         VehiculeMapper vehiculeMapper) {
        this.vehiculeService = vehiculeService;
        this.vehiculeMapper = vehiculeMapper;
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
}
