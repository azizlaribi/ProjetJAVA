package IHM;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormPanel  extends JPanel {
    JLabel lb_bv, lb_langue;
    JButton btnsave,btnfermer,btnpls;
    FormPanel(String ps){
        this.setLayout(new BorderLayout());//this tarja lel objet courant eli houwa el class
        lb_bv=new JLabel("Bienvenue  "+" "+ps);
        this.add(lb_bv,BorderLayout.NORTH);

        btnfermer=new JButton("Fermer");
        btnsave = new JButton("Save");
        JPanel psouth = new JPanel();//paneau
        psouth.add(btnfermer);//nhot les boutons fl paneau
        psouth.add(btnsave);
        this.add(psouth,BorderLayout.SOUTH);//w baed nhotouhom f south


        JPanel pcentre = new JPanel();
        lb_langue=new JLabel("Langues");
        btnpls = new JButton("+");
        pcentre.add(lb_langue);
        pcentre.add(btnpls);
        this.add(pcentre);


        //EVENT SUR +
        btnpls.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String langue= JOptionPane.showInputDialog(FormPanel.this,
                        "saisir une langue",
                        "Nouvelle langue",JOptionPane.WARNING_MESSAGE);
                PaneauLangue pl = new PaneauLangue(langue);
                pcentre.add(pl);
                pcentre.validate();

            }
        });




    }
}
