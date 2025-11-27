package ciupTests;
import java.util.ArrayList;

import modeles.*;

public class RestoUTest {
    
    //---------------------------
    // ATTRIBUTS
    //---------------------------
    private RestosU resto;
    private Maison maison;
    private Menu menu1;
    private Menu menu2;
    private Directeur directeur;

    public static void main(String[] args) {
        RestoUTest test = new RestoUTest();
        
        // Tests ajouterMenu()
        test.ajouterMenu_NormalCase_MenuAdded();
        test.ajouterMenu_NullInput_ThrowsIllegalArgumentException();
        
        // Tests supprimerMenu()
        test.supprimerMenu_ValidIndex_MenuRemoved();
        test.supprimerMenu_InvalidIndex_ThrowsIndexOutOfBoundsException();
        
        // Tests setCapacite()
        test.setCapacite_NegativeInput_ThrowsIllegalArgumentException();
        
        // Tests setMaison()
        test.setMaison_ValidInput_UpdatesHouseAndBidirectionalRelation();
        
        // Tests getMenu()
        test.getMenu_InvalidIndex_ThrowsIndexOutOfBounds();
        test.getMenu_ValidIndex_ReturnsCorrectMenu();
                    
        System.out.println("All RestosU tests passed.");
    }
    
    //---------------------------
    // SETUP
    //---------------------------
    private void setup() {
    	directeur = new Directeur();
        maison = new MaisonResidentielle(100, "Maison Test", directeur, 48.8,  2.3, 100, "Test");
        resto = new RestosU(maison, "Resto Test", 100, "Type Test");
        menu1 = new Menu(1, 1, 2023);
        menu2 = new Menu(2, 2, 2023);
    }

    //---------------------------
    // TESTS AJOUTERMENU
    //---------------------------
    private void ajouterMenu_NormalCase_MenuAdded() {
        setup();
        int initialSize = resto.getMenus().size();
        
        resto.ajouterMenu(menu1);
        
        assert(resto.getMenus().size() == initialSize + 1);
        assert(resto.getMenus().contains(menu1));
        System.out.println("ajouterMenu_NormalCase_MenuAdded passed.");
    }

    private void ajouterMenu_NullInput_ThrowsIllegalArgumentException() {
        setup();
        try {
            resto.ajouterMenu(null);
            assert(false);
        } catch (IllegalArgumentException e) {
            assert(true);
        }
        System.out.println("ajouterMenu_NullInput_ThrowsIllegalArgumentException passed.");
    }

    //---------------------------
    // TESTS SUPPRIMERMENU
    //---------------------------
    private void supprimerMenu_ValidIndex_MenuRemoved() {
        setup();
        resto.ajouterMenu(menu1);
        int initialSize = resto.getMenus().size();
        
        resto.supprimerMenu(0);
        
        assert(resto.getMenus().size() == initialSize - 1);
        assert(!resto.getMenus().contains(menu1));
        System.out.println("supprimerMenu_ValidIndex_MenuRemoved passed.");
    }

    private void supprimerMenu_InvalidIndex_ThrowsIndexOutOfBoundsException() {
        setup();
        try {
            resto.supprimerMenu(-1);
            assert(false);
        } catch (IndexOutOfBoundsException e) {
            assert(true);
        }
        System.out.println("supprimerMenu_InvalidIndex_ThrowsIndexOutOfBoundsException passed.");
    }

    //---------------------------
    // TESTS SETCAPACITE
    //---------------------------
    private void setCapacite_NegativeInput_ThrowsIllegalArgumentException() {
        setup();
        try {
            resto.setCapacite(-1);
            assert(false);
        } catch (IllegalArgumentException e) {
            assert(true);
        }
        System.out.println("setCapacite_NegativeInput_ThrowsIllegalArgumentException passed.");
    }

    //---------------------------
    // TESTS SETMAISON
    //---------------------------
    private void setMaison_ValidInput_UpdatesHouseAndBidirectionalRelation() {
        setup();
        Maison newMaison = new MaisonResidentielle(101, "Maison Test", directeur, 48.8,  2.3, 100, "Test");
        
        resto.setMaison(newMaison);
        
        assert(resto.getMaison() == newMaison);
        assert(newMaison.getRestosU().contains(resto));
        System.out.println("setMaison_ValidInput_UpdatesHouseAndBidirectionalRelation passed.");
    }
    
    //---------------------------
    // TESTS GETMENU
    //---------------------------
    
    private void getMenu_InvalidIndex_ThrowsIndexOutOfBounds() {
        setup();
        try {
            resto.getMenu(-1);
            assert(false);
        } catch (IndexOutOfBoundsException e) {
            assert(true);
        }
        System.out.println("getMenu_InvalidIndex_ThrowsIndexOutOfBounds passed.");
    }
    
    private void getMenu_ValidIndex_ReturnsCorrectMenu() {
        setup();
        resto.ajouterMenu(menu1);
        assert(resto.getMenu(0) == menu1);
        System.out.println("getMenu_ValidIndex_ReturnsCorrectMenu passed.");
    }
}