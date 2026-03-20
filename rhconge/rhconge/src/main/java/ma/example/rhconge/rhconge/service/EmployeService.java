package ma.example.rhconge.rhconge.service;

import ma.example.rhconge.rhconge.entity.Employe;
import ma.example.rhconge.rhconge.repository.EmployeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeService {
    @Autowired
    private EmployeRepository employeRepository;

    public List<Employe> getAllEmployes() { return employeRepository.findAll(); }
    public Optional<Employe> getEmploye(Long id) { return employeRepository.findById(id); }
    public Employe saveEmploye(Employe employe) { return employeRepository.save(employe); }
    public void deleteEmploye(Long id) { employeRepository.deleteById(id); }
    public List<Employe> getByDepartement(String departement) { return employeRepository.findByDepartement(departement); }
}
