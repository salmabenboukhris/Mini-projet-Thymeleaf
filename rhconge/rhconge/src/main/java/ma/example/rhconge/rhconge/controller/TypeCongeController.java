package ma.example.rhconge.rhconge.controller;

import ma.example.rhconge.rhconge.entity.TypeConge;
import ma.example.rhconge.rhconge.service.TypeCongeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/types-conge")
@CrossOrigin(origins = "*")
public class TypeCongeController {
    @Autowired
    private TypeCongeService typeCongeService;

    @GetMapping
    public List<TypeConge> getAll() { return typeCongeService.getAllTypes(); }

    @GetMapping("/{id}")
    public Optional<TypeConge> getById(@PathVariable Long id) { return typeCongeService.getType(id); }

    @PostMapping
    public TypeConge create(@RequestBody TypeConge typeConge) { return typeCongeService.saveType(typeConge); }

    @PutMapping("/{id}")
    public TypeConge update(@PathVariable Long id, @RequestBody TypeConge typeConge) {
        typeConge.setId(id);
        return typeCongeService.saveType(typeConge);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { typeCongeService.deleteType(id); }
}
