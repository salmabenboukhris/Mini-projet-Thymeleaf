package ma.example.rhconge.rhconge.repository;

import ma.example.rhconge.rhconge.entity.Employe;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EmployeRepository extends JpaRepository<Employe, Long> {
    List<Employe> findByDepartement(String departement);
}
