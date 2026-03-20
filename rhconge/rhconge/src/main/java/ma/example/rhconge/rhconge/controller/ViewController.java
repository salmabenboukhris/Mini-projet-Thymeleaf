package ma.example.rhconge.rhconge.controller;

import ma.example.rhconge.rhconge.entity.DemandeConge;
import ma.example.rhconge.rhconge.entity.Employe;
import ma.example.rhconge.rhconge.entity.TypeConge;
import ma.example.rhconge.rhconge.service.DemandeCongeService;
import ma.example.rhconge.rhconge.service.EmployeService;
import ma.example.rhconge.rhconge.service.TypeCongeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ViewController {
    @Autowired
    private EmployeService employeService;
    @Autowired
    private TypeCongeService typeCongeService;
    @Autowired
    private DemandeCongeService demandeCongeService;

    // Dashboard
    @GetMapping("/")
    public String home() { return "admin/dashboard"; }
    @GetMapping("/admin/dashboard")
    public String dashboard() { return "admin/dashboard"; }

    // Employés
    @GetMapping("/admin/employes")
    public String employeList(Model model) {
        model.addAttribute("employes", employeService.getAllEmployes());
        return "admin/employe_list";
    }
    @GetMapping("/admin/employes/new")
    public String newEmployeForm(Model model) {
        model.addAttribute("employe", new Employe());
        return "admin/employe_form";
    }
    @PostMapping("/admin/employes/save")
    public String saveEmploye(@ModelAttribute Employe employe) {
        employeService.saveEmploye(employe);
        return "redirect:/admin/employes";
    }
    @GetMapping("/admin/employes/edit/{id}")
    public String editEmployeForm(@PathVariable Long id, Model model) {
        model.addAttribute("employe", employeService.getEmploye(id).orElse(new Employe()));
        return "admin/employe_form";
    }
    @GetMapping("/admin/employes/delete/{id}")
    public String deleteEmploye(@PathVariable Long id) {
        employeService.deleteEmploye(id);
        return "redirect:/admin/employes";
    }

    // Types de congé
    @GetMapping("/admin/typesconge")
    public String typeCongeList(Model model) {
        model.addAttribute("types", typeCongeService.getAllTypes());
        return "admin/typeconge_list";
    }
    @GetMapping("/admin/typesconge/new")
    public String newTypeCongeForm(Model model) {
        model.addAttribute("typeConge", new TypeConge());
        return "admin/typeconge_form";
    }
    @PostMapping("/admin/typesconge/save")
    public String saveTypeConge(@ModelAttribute TypeConge typeConge) {
        typeCongeService.saveType(typeConge);
        return "redirect:/admin/typesconge";
    }
    @GetMapping("/admin/typesconge/edit/{id}")
    public String editTypeCongeForm(@PathVariable Long id, Model model) {
        model.addAttribute("typeConge", typeCongeService.getType(id).orElse(new TypeConge()));
        return "admin/typeconge_form";
    }
    @GetMapping("/admin/typesconge/delete/{id}")
    public String deleteTypeConge(@PathVariable Long id) {
        typeCongeService.deleteType(id);
        return "redirect:/admin/typesconge";
    }

    // Statistiques
    @GetMapping("/admin/stats")
    public String stats() { return "admin/stats"; }

    // Demandes de congé
    @GetMapping("/conges/list")
    public String congeList(Model model) {
        model.addAttribute("demandes", demandeCongeService.getAllDemandes());
        return "conges/list";
    }
    @GetMapping("/conges/form")
    public String congeForm(Model model) {
        model.addAttribute("employes", employeService.getAllEmployes());
        model.addAttribute("types", typeCongeService.getAllTypes());
        model.addAttribute("demande", new DemandeConge());
        return "conges/form";
    }
    @PostMapping("/conges/save")
    public String saveDemande(@ModelAttribute DemandeConge demande) {
        demande.setStatut("en attente");
        demandeCongeService.saveDemande(demande);
        return "redirect:/conges/list";
    }
    @GetMapping("/conges/valider/{id}")
    public String validerDemande(@PathVariable Long id) {
        DemandeConge demande = demandeCongeService.getDemande(id).orElse(null);
        if (demande != null) {
            demande.setStatut("accepté");
            demandeCongeService.saveDemande(demande);
        }
        return "redirect:/conges/list";
    }
    @GetMapping("/conges/refuser/{id}")
    public String refuserDemande(@PathVariable Long id) {
        DemandeConge demande = demandeCongeService.getDemande(id).orElse(null);
        if (demande != null) {
            demande.setStatut("refusé");
            demandeCongeService.saveDemande(demande);
        }
        return "redirect:/conges/list";
    }
}
