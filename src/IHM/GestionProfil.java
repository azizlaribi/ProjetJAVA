package IHM;

import Model.Profil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class GestionProfil extends JFrame {
    ArrayList<Profil> data =new ArrayList<>();//declaration de tableau
    JButton  btnSave;
    JLabel lb_nom , lb_prenom , lb_pseudo ,help;
    TextField tf_nom , tf_prenom , tf_pseudo;
    JList jl ;
    JSplitPane jsp;
    DefaultListModel model;
    JTabbedPane jtp;

    GestionProfil(){
        this.setTitle("gestion profile ");
        this.setSize(1000,700);
        this.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

        lb_nom= new JLabel("nom");
        lb_prenom= new JLabel("prenom");
        lb_pseudo= new JLabel("pseudo");
        help= new JLabel("help");
        btnSave= new JButton("Save");
        tf_nom= new TextField(10);
        tf_prenom= new TextField(10);
        tf_pseudo= new TextField(10);
        JPanel pn = new JPanel();
        pn.setLayout(new FlowLayout());
        pn.add(lb_nom);
        pn.add(tf_nom);
        pn.add(lb_prenom);
        pn.add(tf_prenom);
        pn.add(lb_pseudo);
        pn.add(tf_pseudo);
        pn.add(btnSave);

        this.setLayout( new BorderLayout());
        this.add(pn,BorderLayout.NORTH);
        this.add(help,BorderLayout.SOUTH);
        jsp=new JSplitPane();
        jl=new JList();
        model = new DefaultListModel();
        jl.setModel(model);
        jl.setPreferredSize( new Dimension(200,600));
        jtp= new JTabbedPane();
        jsp.setRightComponent(jtp);
        jsp.setLeftComponent(jl);

        this.add(jsp,BorderLayout.CENTER);
        //Event
        lb_nom.addMouseListener(new Ecouteurlbl(this));
        lb_prenom.addMouseListener(new Ecouteurlbl(this));
        lb_pseudo.addMouseListener(new Ecouteurlbl(this));

        tf_nom.addMouseListener(new EcouteurTextfield(this));
        tf_prenom.addMouseListener(new EcouteurTextfield(this));
        tf_pseudo.addMouseListener(new EcouteurTextfield(this));

        //bouton save
        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {//classe annonyme
                String nom =tf_nom.getText();
                String prenom =tf_prenom.getText();
                String pseudo =tf_pseudo.getText();
                data.add(new Profil(nom,prenom,pseudo));
                model.addElement(pseudo);//yzidlek el element f jl al ysar
            }
        });

        jl.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if(e.getClickCount()==2){
                    String ps=jl.getSelectedValue()+"";
                    FormPanel fp=new FormPanel(ps);
                    jtp.addTab(ps,fp);
                }
                if(e.getButton()==MouseEvent.BUTTON3){
                    MyPopUpMenu popup= new MyPopUpMenu(GestionProfil.this);
                    popup.show(jl,e.getX(),e.getY());
                }
            }
        });














    }
}
