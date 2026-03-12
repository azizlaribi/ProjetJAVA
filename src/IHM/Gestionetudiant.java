package IHM;

import Addapter.EtudiantTableModel;
import DataBase.EtudiantManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;

public class Gestionetudiant extends JFrame {
    JTable jtetudiant;
    JTextField tcin, tprenom, tnom, tmoyenne, trech;
    JLabel lcin,lnom,lprenom,lmoyenne,lrechr;
    JButton btn_save;
    EtudiantTableModel model;

    Gestionetudiant() {
        setTitle("Gestion Etudiants:");
        setSize(900, 600);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        this.setResizable(true);


        //creation interface
        JPanel jp = new JPanel();
        lcin = new JLabel("CIN");
        lnom = new JLabel("nom");
        lprenom = new JLabel("prenom");
        lmoyenne = new JLabel("moyenne");

        tcin = new JTextField(10);
        tnom = new JTextField(10);
        tprenom = new JTextField(10);
        tmoyenne = new JTextField(10);
        btn_save = new JButton("Save");
        jp.add(lcin);
        jp.add(tcin);
        jp.add(lnom);
        jp.add(tnom);
        jp.add(lprenom);
        jp.add(tprenom);
        jp.add(lmoyenne);
        jp.add(tmoyenne);
        jp.add(btn_save);

        String requette_getAll="select*from etudiant";
        EtudiantManager manager=new EtudiantManager();
        ResultSet rs = manager.selectEtudiant(requette_getAll);//taml excecution lel requette select



        model=new EtudiantTableModel(rs,manager);
        jtetudiant=new JTable();
        jtetudiant.setModel(model);
        this.add(new JScrollPane(jtetudiant));//jscroll taml scroll auto


        JPanel jps = new JPanel();
        trech = new JTextField(20);

        lrechr = new JLabel("Rechercher:");
        jps.add(lrechr);
        jps.add(trech);

        this.add(jp, BorderLayout.NORTH);
        this.add(jps, BorderLayout.SOUTH);

        btn_save.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int cin=Integer.parseInt(tcin.getText());
                String nom=tnom.getText();
                String prenom=tprenom.getText();
                double moyenne=Double.parseDouble(tmoyenne.getText());

                model.ajouterEtudiant(cin,nom,prenom,moyenne);
            }
        });

        jtetudiant.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                //popupmenu supprimer
                int selectedRow=jtetudiant.rowAtPoint(e.getPoint());
      ;      }
        });

    }


}