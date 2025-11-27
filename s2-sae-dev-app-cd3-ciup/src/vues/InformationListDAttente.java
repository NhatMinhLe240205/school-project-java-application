package vues;

import modeles.*;
import controleurs.ActionSuppressionEtudiant;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

/**
 * Affichage des informations d'un étudiant en liste d'attente.
 * <p>
 * Cette classe permet d'afficher un panel détaillant les informations
 * personnelles, de contact et d'inscription d'un étudiant en attente.
 * </p>
 * 
 * @author LI SONG
 */
public class InformationListDAttente extends JPanel {

	// ------------------------------------
	// ATTRIBUTS
	// ------------------------------------
	private static final Color BG_COLOR = new Color(240, 245, 250);
	private static final Color HEADER_COLOR = new Color(70, 130, 180);
	private static final Font LABEL_FONT = new Font("Segoe UI", Font.BOLD, 12);
	private static final Font VALUE_FONT = new Font("Segoe UI", Font.PLAIN, 12);
	private static final Color BUTTON_COLOR = new Color(70, 130, 180);
	private static final Color BUTTON_HOVER_COLOR = new Color(100, 150, 200);
	private static final Color DELETE_COLOR = new Color(220, 80, 80);

	private EtudiantAttente etudiant;
	private ArrayList<EtudiantAttente> list;

	// ------------------------------------
	// CONSTRUCTEUR
	// ------------------------------------
	/**
	 * Constructeur de l'affichage des informations d'un étudiant en liste
	 * d'attente.
	 * 
	 * @param list La liste d'étudiants en attente.
	 * @param e    L'étudiant concerné.
	 */
	public InformationListDAttente(ArrayList<EtudiantAttente> list, EtudiantAttente e) {
		super();
		this.list = list;
		this.etudiant = e;
		initialiserPanel();
		ajouterComposants();
	}

	// ------------------------------------
	// METHODES
	// ------------------------------------
	/**
	 * Initialise le panneau d'affichage des informations.
	 */
	private void initialiserPanel() {
		setBackground(BG_COLOR);
		setLayout(new GridBagLayout());
		setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
				new EmptyBorder(10, 10, 10, 10)));
	}

	private JPanel createPhotoPanel() {
		JPanel panel = new JPanel(new BorderLayout());
		panel.setBackground(Color.WHITE);
		panel.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY),
				new EmptyBorder(10, 10, 10, 10)));
		panel.setPreferredSize(new Dimension(120, 160));
		JLabel photoLabel = new JLabel(new ImageIcon("path/to/photo.jpg"));
		photoLabel.setHorizontalAlignment(SwingConstants.CENTER);
		panel.add(photoLabel, BorderLayout.CENTER);
		return panel;
	}

	/**
	 * Ajoute les composants d'affichage des informations de l'étudiant.
	 */
	private void ajouterComposants() {
		GridBagConstraints c = new GridBagConstraints();
		c.anchor = GridBagConstraints.WEST;
		c.fill = GridBagConstraints.HORIZONTAL;
		c.insets = new Insets(5, 5, 5, 5);

		// Bouton de suppression en haut à droite
		c.gridx = 2;
		c.gridy = 0;
		c.anchor = GridBagConstraints.NORTHEAST;
		c.weightx = 1;
		c.gridwidth = 1;
		add(createDeleteButton(), c);

		// Panneau photo
		c.anchor = GridBagConstraints.WEST;
		c.gridx = 0;
		c.gridy = 1;
		c.gridheight = 5;
		c.weightx = 0.75;
		c.weighty = 1;
		c.fill = GridBagConstraints.BOTH;
		add(createPhotoPanel(), c);

		// Informations personnelles
		c.gridheight = 1;
		c.fill = GridBagConstraints.HORIZONTAL;
		c.gridx = 1;
		c.gridy = 1;
		c.weightx = 0.35;
		add(createSectionPanel("Informations Personnelles"), c);

		ajouterDetailsEtudiant(c);

		// Coordonnées
		c.gridx = 2;
		c.gridy = 1;
		c.weightx = 0.35;
		add(createSectionPanel("Coordonnées"), c);

		ajouterCoordonneesEtudiant(c);

		// Description de l'étudiant
		ajouterDescriptionEtudiant(c);

		// Bouton Retour et Message
		ajouterBoutonsInteraction(c);
	}

	/**
	 * Ajoute les informations détaillées de l'étudiant.
	 */
	private void ajouterDetailsEtudiant(GridBagConstraints c) {
		c.gridy = 2;
		add(createLabelValuePanel("Nom", etudiant.getNom()), c);

		c.gridy = 3;
		add(createLabelValuePanel("Prénom", etudiant.getPrenom()), c);

		c.gridy = 4;
		add(createLabelValuePanel("Niveau", String.valueOf(etudiant.getEtudiant().getNiveau())), c);

		c.gridy = 5;
		add(createLabelValuePanel("Nationalité", etudiant.getNationalite()), c);
	}

	/**
	 * Ajoute les coordonnées de l'étudiant.
	 */
	private void ajouterCoordonneesEtudiant(GridBagConstraints c) {
		c.gridy = 2;
		add(createLabelValuePanel("Mobile", etudiant.getMobile()), c);

		c.gridy = 3;
		add(createLabelValuePanel("Email", etudiant.getEmail()), c);
	}

	/**
	 * Ajoute la description de l'étudiant.
	 */
	private void ajouterDescriptionEtudiant(GridBagConstraints c) {
		c.gridx = 1;
		c.gridy = 6;
		c.gridwidth = 2;
		c.gridheight = 3;
		c.weightx = 0.7;
		c.weighty = 1.0;
		c.fill = GridBagConstraints.BOTH;
		c.insets = new Insets(5, 5, 15, 5);

		JTextArea descArea = new JTextArea(etudiant.getDescription());
		descArea.setFont(VALUE_FONT);
		descArea.setLineWrap(true);
		descArea.setWrapStyleWord(true);
		descArea.setEditable(false);
		descArea.setBackground(BG_COLOR);
		descArea.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

		JScrollPane scrollPane = new JScrollPane(descArea);
		scrollPane.setBorder(null);
		add(scrollPane, c);
	}

	/**
	 * Ajoute les boutons d'interaction avec l'étudiant.
	 */
	private void ajouterBoutonsInteraction(GridBagConstraints c) {
		c.gridx = 0;
		c.gridy = 9;
		c.gridwidth = 3;
		c.weightx = 1;
		c.weighty = 0.1;
		c.fill = GridBagConstraints.CENTER;
		c.anchor = GridBagConstraints.CENTER;
		c.insets = new Insets(20, 0, 10, 0);
		add(createButtonPanel(), c);
	}

	/**
	 * Crée un bouton de suppression.
	 */
	private JButton createDeleteButton() {
		JButton deleteButton = new JButton("Supprimer");
		deleteButton.setBackground(DELETE_COLOR);
		deleteButton.setForeground(Color.WHITE);
		deleteButton.addActionListener(new ActionSuppressionEtudiant(list, etudiant));
		return deleteButton;
	}

	/**
	 * Crée un panneau pour afficher les coordonnées.
	 */
	private JPanel createSectionPanel(String title) {
		JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		panel.setBackground(BG_COLOR);
		panel.add(new JLabel(title));
		return panel;
	}

	/**
	 * Crée un panneau avec un label et une valeur.
	 */
	private JPanel createLabelValuePanel(String labelText, Object value) {
		JPanel panel = new JPanel(new BorderLayout(5, 0));
		panel.setBackground(BG_COLOR);
		panel.add(new JLabel(labelText + ": "), BorderLayout.WEST);
		panel.add(new JLabel(value.toString()), BorderLayout.CENTER);
		return panel;
	}

	/**
	 * Crée un panneau contenant les boutons d'interaction.
	 */
	private JPanel createButtonPanel() {
		JPanel buttonPanel = new JPanel();
		buttonPanel.setBackground(BG_COLOR);
		buttonPanel.add(new JButton("Retour"));
		buttonPanel.add(new JButton("Envoyer un message"));
		return buttonPanel;
	}
}
