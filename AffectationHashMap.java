import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class AffectationHashMap {

    private HashMap<Employe, Departement> map = new HashMap<>();

    // 2. Ajouter employé + département
    public void ajouterEmployeDepartement(Employe e, Departement d) {
        if (map.containsKey(e)) {
            System.out.println("Erreur : cet employé est déjà affecté à un département !");
        } else {
            map.put(e, d);
        }
    }

    // 3a. Afficher employés + départements
    public void afficherEmployesEtDepartements() {
        if (map.isEmpty()) {
            System.out.println("Aucune affectation.");
        } else {
            for (Map.Entry<Employe, Departement> entry : map.entrySet()) {
                System.out.println(entry.getKey() + " --> " + entry.getValue());
            }
        }
    }

    // 4. Supprimer employé
    public void supprimerEmploye(Employe e) {
        map.remove(e);
    }

    // 5. Supprimer affectation précise
    public void supprimerEmployeEtDepartement(Employe e, Departement d) {
        if (map.containsKey(e) && map.get(e).equals(d)) {
            map.remove(e);
        }
    }

    // 6. Afficher employés
    public void afficherEmployes() {
        for (Employe e : map.keySet()) {
            System.out.println(e);
        }
    }

    // 7. Afficher départements
    public void afficherDepartements() {
        for (Departement d : map.values()) {
            System.out.println(d);
        }
    }

    // 8. Rechercher employé
    public boolean rechercherEmploye(Employe e) {
        return map.containsKey(e);
    }

    // 9. Rechercher département
    public boolean rechercherDepartement(Departement d) {
        return map.containsValue(d);
    }

    // 10. Trier selon ID employé
    public TreeMap<Employe, Departement> trierMap() {
        return new TreeMap<>(map);
    }
}
