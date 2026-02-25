package medmanager;
import java.time.LocalDate;
import java.time.Period;
public class Patient {

    private String id;
    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private String groupeSanguin;
    private String telephone;   // ← ajouté

    public Patient(String id, String nom, String prenom, LocalDate dateNaissance) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
    }

    // ✅ GETTERS
    public String getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public LocalDate getDateNaissance() { return dateNaissance; }
    public String getGroupeSanguin() { return groupeSanguin; }
    public String getTelephone() { return telephone; }

    public int getAge() {
        return Period.between(dateNaissance, LocalDate.now()).getYears();
    }

    public String getIdentiteComplete() {
        return prenom + " " + nom;
    }

    // ✅ SETTERS
    public void setGroupeSanguin(String groupeSanguin) {
        this.groupeSanguin = groupeSanguin;
    }

    public void setTelephone(String telephone) {

        if (telephone != null &&
            telephone.matches("[+\\d\\s]{10,}")) { //<- Exercice 1

            this.telephone = telephone;

        } else {
            System.out.println("⚠ Numéro invalide !");
        }
    }
    //Méthode utilisé pour Exercice 3:
    public void setNom(String nom) { 
    	this.nom = nom; 
    	}
    public void setPrenom(String prenom) { 
    	this.prenom = prenom; 
    	}
    // Utilisé pour Exercice 5:
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Patient)) return false;
        Patient p = (Patient) obj;
        return this.id.equals(p.id); 
    }
    @Override
    public int hashCode() {
        return id.hashCode();
    }
}