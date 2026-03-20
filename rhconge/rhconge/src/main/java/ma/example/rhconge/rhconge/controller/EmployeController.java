package ma.example.rhconge.rhconge.controller;

import ma.example.rhconge.rhconge.entity.Employe;
import ma.example.rhconge.rhconge.service.EmployeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employes")
@CrossOrigin(origins = "*")
public class EmployeController {
    @Autowired
    private EmployeService employeService;

    @GetMapping
    public List<Employe> getAll() { return employeService.getAllEmployes(); }

    @GetMapping("/{id}")
    public Optional<Employe> getById(@PathVariable Long id) { return employeService.getEmploye(id); }

    @PostMapping
    public Employe create(@RequestBody Employe employe) { return employeService.saveEmploye(employe); }

    @PutMapping("/{id}")
    public Employe update(@PathVariable Long id, @RequestBody Employe employe) {
        employe.setId(id);
        return employeService.saveEmploye(employe);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { employeService.deleteEmploye(id); }

    @GetMapping("/departement/{departement}")
    public List<Employe> getByDepartement(@PathVariable String departement) {
        return employeService.getByDepartement(departement);
    }
}
