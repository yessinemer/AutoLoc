package tn.esprit.autoloc.web.controller;

import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.service.EmployeService;

/**
 * Contrôleur REST pour les employés.
 * <p>
 */
@RestController
@RequestMapping("/api/employes")
public class EmployeController extends AbstractCrudController<Employe> {

    public EmployeController(EmployeService employeService) {
        super(employeService);
    }
}
