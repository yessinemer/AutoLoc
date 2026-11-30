package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.service.MaintenanceService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/maintenances")
public class MaintenanceController extends AbstractCrudController<Maintenance> {

    private final MaintenanceService maintenanceService;

    public MaintenanceController(MaintenanceService maintenanceService) {
        super(maintenanceService);
        this.maintenanceService = maintenanceService;
    }

    @GetMapping("/recherche/date-fin-entre")
    @Operation(summary = "Rechercher les maintenances dont la date de fin est comprise entre deux dates")
    public List<Maintenance> findByDateFinBetween(@RequestParam LocalDate debut,
                                                   @RequestParam LocalDate fin) {
        return maintenanceService.findByDateFinBetween(debut, fin);
    }
}
