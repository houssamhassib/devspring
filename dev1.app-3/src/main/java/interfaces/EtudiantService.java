package interfaces;

import model.Etudiant;
import java.util.List;

public interface EtudiantService {

    Etudiant ajouterEtudiant(Etudiant etudiant);

    Etudiant modifierEtudiant(Long id, Etudiant etudiant);

    List<Etudiant> getAllEtudiants();

    Etudiant getEtudiantById(Long id);

    void supprimerEtudiant(Long id);
}

