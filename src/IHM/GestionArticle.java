package IHM;

import Addapter.ArticleTableModel;
import DataBase.ArticleManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class GestionArticle extends JFrame {
    JTable jtarticle;
    JTextField tidArticle, tnom, tquantite, tdescription;
    JLabel lidArticle, lnom, lquantite, ldescription;
    JButton btn_save;
    ArticleTableModel model;

    GestionArticle() {
        setTitle("Gestion Articles:");
        setSize(900, 600);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setResizable(true);

        JPanel jp = new JPanel();
        lidArticle = new JLabel("idArticle");
        lnom = new JLabel("nom");
        lquantite = new JLabel("quantite");
        ldescription = new JLabel("description");

        tidArticle = new JTextField(10);
        tnom = new JTextField(10);
        tquantite = new JTextField(10);
        tdescription = new JTextField(10);
        btn_save = new JButton("Save");

        jp.add(lidArticle);
        jp.add(tidArticle);
        jp.add(lnom);
        jp.add(tnom);
        jp.add(lquantite);
        jp.add(tquantite);
        jp.add(ldescription);
        jp.add(tdescription);
        jp.add(btn_save);

        String requete = "select * from article";
        ArticleManager manager = new ArticleManager();
        ResultSet rs = manager.selectArticle(requete);

        model = new ArticleTableModel(rs, manager);
        jtarticle = new JTable();
        jtarticle.setModel(model);
        this.add(new JScrollPane(jtarticle));

        this.add(jp, BorderLayout.NORTH);

        btn_save.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int idArticle = Integer.parseInt(tidArticle.getText());
                String nom = tnom.getText();
                double quantite = Double.parseDouble(tquantite.getText());
                String description = tdescription.getText();
                model.ajouterArticle(idArticle, nom, quantite, description);
            }
        });
    }
}
