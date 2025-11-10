import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SocieteArrayList implements IGestion<Employe> {
    private List<Employe> employes = new ArrayList<>();

    public void ajouterEmploye(Employe e) {
        employes.add(e);
    }

    public boolean rechercherEmploye(String nom) {
        for (Employe e : employes) {
            if (e.getNom().equalsIgnoreCase(nom)) {
                return true;
            }
        }
        return false;
    }

    public boolean rechercherEmploye(Employe e) {
        return employes.contains(e);
    }

    public void supprimerEmploye(Employe e) {
        employes.remove(e);
    }

    public void displayEmploye() {
        for (Employe e : employes) {
            System.out.println(e);
        }
    }

    public void trierEmployeParId() {
        Collections.sort(employes);
    }

    public void trierEmployeParNomDépartementEtGrade() {
        Collections.sort(employes, new Comparator<Employe>() {
            public int compare(Employe e1, Employe e2) {
                int compareNom = e1.getNom().compareToIgnoreCase(e2.getNom());
                if (compareNom != 0) return compareNom;
                int compareDept = e1.getNomDepartement().compareToIgnoreCase(e2.getNomDepartement());
                if (compareDept != 0) return compareDept;
                return Integer.compare(e1.getGrade(), e2.getGrade());
            }
        });
    }
}
