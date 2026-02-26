import java.util.*;

public class DossierPharmacie {

    private String nom;
    private HashMap<String, Patient> patients;

    public DossierPharmacie(String n) {
        nom = n;
        patients = new HashMap<String, Patient>();
    }

    void nouveauPatient(String nom, String[] ord) {
        String nomMin = nom.toLowerCase();
        Patient p = new Patient(nomMin);
        for (String m : ord) {
            p.ajoutMedicament(m);
        }
        patients.put(nomMin, p);
    }

    public boolean ajoutMedicament(String nom, String m) {
        String nomMin = nom.toLowerCase();
        if (patients.containsKey(nomMin)) {
            patients.get(nomMin).ajoutMedicament(m);
            return true;
        }
        return false;
    }

    public void affichePatient(String nom) {
        String nomMin = nom.toLowerCase();
        if (patients.containsKey(nomMin)) {
            patients.get(nomMin).affiche();
        } else {
            System.out.println("Patient non trouvé");
        }
    }

    public void affiche() {
        System.out.println("Pharmacie : " + nom);
        for (Patient p : patients.values()) {
            p.affiche();
        }
    }

    public Collection<String> affichePatientAvecMedicament(String m) {
        Collection<String> resultat = new ArrayList<String>();
        for (Patient p : patients.values()) {
            if (p.contientMedicament(m)) {
                resultat.add(p.getNom());
            }
        }
        return resultat;
    }
}