package ma.example.rhconge.rhconge.repository;

import ma.example.rhconge.rhconge.entity.DemandeConge;
import ma.example.rhconge.rhconge.entity.Employe;
import ma.example.rhconge.rhconge.entity.TypeConge;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface DemandeCongeRepository extends JpaRepository<DemandeConge, Long> {
    List<DemandeConge> findByStatut(String statut);
    List<DemandeConge> findByEmploye_Departement(String departement);
    List<DemandeConge> findByTypeConge_Libelle(String libelle);
    List<DemandeConge> findByDateDebutBetween(LocalDate start, LocalDate end);
    List<DemandeConge> findByEmployeAndTypeConge(Employe employe, TypeConge typeConge);
}
