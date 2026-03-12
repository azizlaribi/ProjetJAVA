package IHM;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class EcouteurTextfield extends MouseAdapter {
    GestionProfil ge;
    EcouteurTextfield(GestionProfil ge){
        this.ge=ge;
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        if(e.getSource()==ge.tf_nom){
            ge.help.setText("Il doit contenir au moins 3 caracteres sans symboles");
        }
        if(e.getSource()==ge.tf_prenom){
            ge.help.setText("Il doit contenir au moins 3 caracteres sans symboles");
        }
        if(e.getSource()==ge.tf_pseudo){
            ge.help.setText("Il doit etre unique");
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        ge.help.setText("");
    }
}
