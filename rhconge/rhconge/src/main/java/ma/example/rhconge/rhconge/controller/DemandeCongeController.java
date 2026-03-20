package ma.example.rhconge.rhconge.controller;

import ma.example.rhconge.rhconge.entity.DemandeConge;
import ma.example.rhconge.rhconge.service.DemandeCongeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/demandes-conge")
@CrossOrigin(origins = "*")
public class DemandeCongeController {
    @Autowired
    private DemandeCongeService demandeCongeService;

    @GetMapping
    public List<DemandeConge> getAll() { return demandeCongeService.getAllDemandes(); }

    @GetMapping("/{id}")
    public Optional<DemandeConge> getById(@PathVariable Long id) { return demandeCongeService.getDemande(id); }

    @PostMapping
    public DemandeConge create(@RequestBody DemandeConge demande) { return demandeCongeService.saveDemande(demande); }

    @PutMapping("/{id}")
    public DemandeConge update(@PathVariable Long id, @RequestBody DemandeConge demande) {
        demande.setId(id);
        return demandeCongeService.saveDemande(demande);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { demandeCongeService.deleteDemande(id); }

    @GetMapping("/statut/{statut}")
    public List<DemandeConge> getByStatut(@PathVariable String statut) {
        return demandeCongeService.getByStatut(statut);
    }

    @GetMapping("/departement/{departement}")
    public List<DemandeConge> getByDepartement(@PathVariable String departement) {
        return demandeCongeService.getByDepartement(departement);
    }

    @GetMapping("/type/{libelle}")
    public List<DemandeConge> getByType(@PathVariable String libelle) {
        return demandeCongeService.getByTypeConge(libelle);
    }

    @GetMapping("/periode")
    public List<DemandeConge> getByPeriode(@RequestParam String start, @RequestParam String end) {
        return demandeCongeService.getByPeriode(LocalDate.parse(start), LocalDate.parse(end));
    }
}
