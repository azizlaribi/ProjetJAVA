package IHM;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Ecouteurlbl extends MouseAdapter {
    GestionProfil ge;
    Ecouteurlbl(GestionProfil ge){
        this.ge=ge;
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        super.mouseEntered(e);
        if(e.getSource()==ge.lb_nom){
            ge.lb_nom.setForeground(Color.BLUE);
        }
        if(e.getSource()==ge.lb_prenom){
            ge.lb_prenom.setForeground(Color.BLUE);
        }
        if(e.getSource()==ge.lb_pseudo){
            ge.lb_pseudo.setForeground(Color.BLUE);
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        super.mouseExited(e);
        ge.lb_nom.setForeground(Color.BLACK);
        ge.lb_prenom.setForeground(Color.BLACK);
        ge.lb_pseudo.setForeground(Color.BLACK);

    }
}
