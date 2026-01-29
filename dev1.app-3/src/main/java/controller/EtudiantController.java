package controller;



import interfaces.EtudiantService;
import model.Etudiant;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
@CrossOrigin("*")
public class EtudiantController {

    private final EtudiantService service;

    public EtudiantController(EtudiantService service) {
        this.service = service;
    }

    // ➕ Ajouter un étudiant
    @PostMapping
    public Etudiant ajouter(@RequestBody Etudiant etudiant) {
    	return service.ajouterEtudiant(etudiant);
    }

    // ✏️ Modifier un étudiant
    @PutMapping("/{id}")
    public Etudiant modifier(@PathVariable Long id, @RequestBody Etudiant etudiant) {
        return service.modifierEtudiant(id, etudiant);
    }

    // 📄 Liste des étudiants
    @GetMapping
    public List<Etudiant> getAll() {
        return service.getAllEtudiants();
    }

    // 🔍 Étudiant par ID
    @GetMapping("/{id}")
    public Etudiant getById(@PathVariable Long id) {
        return service.getEtudiantById(id);
    }

    // ❌ Supprimer étudiant
    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        service.supprimerEtudiant(id);
    }
}

