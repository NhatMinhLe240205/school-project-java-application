package ciupTests;
import modeles.*;

public class PlatTest {
    
    //---------------------------
    // ATTRIBUTS
    //---------------------------
    private Plat plat;
    private Menu menu;
    private Plat plat2;

    public static void main(String[] args) {
        PlatTest test = new PlatTest();
        
        // Tests setPrix()
        test.setPrix_ValidInput_UpdatesPriceToInput();
        test.setPrix_ZeroInput_SetsPriceToZero();
        test.setPrix_InvalidNegativeInput_ThrowsIllegalArgumentException();
        
        // Tests setMenu()
        test.setMenu_ValidInput_UpdatesMenu();
                    
        System.out.println("All Plat tests passed.");
    }
    
    //---------------------------
    // SETUP
    //---------------------------
    private void setup() {
        menu = new Menu(15, 10, 2023);
        plat = new Plat(menu, "Plat Test", 10);
        plat2 = new Plat(menu, "Dessert Test", 5);
    }

    //---------------------------
    // TESTS SETPRIX
    //---------------------------
    private void setPrix_ValidInput_UpdatesPriceToInput() {
        setup();
        int newPrice = 15;
        plat.setPrix(newPrice);
        assert(plat.getPrix() == newPrice);
        System.out.println("setPrix_ValidInput_UpdatesPrice passed.");
    }

    private void setPrix_ZeroInput_SetsPriceToZero() {
        setup();
        int zeroPrice = 0;
        plat.setPrix(zeroPrice);
        assert(plat.getPrix() == zeroPrice);
        System.out.println("setPrix_ZeroInput_UpdatesPrice passed.");
    }

    private void setPrix_InvalidNegativeInput_ThrowsIllegalArgumentException() {
        setup();
        try {
            plat.setPrix(-5);
            assert(false);
        } catch (IllegalArgumentException e) {
            assert(true);
        }
        System.out.println("setPrix_InvalidNegativeInput_ThrowsIllegalArgumentException passed.");
    }

    //---------------------------
    // TESTS SETMENU
    //---------------------------
    private void setMenu_ValidInput_UpdatesMenu() {
        setup();
        Menu newMenu = new Menu(20, 11, 2023);
        plat.setMenu(newMenu);
        assert(plat.getMenu() == newMenu);
        System.out.println("setMenu_ValidInput_UpdatesMenu passed.");
    }
}