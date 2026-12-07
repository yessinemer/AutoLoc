package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.service.EmployeService;

@RestController
@RequestMapping("/api/employes")
public class EmployeAffectationController {

    private final EmployeService employeService;

    public EmployeAffectationController(EmployeService employeService) {
        this.employeService = employeService;
    }

    @PutMapping("/{id}/desaffecter")
    @Operation(summary = "Désaffecter un employé de son agence")
    public ResponseEntity<Employe> desaffecter(@PathVariable Long id) {
        return ResponseEntity.ok(employeService.desaffecterEmploye(id));
    }

    @PutMapping("/{id}/affecter/{idAgence}")
    @Operation(summary = "Affecter un employé à une agence")
    public ResponseEntity<Employe> affecter(@PathVariable Long id,
                                             @PathVariable Long idAgence) {
        return ResponseEntity.ok(employeService.affecterEmploye(id, idAgence));
    }
}
