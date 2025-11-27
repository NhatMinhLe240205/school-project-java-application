package vues;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

import modeles.*;
import controleurs.ControleurMaison;

/**
 * Vue affichant les maisons résidentielles et la maison internationale.
 * <p>
 * Cette classe gère l'affichage des maisons présentes dans le modèle
 * {@code CIUP}. Elle permet également d'ajouter une nouvelle maison via une
 * interface graphique.
 * </p>
 * 
 * @author EL MOKHTARI BILAL
 */
public class VueAccueil extends JPanel {

	// ------------------------------------
	// CONSTANTES D'ACTION
	// ------------------------------------
	public static final String ACTION_MAISON_INTERNATIONALE = "MAISON_INTER";
	public static final String ACTION_MAISON_RESIDENTIELLE = "MAISON_RES";
	public static final String ACTION_AJOUTER_MAISON = "AJOUTER_MAISON";

	// ------------------------------------
	// ATTRIBUTS
	// ------------------------------------
	private CIUP modele;
	private ControleurMaison controleur;
	private ArrayList<JButton> boutonsMaisons = new ArrayList<>();
	private ArrayList<JLayeredPane> maisonCards = new ArrayList<>();
	private JButton btnAjouter = new JButton("Ajouter une maison");
	private JPanel mainContent;
	private JPanel gridMaisons;
	private JPanel panelInternationale;

	// ------------------------------------
	// CONSTRUCTEUR
	// ------------------------------------
	/**
	 * Constructeur recevant le modèle et instanciant le contrôleur. Il construit
	 * l'interface graphique et remplit la grille avec les maisons résidentielles
	 * existantes.
	 *
	 * @param modele Le modèle principal contenant les maisons
	 */
	public VueAccueil(CIUP modele) {
		this.modele = modele;
		controleur = new ControleurMaison(modele, this);

		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		configurerTopBar();
		configurerContenuMaisons();
		remplirGrille();
		ajouterMaisonInternationaleSiExistante();
		redessiner();
	}

	// ------------------------------------
	// MÉTHODES D'AFFICHAGE
	// ------------------------------------
	/**
	 * Configure la barre supérieure avec le logo CIUP.
	 */
	private void configurerTopBar() {
		JPanel topBar = new JPanel(new BorderLayout());
		topBar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.GRAY));
		JLabel logo = new JLabel(new ImageIcon("./images/logo-ciup.png"));
		topBar.add(logo, BorderLayout.WEST);
		add(topBar, BorderLayout.NORTH);
	}

	/**
	 * Initialise les composants principaux du panel d'accueil.
	 */
	private void configurerContenuMaisons() {
		mainContent = new JPanel();
		mainContent.setLayout(new BoxLayout(mainContent, BoxLayout.Y_AXIS));

		panelInternationale = new JPanel(new FlowLayout(FlowLayout.CENTER));
		panelInternationale.setMaximumSize(new Dimension(Integer.MAX_VALUE, 250));

		gridMaisons = new JPanel(new GridLayout(0, 3, 20, 20));
		gridMaisons.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		mainContent.add(panelInternationale);
		mainContent.add(gridMaisons);
		mainContent.add(Box.createVerticalStrut(30));

		configurerBoutonAjouter();
		gridMaisons.add(btnAjouter);

		add(mainContent, BorderLayout.CENTER);
	}

	// ------------------------------------
	// MÉTHODES DE GESTION DES MAISONS
	// ------------------------------------
	/**
	 * Configure le bouton permettant d'ajouter une maison et son action associée.
	 */
	private void configurerBoutonAjouter() {
		btnAjouter.setActionCommand(ACTION_AJOUTER_MAISON);
		btnAjouter.setPreferredSize(new Dimension(300, 400));
		btnAjouter.setFont(new Font("Arial", Font.BOLD, 16));
		btnAjouter.setBackground(new Color(200, 200, 200));
		btnAjouter.setOpaque(true);
		btnAjouter.setFocusPainted(false);

		btnAjouter.addActionListener(e -> {
			JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
			VueCreationMaison vueCreation = new VueCreationMaison(parentFrame, modele);
			vueCreation.setModal(true);
			vueCreation.setVisible(true);
			rafraichirGrille();
		});
	}

	/**
	 * Remplit la grille avec les maisons résidentielles existantes.
	 */
	private void remplirGrille() {
		for (Maison m : modele.getListeMaison()) {
			if (m instanceof MaisonResidentielle mr) {
				VueMaison vueMaison = new VueMaison(mr, "./images/maison-allemagne.jpg",
						"Description de la maison " + mr.getNationalite());
				ajouterMaisonResidentielle(vueMaison);
			}
		}
	}

	/**
	 * Ajoute une maison résidentielle sous forme de carte dans la grille.
	 *
	 * @param maisonComponent La vue de la maison à ajouter
	 */
	public void ajouterMaisonResidentielle(VueMaison maisonComponent) {
		gridMaisons.remove(btnAjouter);

		JLayeredPane carteMaison = new JLayeredPane();
		carteMaison.setPreferredSize(new Dimension(300, 400));

		maisonComponent.setBounds(0, 0, 300, 400);
		carteMaison.add(maisonComponent, JLayeredPane.DEFAULT_LAYER);

		JButton btnMaison = new JButton();
		btnMaison.setBounds(0, 0, 300, 400);
		btnMaison.setOpaque(false);
		btnMaison.setContentAreaFilled(false);
		btnMaison.setBorderPainted(false);
		btnMaison.setFocusPainted(false);
		btnMaison.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnMaison.setActionCommand(ACTION_MAISON_RESIDENTIELLE);
		btnMaison.putClientProperty("maison", maisonComponent.getMaison());
		btnMaison.addActionListener(controleur);

		carteMaison.add(btnMaison, JLayeredPane.PALETTE_LAYER);

		boutonsMaisons.add(btnMaison);
		maisonCards.add(carteMaison);
		gridMaisons.add(carteMaison);
		gridMaisons.add(btnAjouter);
		redessiner();
	}

	/**
	 * * Ajoute la maison internationale dans le panel dédié. * * @param
	 * maisonComponent La vue de la maison internationale
	 */
	public void ajouterMaisonInternationale(JComponent maisonComponent) {
		JLayeredPane carteMaison = new JLayeredPane();
		carteMaison.setPreferredSize(new Dimension(500, 300));
		maisonComponent.setBounds(0, 0, 500, 300);
		carteMaison.add(maisonComponent, JLayeredPane.DEFAULT_LAYER);
		JButton btnMaisonInternationale = new JButton();
		btnMaisonInternationale.setBounds(0, 0, 500, 300);
		btnMaisonInternationale.setOpaque(false);
		btnMaisonInternationale.setContentAreaFilled(false);
		btnMaisonInternationale.setBorderPainted(false);
		btnMaisonInternationale.setFocusPainted(false);
		btnMaisonInternationale.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnMaisonInternationale.setActionCommand(ACTION_MAISON_INTERNATIONALE);
		carteMaison.add(btnMaisonInternationale, JLayeredPane.PALETTE_LAYER);
		panelInternationale.add(carteMaison);
	}

	/**
	 * Ajoute la maison internationale dans le panel dédié.
	 */
	private void ajouterMaisonInternationaleSiExistante() {
		MaisonInternationale mi = modele.getMaisonInternationale();
		if (mi != null) {
			ajouterMaisonInternationale(new VueMaisonInternationale(mi, "images/maison_int.jpg",
					"Espace multiculturel avec:\n- 200 chambres\n- Salle polyvalente\n- Bibliothèque multilingue"));
		}
	}

	// ------------------------------------
	// MÉTHODES DE MISE À JOUR
	// ------------------------------------
	/**
	 * Redessine l'interface.
	 */
	public void redessiner() {
		revalidate();
		repaint();
	}

	/**
	 * Rafraîchit la grille en recréant l'affichage des maisons.
	 */
	private void rafraichirGrille() {
		gridMaisons.removeAll();
		boutonsMaisons.clear();
		maisonCards.clear();
		remplirGrille();
		gridMaisons.add(btnAjouter);
		revalidate();
		repaint();
	}

	// ------------------------------------
	// GETTERS
	// ------------------------------------
	public ArrayList<JButton> getBoutonsMaisons() {
		return boutonsMaisons;
	}

	public JButton getBtnAjouter() {
		return btnAjouter;
	}

	public JLayeredPane getMaisonCard(int index) {
		return maisonCards.get(index);
	}

	public JPanel getGridMaisons() {
		return gridMaisons;
	}

	public ArrayList<JLayeredPane> getMaisonCards() {
		return maisonCards;
	}
}
