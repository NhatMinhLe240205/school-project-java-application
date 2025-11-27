package ciupTests;
import modeles.*;

public class MenuTest {
	
	//---------------------------
	// ATTRIBUTS
	//---------------------------
    private Menu menu;
    private Plat plat1;
    private Plat plat2;

    public static void main(String[] args) {
        MenuTest test = new MenuTest();
        
        // Tests addPlat()
        test.addPlat_NormalCase_PlatAddedAndBidirectionalRelation();
        test.addPlat_NullInput_ThrowsIllegalArgumentException();
        
        // Tests getPlat()
        test.getPlat_InvalidIndex_ThrowsIndexOutOfBounds();
        
        // Tests setJour()
        test.setJour_ValidInput_UpdatesDay();
        test.setJour_ZeroInput_ThrowsIllegalArgumentException();
        test.setJour_InvalidNegativeInput_ThrowsIllegalArgumentException();
        test.setJour_InvalidGreaterThan31Input_ThrowsIllegalArgumentException();
        
        // Tests setMois()
        test.setMois_ValidInput_UpdatesMonth();
        test.setMois_ZeroInput_ThrowsIllegalArgumentException();
        test.setMois_InvalidNegativeInput_ThrowsIllegalArgumentException();
        test.setMois_InvalidGreaterThan12Input_ThrowsIllegalArgumentException();
        
        // Tests setAnnee()
        test.setAnnee_ValidInput_UpdatesYear();
        test.setAnnee_ZeroInput_ThrowsIllegalArgumentException();
        test.setAnnee_InvalidNegativeInput_ThrowsIllegalArgumentException();
                    
        System.out.println("All Menu tests passed.");
    }
    
    
	//---------------------------
	// SETUP
	//---------------------------
    private void setup() {
        menu = new Menu(15, 10, 2023);
        plat1 = new Plat(menu, "Plat principal", 8);
        plat2 = new Plat(menu, "Dessert", 4);
    }

    
	//---------------------------
	// TESTS ADDPLAT
	//---------------------------
    private void addPlat_NormalCase_PlatAddedAndBidirectionalRelation() {
        setup();
        int initialSize = menu.getPlats().size();
        
        menu.addPlat(plat1);
        
        assert(menu.getPlats().size() == initialSize + 1);
        assert(plat1.getMenu() == menu);
        System.out.println("addPlat_NormalCase_PlatAddedAndBidirectionalRelation passed.");
    }

    private void addPlat_NullInput_ThrowsIllegalArgumentException() {
        setup();
        try {
            menu.addPlat(null);
            assert(false);
        } catch (IllegalArgumentException e) {
            assert(true);
        }
        System.out.println("addPlat_NullInput_ThrowsIllegalArgumentException passed.");
    }

	//---------------------------
	// TESTS GETPLAT
	//---------------------------
    private void getPlat_InvalidIndex_ThrowsIndexOutOfBounds() {
        setup();
        try {
            menu.getPlat(-1);
            assert(false);
        } catch (IndexOutOfBoundsException e) {
            assert(true);
        }
        System.out.println("getPlat_InvalidIndex_ThrowsIndexOutOfBounds passed.");
    }
    
	//---------------------------
	// TESTS SETJOUR
	//---------------------------
    private void setJour_ValidInput_UpdatesDay() {
    	setup();
    	int newDay = 15;
    	menu.setJour(newDay);
    	assert(menu.getJour()==newDay);
    	System.out.println("setJour_ValidInput_ShouldUpdateDay passed.");
    }
    
    private void setJour_ZeroInput_ThrowsIllegalArgumentException() {
    	setup();
    	try {
            menu.setJour(0);
            assert(false); 
        } catch (IllegalArgumentException e) {
            assert(true);
        }
    	System.out.println("setJour_ZeroInput_ThrowsIllegalArgumentException passed.");
    }
    
    private void setJour_InvalidNegativeInput_ThrowsIllegalArgumentException() {
    	setup();
    	try {
            menu.setJour(-1);
            assert(false); 
        } catch (IllegalArgumentException e) {
            assert(true);
        }
        System.out.println("setJour_InvalidNegativeInput_ShouldThrowException passed.");
    }
    
    private void setJour_InvalidGreaterThan31Input_ThrowsIllegalArgumentException() {
    	setup();
    	try {
            menu.setJour(42);
            assert(false); 
        } catch (IllegalArgumentException e) {
            assert(true);
        }
        System.out.println("setJour_InvalidGreaterThan31Input_ShouldThrowException passed.");
    }
    
	//---------------------------
	//TESTS SETMOIS
	//---------------------------
	private void setMois_ValidInput_UpdatesMonth() {
		setup();
		 int newMonth = 6;
		 menu.setMois(newMonth);
		 assert(menu.getMois() == newMonth);
		 System.out.println("setMois_ValidInput_UpdatesMonth passed.");
	}
	
	private void setMois_InvalidNegativeInput_ThrowsIllegalArgumentException() {
		setup();
		 try {
		     menu.setMois(-5);
		     assert(false); 
		 } catch (IllegalArgumentException e) {
		     assert(true);
		 }
		 System.out.println("setMois_InvalidNegativeInput_ThrowsIllegalArgumentException passed.");
	}
	
    private void setMois_ZeroInput_ThrowsIllegalArgumentException() {
    	setup();
    	try {
            menu.setMois(0);
            assert(false); 
        } catch (IllegalArgumentException e) {
            assert(true);
        }
    	System.out.println("setMois_ZeroInput_ThrowsIllegalArgumentException passed.");
    }
	
	private void setMois_InvalidGreaterThan12Input_ThrowsIllegalArgumentException() {
		setup();
		 try {
		     menu.setMois(13);
		     assert(false); 
		 } catch (IllegalArgumentException e) {
		     assert(true);
		 }
		 System.out.println("setMois_InvalidGreaterThan12Input_ThrowsIllegalArgumentException passed.");
	}
	
	//---------------------------
	//TESTS SETANNEE
	//---------------------------
	private void setAnnee_ValidInput_UpdatesYear() {
	setup();
	 int newYear = 2025;
	 menu.setAnnee(newYear);
	 assert(menu.getAnnee() == newYear);
	 System.out.println("setAnnee_ValidInput_UpdatesYear passed.");
	}
	
	private void setAnnee_InvalidNegativeInput_ThrowsIllegalArgumentException() {
		setup();
		 try {
		     menu.setAnnee(-2023);
		     assert(false); 
		 } catch (IllegalArgumentException e) {
		     assert(true);
		 }
		 System.out.println("setAnnee_InvalidNegativeInput_ThrowsIllegalArgumentException passed.");
	}
	
    private void setAnnee_ZeroInput_ThrowsIllegalArgumentException() {
    	setup();
    	try {
            menu.setAnnee(0);
            assert(false); 
        } catch (IllegalArgumentException e) {
            assert(true);
        }
    	System.out.println("setAnnee_ZeroInput_ThrowsIllegalArgumentException passed.");
    }
}

