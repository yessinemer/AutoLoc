package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.AgenceService;

import java.util.List;

@RestController
@RequestMapping("/api/agences")
public class AgenceController extends AbstractCrudController<Agence> {

    private final AgenceService agenceService;

    public AgenceController(AgenceService agenceService) {
        super(agenceService);
        this.agenceService = agenceService;
    }

    @GetMapping("/recherche/ville")
    @Operation(summary = "Rechercher les agences par ville")
    public List<Agence> findByVille(@RequestParam String ville) {
        return agenceService.findByVille(ville);
    }

    @GetMapping("/recherche/nom-contient")
    @Operation(summary = "Rechercher les agences dont le nom contient un texte")
    public List<Agence> searchByNom(@RequestParam String texte) {
        return agenceService.searchByNom(texte);
    }

    @GetMapping("/recherche/nom-termine-par")
    @Operation(summary = "Rechercher les agences dont le nom se termine par un suffixe")
    public List<Agence> findByNomSuffix(@RequestParam String suffixe) {
        return agenceService.findByNomSuffix(suffixe);
    }
}
