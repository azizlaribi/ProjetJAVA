package IHM;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.*;

public class DashBoard extends JFrame {
    JMenuBar menuBar;
    JMenu menutp1, menutp2, menuds;
    JMenuItem itemFlow, itemGrid,itemborder,itemcv,itemge,itemgse,itemga;
    DashBoard() {
        this.setTitle("TPJava");
        this.setSize(1000, 700);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //creation interface
        menuBar = new JMenuBar();
        menutp1 = new JMenu("Tp1");
        menutp2 = new JMenu("Tp2");
        itemcv = new JMenuItem("cv");
        itemge = new JMenuItem("gestion profil");
        itemgse = new JMenuItem("Gestion etudiant");
        itemFlow = new JMenuItem("flow");
        itemGrid = new JMenuItem("grid");
        itemborder = new JMenuItem("border");
        menutp1.add(itemFlow);
        menutp1.add(itemGrid);
        menutp1.add(itemborder);
        menutp2.add(itemcv);
        menutp2.add(itemge);
        menutp2.add(itemgse);
        menuBar.add(menutp1);
        menuBar.add(menutp2);
        menuds = new JMenu("DS");
        itemga = new JMenuItem("GestionArticle");
        menuds.add(itemga);
        menuBar.add(menuds);
        this.setJMenuBar(menuBar);



        // event
        itemFlow.addActionListener(new ButtonListener(this));
        itemborder.addActionListener(new ButtonListener(this));
        itemGrid.addActionListener(new ButtonListener(this));
        itemcv.addActionListener(new ButtonListener(this));
        itemge.addActionListener(new ButtonListener(this));
        itemgse.addActionListener(new ButtonListener(this));
        itemga.addActionListener(new ButtonListener(this));


    }


}
