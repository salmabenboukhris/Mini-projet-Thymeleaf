package ma.example.rhconge.rhconge.config;

import ma.example.rhconge.rhconge.entity.Employe;
import ma.example.rhconge.rhconge.entity.TypeConge;
import ma.example.rhconge.rhconge.entity.DemandeConge;
import ma.example.rhconge.rhconge.repository.EmployeRepository;
import ma.example.rhconge.rhconge.repository.TypeCongeRepository;
import ma.example.rhconge.rhconge.repository.DemandeCongeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.LocalDate;

@Configuration
public class DataInit {
    @Bean
    CommandLineRunner initData(EmployeRepository employeRepo, TypeCongeRepository typeCongeRepo, DemandeCongeRepository demandeRepo) {
        return args -> {
            // Employés
            employeRepo.save(new Employe(null, "Dalila Hawari", "DELPHI", LocalDate.of(2015, 3, 1)));
            employeRepo.save(new Employe(null, "Jihad Mouhib", "TAKATA PETRI", LocalDate.of(2016, 5, 10)));
            employeRepo.save(new Employe(null, "Lamiae El Garti", "PREMO", LocalDate.of(2017, 7, 15)));
            employeRepo.save(new Employe(null, "Mohammed Zeggaf", "SEBN", LocalDate.of(2018, 9, 20)));
            employeRepo.save(new Employe(null, "Salah Sabik", "RENAULT TANGER MED", LocalDate.of(2019, 11, 5)));
            employeRepo.save(new Employe(null, "Nabila Ouchicha", "TRONICO ATLAS", LocalDate.of(2020, 1, 12)));
            employeRepo.save(new Employe(null, "Driss Salioui", "SOURIAU MAROC", LocalDate.of(2021, 2, 18)));
            employeRepo.save(new Employe(null, "Hamida Ghoumarti", "COMPONENTES DE AUTOMOCION MARROQUIES", LocalDate.of(2022, 4, 22)));

            // Types de congé
            TypeConge annuel = typeCongeRepo.save(new TypeConge(null, "Annuel", 30));
            TypeConge maladie = typeCongeRepo.save(new TypeConge(null, "Maladie", 15));
            TypeConge maternité = typeCongeRepo.save(new TypeConge(null, "Maternité", 90));

            // Demandes de congé
            Employe emp1 = employeRepo.findAll().get(0);
            Employe emp2 = employeRepo.findAll().get(1);
            demandeRepo.save(new DemandeConge(null, LocalDate.of(2026, 4, 1), LocalDate.of(2026, 4, 10), "accepté", "Vacances", emp1, annuel));
            demandeRepo.save(new DemandeConge(null, LocalDate.of(2026, 3, 15), LocalDate.of(2026, 3, 20), "en attente", "Maladie", emp2, maladie));
        };
    }
}
