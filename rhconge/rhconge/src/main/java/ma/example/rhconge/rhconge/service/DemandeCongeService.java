package ma.example.rhconge.rhconge.service;

import ma.example.rhconge.rhconge.entity.DemandeConge;
import ma.example.rhconge.rhconge.entity.Employe;
import ma.example.rhconge.rhconge.entity.TypeConge;
import ma.example.rhconge.rhconge.repository.DemandeCongeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class DemandeCongeService {
    @Autowired
    private DemandeCongeRepository demandeCongeRepository;

    public List<DemandeConge> getAllDemandes() { return demandeCongeRepository.findAll(); }
    public Optional<DemandeConge> getDemande(Long id) { return demandeCongeRepository.findById(id); }
    public DemandeConge saveDemande(DemandeConge demande) { return demandeCongeRepository.save(demande); }
    public void deleteDemande(Long id) { demandeCongeRepository.deleteById(id); }

    public List<DemandeConge> getByStatut(String statut) { return demandeCongeRepository.findByStatut(statut); }
    public List<DemandeConge> getByDepartement(String departement) { return demandeCongeRepository.findByEmploye_Departement(departement); }
    public List<DemandeConge> getByTypeConge(String libelle) { return demandeCongeRepository.findByTypeConge_Libelle(libelle); }
    public List<DemandeConge> getByPeriode(LocalDate start, LocalDate end) { return demandeCongeRepository.findByDateDebutBetween(start, end); }
    public List<DemandeConge> getByEmployeAndType(Employe employe, TypeConge typeConge) { return demandeCongeRepository.findByEmployeAndTypeConge(employe, typeConge); }
}
