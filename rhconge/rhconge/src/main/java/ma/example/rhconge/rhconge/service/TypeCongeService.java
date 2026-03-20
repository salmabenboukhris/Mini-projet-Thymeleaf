package ma.example.rhconge.rhconge.service;

import ma.example.rhconge.rhconge.entity.TypeConge;
import ma.example.rhconge.rhconge.repository.TypeCongeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TypeCongeService {
    @Autowired
    private TypeCongeRepository typeCongeRepository;

    public List<TypeConge> getAllTypes() { return typeCongeRepository.findAll(); }
    public Optional<TypeConge> getType(Long id) { return typeCongeRepository.findById(id); }
    public TypeConge saveType(TypeConge typeConge) { return typeCongeRepository.save(typeConge); }
    public void deleteType(Long id) { typeCongeRepository.deleteById(id); }
}
