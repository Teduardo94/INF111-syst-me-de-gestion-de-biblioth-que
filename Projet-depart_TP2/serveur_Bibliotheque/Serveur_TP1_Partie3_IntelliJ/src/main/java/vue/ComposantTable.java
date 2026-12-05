package vue;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseListener;
import java.util.Vector;

public class ComposantTable extends JPanel {
    private JTable table;
    private String[] nomsColonnes;
    private DefaultTableModel modele;

    public ComposantTable(String titre, int largeur, int hauteur,
                          String[] nomsColonnes) {
        this.nomsColonnes = nomsColonnes;
        this.table = new JTable();
        this.table.setFont(Config.fonte);

        modele = new DefaultTableModel(nomsColonnes, 0) {
            @Override
            public boolean isCellEditable(int ligne, int colonne) {
                return false;
            }
        };
        table.setModel(modele);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setReorderingAllowed(false);

        JScrollPane defilement = new JScrollPane(table);
        defilement.setPreferredSize(new Dimension(largeur, hauteur));

        setLayout(new BorderLayout());
        add(new JLabel(titre), BorderLayout.NORTH);
        add(defilement, BorderLayout.CENTER);
    }

    public void enregistrerEcouteur(MouseListener ml) {
        table.addMouseListener(ml);
    }

    public int ligneSelectionnee() {
        return table.getSelectedRow();
    }

    public void mettreAJour(Vector<Vector<String>> donnees) {
        modele.setRowCount(0);
        for (Vector<String> ligne : donnees) {
            modele.addRow(ligne);
        }
    }
}
