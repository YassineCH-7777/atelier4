package com.atelier.prototype.ui;

import com.atelier.prototype.model.*;
import com.atelier.prototype.registry.RegistrePrototype;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MainUI extends JFrame {

    private final RegistrePrototype registre = new RegistrePrototype();
    private final List<Personnage>   armée    = new ArrayList<>();

    private JComboBox<String> cbType;
    private JTextField        tfNom;
    private JLabel            lblCompteur;
    private JTable            tableArmee;
    private DefaultTableModel modelTable;

    public MainUI() {
        initialiserRegistre();
        construireUI();
    }

    private void initialiserRegistre() {
        registre.enregistrer("Guerrier", new Guerrier("Guerrier-Proto"));
        registre.enregistrer("Archer",   new Archer("Archer-Proto"));
        registre.enregistrer("Mage",     new Mage("Mage-Proto"));
    }

    private void construireUI() {
        setTitle("Atelier — Prototype Pattern");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 520);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        add(buildHeader(), BorderLayout.NORTH);
        add(buildLeft(),   BorderLayout.WEST);
        add(buildTable(),  BorderLayout.CENTER);
    }

    // ── Header ──────────────────────────────────────────────────────
    private JPanel buildHeader() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(new EmptyBorder(8, 12, 8, 12));

        JLabel title = new JLabel("Gestionnaire de Personnages — Prototype Pattern");
        title.setFont(new Font("SansSerif", Font.BOLD, 16));

        lblCompteur = new JLabel("Armée : 0 personnage(s)");
        lblCompteur.setFont(new Font("SansSerif", Font.PLAIN, 12));

        p.add(title,       BorderLayout.WEST);
        p.add(lblCompteur, BorderLayout.EAST);
        return p;
    }

    // ── Panneau gauche ──────────────────────────────────────────────
    private JPanel buildLeft() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBorder(new EmptyBorder(8, 12, 8, 8));
        p.setPreferredSize(new Dimension(220, 0));

        // --- Prototypes info ---
        p.add(sectionLabel("Prototypes disponibles"));
        p.add(Box.createVerticalStrut(4));
        for (String type : new String[]{"Guerrier", "Archer", "Mage"}) {
            Personnage proto = registre.getTousLesPrototypes().get(type);
            JLabel l = new JLabel(String.format("%s  (PV:%d ATK:%d DEF:%d)",
                    type, proto.getPointsDeVie(), proto.getAttaque(), proto.getDefense()));
            l.setFont(new Font("SansSerif", Font.PLAIN, 12));
            l.setAlignmentX(Component.LEFT_ALIGNMENT);
            p.add(l);
            p.add(Box.createVerticalStrut(2));
        }

        p.add(Box.createVerticalStrut(14));
        p.add(new JSeparator());
        p.add(Box.createVerticalStrut(14));

        // --- Formulaire clonage ---
        p.add(sectionLabel("Cloner un personnage"));
        p.add(Box.createVerticalStrut(6));

        p.add(new JLabel("Type :"));
        cbType = new JComboBox<>(new String[]{"Guerrier", "Archer", "Mage"});
        cbType.setMaximumSize(new Dimension(Integer.MAX_VALUE, 26));
        cbType.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(cbType);
        p.add(Box.createVerticalStrut(6));

        p.add(new JLabel("Nom du clone :"));
        tfNom = new JTextField("Clone-1");
        tfNom.setMaximumSize(new Dimension(Integer.MAX_VALUE, 26));
        tfNom.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(tfNom);
        p.add(Box.createVerticalStrut(10));

        JButton btnClone = new JButton("Cloner");
        btnClone.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnClone.addActionListener(e -> clonerPersonnage());
        p.add(btnClone);
        p.add(Box.createVerticalStrut(4));

        JButton btnVider = new JButton("Vider l'armee");
        btnVider.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnVider.addActionListener(e -> viderArmee());
        p.add(btnVider);

        return p;
    }

    // ── Table ────────────────────────────────────────────────────────
    private JScrollPane buildTable() {
        String[] cols = {"#", "Nom", "Type", "PV", "Attaque", "Defense", "Competences"};
        modelTable = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tableArmee = new JTable(modelTable);
        tableArmee.setRowHeight(24);
        tableArmee.setFont(new Font("SansSerif", Font.PLAIN, 12));

        int[] widths = {30, 120, 75, 40, 55, 55, 220};
        for (int i = 0; i < widths.length; i++)
            tableArmee.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);

        JScrollPane sp = new JScrollPane(tableArmee);
        sp.setBorder(new EmptyBorder(8, 0, 8, 12));
        return sp;
    }

    // ── Actions ──────────────────────────────────────────────────────
    private void clonerPersonnage() {
        String type = (String) cbType.getSelectedItem();
        String nom  = tfNom.getText().trim();
        if (nom.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veuillez saisir un nom.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Personnage clone = registre.obtenir(type);
        clone.setNom(nom);
        armée.add(clone);

        modelTable.addRow(new Object[]{
            armée.size(),
            clone.getNom(),
            clone.getType(),
            clone.getPointsDeVie(),
            clone.getAttaque(),
            clone.getDefense(),
            String.join(", ", clone.getCompetences())
        });

        lblCompteur.setText("Armée : " + armée.size() + " personnage(s)");
        tfNom.setText("Clone-" + (armée.size() + 1));
    }

    private void viderArmee() {
        armée.clear();
        modelTable.setRowCount(0);
        lblCompteur.setText("Armée : 0 personnage(s)");
        tfNom.setText("Clone-1");
    }

    // ── Helper ───────────────────────────────────────────────────────
    private JLabel sectionLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.BOLD, 13));
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainUI().setVisible(true));
    }
}