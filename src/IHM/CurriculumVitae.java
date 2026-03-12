package IHM;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class CurriculumVitae extends JFrame {

    // Composants
    JLabel lb_titre;
    JButton btn_valider;
    JButton btn_quiter;
    JLabel tf_nom;
    JTextField JTextField;

    // JList
    JLabel lb_competences;
    JList<String> list_competences;
    JScrollPane scroll;

    // JRadioButton
    JLabel lb_sexe;
    JRadioButton rb_homme;
    JRadioButton rb_femme;
    ButtonGroup bg_sexe;

    // JCheckBox
    JLabel lb_loisirs;
    JCheckBox cb_sport;
    JCheckBox cb_musique;
    JCheckBox cb_lecture;

    // Panels
    JPanel panelNom;
    JPanel panelCompetences;
    JPanel panelSexe;
    JPanel panelLoisirs;
    JPanel paneville;
    JPanel panefile;
    JPanel panelBoutons;

    JLabel lb_ville;
    JComboBox c1;

    JButton bf;
    JLabel lb_file;
    JFileChooser file;
    File selectedFile;

    CurriculumVitae(){

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800, 600);
        this.setTitle("Curriculum Vitae");

        //  6 lignes
        this.setLayout(new GridLayout(6,1));

        // Titre
        lb_titre = new JLabel("Curriculum Vitae Form");
        lb_titre.setForeground(Color.CYAN);
        lb_titre.setBackground(Color.darkGray);
        lb_titre.setOpaque(true);
        lb_titre.setFont(new Font(Font.SERIF, Font.ITALIC, 40));
        lb_titre.setHorizontalAlignment(JLabel.CENTER);
        this.add(lb_titre);

        // Nom
        tf_nom = new JLabel("Name: ");
        JTextField = new JTextField(20);

        panelNom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelNom.add(tf_nom);
        panelNom.add(JTextField);
        this.add(panelNom);

        // Compétences JList
        lb_competences = new JLabel("Compétences :");

        String[] competences = {"Java", "Python", "C++", "HTML", "CSS", "JavaScript"};

        list_competences = new JList<>(competences);

        list_competences.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        scroll = new JScrollPane(list_competences);
        scroll.setPreferredSize(new Dimension(150,100));

        panelCompetences = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelCompetences.add(lb_competences);
        panelCompetences.add(scroll);
        this.add(panelCompetences);

        //  Sexe JRadioButton
        lb_sexe = new JLabel("Sexe :");
        rb_homme = new JRadioButton("Homme");
        rb_femme = new JRadioButton("Femme");
        bg_sexe = new ButtonGroup();
        bg_sexe.add(rb_homme);
        bg_sexe.add(rb_femme);

        panelSexe = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelSexe.add(lb_sexe);
        panelSexe.add(rb_homme);
        panelSexe.add(rb_femme);
        this.add(panelSexe);

        //  Loisirs JCheckBox
        lb_loisirs = new JLabel("Loisirs :");
        cb_sport = new JCheckBox("Sport");
        cb_musique = new JCheckBox("Musique");
        cb_lecture = new JCheckBox("Lecture");

        panelLoisirs = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelLoisirs.add(lb_loisirs);
        panelLoisirs.add(cb_sport);
        panelLoisirs.add(cb_musique);
        panelLoisirs.add(cb_lecture);
        this.add(panelLoisirs);

        paneville = new JPanel(new FlowLayout(FlowLayout.LEFT));
        String[] v = {"ville", "nabeul", "tunis", "sfax", "hammamat", "sousse", "..."};
        c1 = new JComboBox(v);
        lb_ville = new JLabel("votre ville : ");
        paneville.add(lb_ville);
        paneville.add(c1);
        this.add(paneville);

        panefile = new JPanel(new FlowLayout(FlowLayout.LEFT));
        file = new JFileChooser();
        bf = new JButton("open file");
        bf.addActionListener(new Buttonlistner());
        lb_file = new JLabel("choose a file");
        panefile.add(lb_file);
        panefile.add(bf);
        this.add(panefile);



        //  Boutons
        btn_valider = new JButton("Valider");
        btn_quiter = new JButton("Quitter");

        panelBoutons = new JPanel();
        panelBoutons.add(btn_valider);
        panelBoutons.add(btn_quiter);
        this.add(panelBoutons);

        // Listeners
        btn_valider.addActionListener(new Buttonlistner());
        btn_quiter.addActionListener(new Buttonlistner());

    }

    class Buttonlistner implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {

            if (e.getSource() == bf) {
                int result = file.showSaveDialog(CurriculumVitae.this);

                if (result == JFileChooser.APPROVE_OPTION) {
                    selectedFile = file.getSelectedFile();
                    lb_file.setText(selectedFile.getAbsolutePath());
                }
            }

            if (e.getSource() == btn_quiter) {
                System.exit(0);
            }

            if (e.getSource() == btn_valider) {

                // Nom
                String nom = JTextField.getText();

                // Compétences
                java.util.List<String> selected = list_competences.getSelectedValuesList();
                String competences = "";
                for(String s : selected){
                    competences += s + " ";
                }

                // Sexe
                String sexe = "";
                if(rb_homme.isSelected()) sexe = "Homme";
                else if(rb_femme.isSelected()) sexe = "Femme";

                // Loisirs
                String loisirs = "";
                if(cb_sport.isSelected()) loisirs += "Sport ";
                if(cb_musique.isSelected()) loisirs += "Musique ";
                if(cb_lecture.isSelected()) loisirs += "Lecture ";

                // Générer le fichier HTML
                File f = new File("cv.html");
                try {
                    FileWriter fw = new FileWriter(f, false);
                    fw.write("<html>" +
                            "<title>CV</title>" +
                            "<body>" +
                            "<h2>Nom : " + nom + "</h2>" +
                            "<h3>Sexe : " + sexe + "</h3>" +
                            "<h3>Compétences :</h3>" +
                            "<p>" + competences + "</p>" +
                            "<h3>Loisirs : " + loisirs + "</h3>" +
                            "</body>" +
                            "</html>");
                    fw.close();

                    Desktop.getDesktop().open(f);
                } catch(IOException ex){
                    throw new RuntimeException(ex);
                }
            }
        }
    }

}