package ciupTests;
import modeles.*;

public class CIUPTest {
	//---------------------------
	// ATTRIBUTS
	//---------------------------
    private CIUP ciup;
    private Directeur directeur;


    public static void main(String[] args) {
        CIUPTest test = new CIUPTest();
        
        test.ajouterMaison_InputMaisonResidentielle_ExpectedHouseAdded();
        test.ajouterMaison_NullInput_ThrowsIllegalArgumentException();
        
        test.supprimerMaison_ExistingHouse_ExpectedRemovalOfTheHouse();
        test.supprimerMaison_NonExistingHouse_ExpectedNoChange();
        test.supprimerMaison_UniqueHouse_ExpectedEmptyArrayList();
        
        System.out.println("All CIUP tests passed.");
    }

    
	//---------------------------
	// SETUP
	//---------------------------
    private void setup(int nbMaisons) {
        ciup = new CIUP();
        directeur = new Directeur();
        
        for (int i = 0; i < nbMaisons; i++) {
            MaisonResidentielle maison = new MaisonResidentielle(i, "Maison" + i, directeur, 48.8 + (i * 0.01),  2.3 + (i * 0.01), 100, "Test");                           
            ciup.ajouterMaison(maison);
        }
    }
    
	//---------------------------
	// TESTS AJOUTERMAISON
	//---------------------------
    private void ajouterMaison_InputMaisonResidentielle_ExpectedHouseAdded() {
        setup(1);
        MaisonResidentielle maison = new MaisonResidentielle(
            99, "Maison", directeur, 48.9, 2.4, 150, "Suisse");
        
        int initialSize = ciup.getListeMaison().size();
        ciup.ajouterMaison(maison);
        
        assert(ciup.getListeMaison().size() == initialSize + 1);
        assert(ciup.getListeMaison().contains(maison));
        System.out.println("ajouterMaison_InputMaisonResidentielle_ExpectedHouseAdded passed.");
    }
    
    
    private void ajouterMaison_NullInput_ThrowsIllegalArgumentException() {
        setup(1);
        try {
            ciup.ajouterMaison(null);
            assert(false);
        } catch (IllegalArgumentException e) {
            assert(true);
        }
        System.out.println("ajouterMaison_NullInput_ThrowsIllegalArgumentException passed.");
    }
    
	//---------------------------
	// TESTS SUPPRIMERMAISON
	//---------------------------
    private void supprimerMaison_ExistingHouse_ExpectedRemovalOfTheHouse() {
        setup(2);
        MaisonResidentielle houseToRemove = ciup.getListeMaison().get(0);
        int initialSize = ciup.getListeMaison().size();
        
        ciup.supprimerMaison(houseToRemove);
        
        assert(ciup.getListeMaison().size() == initialSize - 1);
        assert(!ciup.getListeMaison().contains(houseToRemove));
        System.out.println("supprimerMaison_ExistingHouse_ExpectedRemovalOfTheHouse passed.");
    }
    
    private void supprimerMaison_NonExistingHouse_ExpectedNoChange() {
        setup(1);
        MaisonResidentielle maisonInexistante = new MaisonResidentielle(999, "maisonInexistante", directeur, 50.0, 3.0, 200, "Française");
        
        int initialSize = ciup.getListeMaison().size();
        ciup.supprimerMaison(maisonInexistante);
        
        assert(ciup.getListeMaison().size() == initialSize);
        System.out.println("supprimerMaison_NonExistingHouse_ExpectedNoChange passed.");
    }
    
    private void supprimerMaison_UniqueHouse_ExpectedEmptyArrayList() {
        setup(1);
        MaisonResidentielle maisonUnique = ciup.getListeMaison().get(0);          
        ciup.supprimerMaison(maisonUnique);         
        assert(ciup.getListeMaison().isEmpty()) : "List should be empty after removing the only house";
        System.out.println("supprimerMaison_UniqueHouse_ExpectedEmptyArrayList passed.");
    }
}
    
