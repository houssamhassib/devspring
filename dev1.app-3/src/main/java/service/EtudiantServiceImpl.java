package service;

import interfaces.EtudiantService;
import model.Etudiant;
import repository.EtudiantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EtudiantServiceImpl implements EtudiantService {

    private final EtudiantRepository repository;

    // Injection via constructor
    public EtudiantServiceImpl(EtudiantRepository repository) {
        this.repository = repository;
    }

    @Override
    public Etudiant ajouterEtudiant(Etudiant etudiant) {
        return repository.save(etudiant);
    }

    public Etudiant modifierEtudiant(Long id, Etudiant etudiant) {
        Etudiant e = repository.findById(id).orElseThrow();
        e.setNom(etudiant.getNom());
        e.setPrenom(etudiant.getPrenom());
        e.setEmail(etudiant.getEmail());
        e.setAge(etudiant.getAge());
        e.setFiliere(etudiant.getFiliere());
        return repository.save(e);
    }

    @Override
    public List<Etudiant> getAllEtudiants() {
        return repository.findAll();
    }

    @Override
    public Etudiant getEtudiantById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    @Override
    public void supprimerEtudiant(Long id) {
        repository.deleteById(id);
    }
}

