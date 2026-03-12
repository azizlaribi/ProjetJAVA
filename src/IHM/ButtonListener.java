package IHM;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonListener  implements ActionListener {
    DashBoard dash;
    ButtonListener(DashBoard dash){
        this.dash=dash;
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == dash.itemFlow) {
            Flow f=new Flow();
            f.setVisible(true);
        }
        if (e.getSource() == dash.itemborder) {
            Border b=new Border();
            b.setVisible(true);
        }
        if (e.getSource() == dash.itemGrid) {
            Grid g=new Grid();
            g.setVisible(true);
        }
        if (e.getSource() == dash.itemcv) {
            CurriculumVitae cv = new CurriculumVitae();
            cv.setVisible(true);
        }
        if (e.getSource() == dash.itemge) {
            GestionProfil gp = new GestionProfil();
            gp.setVisible(true);
        }
        if (e.getSource() == dash.itemgse) {
            Gestionetudiant ge = new Gestionetudiant();
            ge.setVisible(true);
        }
        if (e.getSource() == dash.itemga) {
            GestionArticle ga = new GestionArticle();
            ga.setVisible(true);
        }
    }
}
