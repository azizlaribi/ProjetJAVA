package IHM;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyPopUpMenu  extends JPopupMenu {
    GestionProfil ge ;
    MyPopUpMenu( GestionProfil ge){
        this.ge=ge;
        JMenuItem itemMod=new JMenuItem("Modifier");
        JMenuItem itemsup=new JMenuItem("Supprimer");
        JMenuItem itemsuptt=new JMenuItem("Suprimer tt");
        this.add(itemMod);
        this.add(itemsup);
        this.add(itemsuptt);
        itemsuptt.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ge.model.clear();
                ge.jtp.removeAll();
            }
        });
        itemsup.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                ge.model.remove(ge.jl.locationToIndex(MyPopUpMenu.this.getLocation()));

            }
        });


    }


}
