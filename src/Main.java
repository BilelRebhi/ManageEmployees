//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

                SocieteArrayList societe = new SocieteArrayList();

                Employe e1 = new Employe(1, "rebhi", "bilel", "IT", 3);
                Employe e2 = new Employe(2, "Trabelsi", "Sami", "RH", 2);
                Employe e3 = new Employe(3, "zayen", "Rami", "IT", 1);

                societe.ajouterEmploye(e1);
                societe.ajouterEmploye(e2);
                societe.ajouterEmploye(e3);

                System.out.println("Liste des employés :");
                societe.displayEmploye();

                System.out.println("\nRecherche par nom (rebhi) : " + societe.rechercherEmploye("rebhi"));
                System.out.println("Recherche par objet (e2) : " + societe.rechercherEmploye(e2));

                System.out.println("\nSuppression de e3...");
                societe.supprimerEmploye(e3);
                societe.displayEmploye();

                System.out.println("\nTri par ID :");
                societe.trierEmployeParId();
                societe.displayEmploye();

                System.out.println("\nTri par Nom, Département et Grade :");
                societe.trierEmployeParNomDépartementEtGrade();
                societe.displayEmploye();
            }
        }

