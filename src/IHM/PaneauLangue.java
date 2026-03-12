package IHM;


import javax.swing.*;

public class PaneauLangue extends JPanel {
    JLabel lb_langue;
    JSpinner spin;
    public  PaneauLangue(String langue){
        lb_langue= new JLabel(langue);
        this.add(lb_langue);
        spin = new JSpinner( new SpinnerNumberModel(1,1,5,1));
        this.add(lb_langue);
        this.add(spin);

    }
}
