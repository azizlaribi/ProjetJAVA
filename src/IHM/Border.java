package IHM;

import javax.swing.*;
import java.awt.*;

public class Border extends JFrame {
    JButton b1,b2,b3,b4,b5,b6;
    Border(){
        this.setTitle("fenetre border");
        this.setSize(1000,700);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        b1= new JButton("b1");
        b2= new JButton("b2");
        b3=new JButton("b3");
        b4=new JButton("b4");
        b5=new JButton("b5");
        b6=new JButton("b6");
        this.setLayout(new BorderLayout());
        this.add(b1,BorderLayout.NORTH);
        this.add(b5,BorderLayout.CENTER);
        this.add(b3,BorderLayout.EAST);
        this.add(b4,BorderLayout.WEST);
        JPanel ps = new JPanel();
        ps.setLayout( new FlowLayout());
        ps.add(b2);
        ps.add(b6);
        this.add(ps, BorderLayout.SOUTH);


    }


}
