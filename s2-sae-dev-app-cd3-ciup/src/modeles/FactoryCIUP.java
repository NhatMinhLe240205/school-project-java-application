package modeles;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class FactoryCIUP {
	// ------------------------------------
	// CONSTANTES
	// ------------------------------------

	public static final List<String> PRENOMS = Arrays.asList("Beaufort", "Lonnard", "Wernher", "Anne-corinne", "Farrah",
			"Marrissa", "Grange", "Taite", "Alford", "Jermaine", "Sofie", "Lemuel", "Laurice", "Dov", "Barclay",
			"Allen", "Venus", "Hillel", "Gilberta", "Estelle");
	public static final List<String> NOMS = Arrays.asList("Seagrave", "Mathiasen", "Millwater", "Lenaghen", "Katt",
			"Weeds", "Wheal", "Hamlet", "Alexis", "Sevior", "Afield", "Syer", "Fibben", "Stodit", "Beverage",
			"Gillions", "Bremmell", "Vautrey", "Haibel", "Kendall");
	public static final List<String> NOM_PLATS = Arrays.asList("Bruschetta", "Grilled Salmon", "Garlic Mashed Potatoes",
			"Caesar Salad", "New York Cheesecake", "Eggplant Parmesan", "Shrimp Scampi", "Beef Bourguignon",
			"Chicken Tikka Masala", "Loaded Nachos");
	public static final List<String> NATIONALITES = Arrays.asList("Afghane", "Albanaise", "Algérienne", "Allemande",
			"Américaine", "Andorrane", "Angolaise", "Antiguaise-et-Barbudienne", "Argentine", "Arménienne",
			"Australienne", "Autrichienne", "Azerbaïdjanaise", "Bahamienne", "Bahreïnienne", "Bangladaise",
			"Barbadienne", "Belge", "Bélizienne", "Béninoise", "Bhoutanaise", "Biélorusse", "Birmane",
			"Bissau-Guinéenne", "Bolivienne", "Bosnienne", "Botswanaise", "Brésilienne", "Britannique", "Brunéienne",
			"Bulgare", "Burkinabée", "Burundaise", "Capverdienne", "Cambodgienne", "Camerounaise", "Canadienne",
			"Centrafricaine", "Chilienne", "Chinoise", "Chypriote", "Colombienne", "Comorienne", "Congolaise",
			"Congolaise (RDC)", "Costaricaine", "Croate", "Cubaine", "Danoise", "Djiboutienne", "Dominiquaise",
			"Dominicaine", "Égyptienne", "Émirienne", "Équatorienne", "Érythréenne", "Espagnole", "Estonienne",
			"Éthiopienne", "Fidjienne", "Finlandaise", "Française", "Gabonaise", "Gambienne", "Georgienne", "Ghanéenne",
			"Grenadienne", "Guatémaltèque", "Guinéenne", "Guinéenne (Équatoriale)", "Grecque", "Guyanienne",
			"Haïtienne", "Hondurienne", "Hongroise", "Indienne", "Indonésienne", "Irakienne", "Iranienne", "Irlandaise",
			"Islandaise", "Israélienne", "Italienne", "Ivoirienne", "Jamaïcaine", "Japonaise", "Jordanienne",
			"Kazakhstanaise", "Kényane", "Kirghize", "Kiribatienne", "Koweïtienne", "Laotienne", "Lesothienne",
			"Lettone", "Libanaise", "Libérienne", "Libyenne", "Liechtensteinoise", "Lituanienne", "Luxembourgeoise",
			"Macédonienne", "Malaisienne", "Malawienne", "Maldivienne", "Malgache", "Malienne", "Maltaise", "Marocaine",
			"Marshallaise", "Mauricienne", "Mauritanienne", "Mexicaine", "Micronésienne", "Moldave", "Monégasque",
			"Mongole", "Monténégrine", "Mozambicaine", "Namibienne", "Nauruane", "Népalaise", "Nicaraguayenne",
			"Nigériane", "Nigérienne", "Norvégienne", "Néo-Zélandaise", "Omanaise", "Ougandaise", "Ouzbèke",
			"Pakistanaise", "Palaosienne", "Palestinienne", "Panaméenne", "Papouasienne-Néo-Guinéenne", "Paraguayenne",
			"Néerlandaise", "Péruvienne", "Philippine", "Polonaise", "Portugaise", "Qatarienne", "Roumaine", "Russe",
			"Rwandaise", "Saint-Lucienne", "Saint-Marinaise", "Saint-Vincentaise-et-Grenadine", "Salomonaise",
			"Salvadorienne", "Samoane", "Saoudienne", "Sénégalaise", "Serbe", "Seychelloise", "Sierra-Léonaise",
			"Singapourienne", "Slovaque", "Slovène", "Somalienne", "Soudanaise", "Sri-Lankaise", "Sud-Africaine",
			"Sud-Soudanaise", "Suédoise", "Suisse", "Surinamaise", "Swazie", "Syrienne", "Tadjike", "Tanzanienne",
			"Tchadienne", "Tchèque", "Thaïlandaise", "Timoraise", "Togolaise", "Tonguienne", "Trinidadienne",
			"Tunisienne", "Turkmène", "Turque", "Tuvaluane", "Ukrainienne", "Uruguayenne", "Vanuatuane", "Vaticane",
			"Vénézuélienne", "Vietnamienne", "Yéménite", "Zambienne", "Zimbabwéenne");
	public static final List<String> NOMS_SERVICES = Arrays.asList("réception", "logement étudiant",
			"salles de réunion", "restaurant universitaire", "bibliothèque", "salle de sport", "services de nettoyage",
			"salle de détente", "programme culturel", "service de sécurité", "espace d'études", "location de vélos",
			"conciergerie", "aide à l'intégration", "soutien académique", "aide à l'emploi");
	public static final int CAPACITE_MAISON1 = 500;
	public static final int CAPACITE_MAISON2 = 500;
	public static final int CAPACITE_MAISON3 = 500;
	public static final int CAPACITE_MAISON4 = 500;
	public static final String CAFE = "Caféteria";
	public static final String RESTAURANT = "Restaurant";
	public static final String NOM_RESTOURANT1 = "Mcdonald";
	public static final String NOM_RESTOURANT2 = "KFC";
	public static final String NOM_RESTOURANT3 = "Wendy";
	public static final String NOM_MAISON_INTERNATIONALE = "Maison Internationale";
	public static final double GPS_X_MAISON_INTERNATIONALE = 2.337908;
	public static final double GPS_Y_MAISON_INTERNATIONALE = 48.819081;
	public static final String NOM_MAISON1 = "Maison de la Corée";
	public static final String NATIONALITE_MAISON1 = "Coréenne";
	public static final double GPS_X_MAISON1 = 2.3392;
	public static final double GPS_Y_MAISON1 = 48.8197;
	public static final String NOM_MAISON2 = "Maison des étudiants canadiens";
	public static final String NATIONALITE_MAISON2 = "Canadienne";
	public static final double GPS_X_MAISON2 = 2.3385;
	public static final double GPS_Y_MAISON2 = 48.8192;
	public static final String NOM_MAISON3 = "Maison du Maroc";
	public static final String NATIONALITE_MAISON3 = "Marocaine";
	public static final double GPS_X_MAISON3 = 2.3444;
	public static final double GPS_Y_MAISON3 = 48.8190;
	public static final String NOM_MAISON4 = "Maison du Brésil";
	public static final String NATIONALITE_MAISON4 = "Brésilienne";
	public static final double GPS_X_MAISON4 = 2.3444;
	public static final double GPS_Y_MAISON4 = 48.8190;
	public static final int NB_ETUDIANTS_DANS_UNE_MAISON = 200;
	public static final int NB_EVENEMENTS_MAISON_UNE_ANNEE = 60;
	public static final int NB_PLAT_DANS_UN_MENU = 5;
	public static final int NB_MENUS_UN_JOUR = 5;
	public static final int DERNIERE_ANNEE_DATE_NAISSANCE = 2007;
	public static final int INTERVALLE_COMBIEN_ANNEE_DATE_NAISSANCE = 15;
	public static final double GPS_X_CIUP = 2.338224;
	public static final double GPS_Y_CIUP = 48.817127;
	public static final int NB_SERVICES_DANS_MAISON_INTERNATIONALE = 5;

	// ------------------------------------
	// ATTRIBUTS
	// ------------------------------------
	ArrayList<MaisonResidentielle> maisons;
	ArrayList<RestosU> restos;

	// ------------------------------------
	// GENERATEURS
	// ------------------------------------

	static private Service genererService() {
		int id = ((int) (Math.random() * 100) + 10000);
		String nom_service = (NOMS_SERVICES.get((int) (Math.random() * NOMS_SERVICES.size())));
		Service service = new Service(id, nom_service);
		return service;
	}

	static private Directeur genererDirecteur() {
		Directeur directeur = new Directeur();
		int mois = (int) (Math.random() * 12) + 1;
		int jour = (int) (Math.random() * 31) + 1;
		while (estDernierJourDuMois(jour - 1, mois)) {
			jour = (int) (Math.random() * 31) + 1;
		}
		directeur.setId((int) (Math.random() * 100000) + 1);
		directeur.setNom(NOMS.get((int) (Math.random() * NOMS.size())));
		directeur.setPrenom(PRENOMS.get((int) (Math.random() * PRENOMS.size())));
		directeur.setJourNaissance(jour);
		directeur.setMoisNaissance(mois);
		directeur.setAnneeNaissance((int) ((Math.random() * INTERVALLE_COMBIEN_ANNEE_DATE_NAISSANCE)
				+ (DERNIERE_ANNEE_DATE_NAISSANCE - INTERVALLE_COMBIEN_ANNEE_DATE_NAISSANCE)));
		return directeur;
	}

	static private Etudiant genererEtudiant() {
		Etudiant etudiant = new Etudiant();
		int mois = (int) (Math.random() * 12) + 1;
		int jour = (int) (Math.random() * 31) + 1;
		while (estDernierJourDuMois(jour - 1, mois)) {
			jour = (int) (Math.random() * 31) + 1;
		}
		etudiant.setId((int) (Math.random() * 100000) + 1);
		etudiant.setNom(NOMS.get((int) (Math.random() * NOMS.size())));
		etudiant.setPrenom(PRENOMS.get((int) (Math.random() * PRENOMS.size())));
		etudiant.setJourNaissance(jour);
		etudiant.setMoisNaissance(mois);
		etudiant.setAnneeNaissance((int) ((Math.random() * INTERVALLE_COMBIEN_ANNEE_DATE_NAISSANCE)
				+ (DERNIERE_ANNEE_DATE_NAISSANCE - INTERVALLE_COMBIEN_ANNEE_DATE_NAISSANCE)));
		etudiant.setNationalite(NATIONALITES.get((int) (Math.random() * NATIONALITES.size())));
		etudiant.setChambre("" + ((int) (Math.random() * 10) * 100 + ((int) Math.random() * 20) + 1));
		String niveau = "Bac+ ";
		niveau += (int) (Math.random() * 8) + 1;
		etudiant.setNiveau(niveau);
		return etudiant;
	}

	static private Plat genererPlat() {
		Plat p = new Plat();
		p.setPrix((int) (Math.random() * 10) + 1);
		p.setNom(NOM_PLATS.get((int) (Math.random() * NOM_PLATS.size())));
		return p;
	}

	static private Menu genererMenu(int jour, int mois, int annee) {
		Menu m = new Menu();
		m.setJour(jour);
		m.setMois(mois);
		m.setAnnee(annee);
		m.setType("vegertarian");
		for (int i = 0; i < NB_PLAT_DANS_UN_MENU; i++) {
			m.addPlat(genererPlat());
		}
		return m;
	}

	static private Evenement genererEvenement(int annee) {
		Evenement e = new Evenement();
		int mois = (int) (Math.random() * 12) + 1;
		int jour = (int) (Math.random() * 31) + 1;
		while (estDernierJourDuMois(jour - 1, mois)) {
			jour = (int) (Math.random() * 31) + 1;
		}
		e.setNom(NOMS.get((int) (Math.random() * NOMS.size())));
		e.setJour(jour);
		e.setMois(mois);
		e.setAnnee(annee);
		return e;
	}

	static private void remplirMenusAnnee(RestosU r, int annee) {
		int mois = 1;
		int jour = 1;
		while (mois != 13) {
			for (int i = 0; i < NB_MENUS_UN_JOUR; i++) {
				r.ajouterMenu(genererMenu(jour, mois, annee));
			}
			if (estDernierJourDuMois(jour, mois)) {
				mois = mois + 1;
				jour = 1;
			} else {
				jour = jour + 1;
			}
		}
	}

	static private boolean estDernierJourDuMois(int jour, int mois) {
		if (jour >= 28 && mois == 2) {
			return true;
		}
		if (jour == 30 && mois == 4) {
			return true;
		}
		if (jour == 30 && mois == 6) {
			return true;
		}
		if (jour == 30 && mois == 9) {
			return true;
		}
		if (jour == 30 && mois == 11) {
			return true;
		}
		if (jour == 31 && mois == 1) {
			return true;
		}
		if (jour == 31 && mois == 3) {
			return true;
		}
		if (jour == 31 && mois == 5) {
			return true;
		}
		if (jour == 31 && mois == 7) {
			return true;
		}
		if (jour == 31 && mois == 8) {
			return true;
		}
		if (jour == 31 && mois == 10) {
			return true;
		}
		if (jour == 31 && mois == 12) {
			return true;
		}
		return false;
	}

	// ------------------------------------
	// METHODE
	// ------------------------------------
	public static CIUP creerCIUP() {
		CIUP c = new CIUP();

		MaisonInternationale maisonInternationale = new MaisonInternationale();
		MaisonResidentielle maison1 = new MaisonResidentielle();
		MaisonResidentielle maison2 = new MaisonResidentielle();
		MaisonResidentielle maison3 = new MaisonResidentielle();
		MaisonResidentielle maison4 = new MaisonResidentielle();

		RestosU r1 = new RestosU(maison1, NOM_RESTOURANT1, CAPACITE_MAISON1, RESTAURANT);
		RestosU r2 = new RestosU(maison2, NOM_RESTOURANT2, CAPACITE_MAISON1, CAFE);
		RestosU r3 = new RestosU(maison3, NOM_RESTOURANT3, CAPACITE_MAISON3, CAFE);
		RestosU r4 = new RestosU(maison4, NOM_RESTOURANT1, CAPACITE_MAISON1, RESTAURANT);
		RestosU r5 = new RestosU(maisonInternationale, NOM_RESTOURANT2, CAPACITE_MAISON4, RESTAURANT);

		maisonInternationale.ajouterDirecteur(genererDirecteur());
		maisonInternationale.setGpsX(GPS_X_MAISON_INTERNATIONALE);
		maisonInternationale.setGpsY(GPS_Y_MAISON_INTERNATIONALE);
		maisonInternationale.ajouterEvenement(genererEvenement(2024));

		maison1.setNom(NOM_MAISON1);
		maison1.setNationalite(NATIONALITE_MAISON1);
		maison1.ajouterDirecteur(genererDirecteur());
		maison1.setGpsX(GPS_X_CIUP);
		maison1.setGpsY(GPS_Y_CIUP);
		maison1.setNbChambres(CAPACITE_MAISON1);
		maison1.ajouterEvenement(genererEvenement(2024));

		maison2.setNom(NOM_MAISON2);
		maison2.setNationalite(NATIONALITE_MAISON2);
		maison2.ajouterDirecteur(genererDirecteur());
		maison2.setGpsX(GPS_X_CIUP);
		maison2.setGpsY(GPS_Y_CIUP);
		maison2.setNbChambres(CAPACITE_MAISON1);
		maison1.ajouterEvenement(genererEvenement(2024));

		maison3.setNom(NOM_MAISON3);
		maison3.setNationalite(NATIONALITE_MAISON3);
		maison3.ajouterDirecteur(genererDirecteur());
		maison3.setGpsX(GPS_X_CIUP);
		maison3.setGpsY(GPS_Y_CIUP);
		maison3.setNbChambres(CAPACITE_MAISON3);
		maison1.ajouterEvenement(genererEvenement(2024));

		maison4.setNom(NOM_MAISON4);
		maison4.setNationalite(NATIONALITE_MAISON4);
		maison4.ajouterDirecteur(genererDirecteur());
		maison4.setGpsX(GPS_X_CIUP);
		maison4.setGpsY(GPS_Y_CIUP);
		maison4.setNbChambres(CAPACITE_MAISON3);
		maison1.ajouterEvenement(genererEvenement(2024));

		for (int i = 0; i < NB_ETUDIANTS_DANS_UNE_MAISON; i++) {
			maison1.ajouterEtudiant(genererEtudiant());
			maison2.ajouterEtudiant(genererEtudiant());
			maison3.ajouterEtudiant(genererEtudiant());
			maison4.ajouterEtudiant(genererEtudiant());
		}

		for (int i = 0; i < NB_EVENEMENTS_MAISON_UNE_ANNEE; i++) {
			maison1.ajouterEvenement(genererEvenement(2025));
			maison2.ajouterEvenement(genererEvenement(2025));
			maison3.ajouterEvenement(genererEvenement(2025));
			maison4.ajouterEvenement(genererEvenement(2025));
			maisonInternationale.ajouterEvenement(genererEvenement(2025));
		}

		for (int i = 0; i < NB_SERVICES_DANS_MAISON_INTERNATIONALE; i++) {
			maisonInternationale.ajouterService(genererService());
		}

		remplirMenusAnnee(r1, 2025);
		remplirMenusAnnee(r2, 2025);
		remplirMenusAnnee(r3, 2025);
		remplirMenusAnnee(r4, 2025);
		remplirMenusAnnee(r5, 2025);

		c.ajouterMaison(maison1);
		c.ajouterMaison(maison2);
		c.ajouterMaison(maison3);
		c.ajouterMaison(maison4);
		c.setMaisonInternationale(maisonInternationale);

		return c;
	}

}
