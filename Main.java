public class Main {
    public static void main(String[] args) {

        DossierPharmacie d = new DossierPharmacie("PharmaPlus");

        String[] ord1 = {"Doliprane", "VitamineC"};
        d.nouveauPatient("Ali", ord1);

        String[] ord2 = {"Aspirine"};
        d.nouveauPatient("Sana", ord2);

        d.ajoutMedicament("Ali", "Sirop");

        d.affiche();

        System.out.println(d.affichePatientAvecMedicament("Aspirine"));
    }
}