package IHM;

import javax.swing.*;
import java.awt.*;

public class Grid extends JFrame {
    JButton b1,b2,b3,b4,b5;
    Grid(){
        this.setTitle("fenetre grid");
        this.setSize(1000,700);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        b1= new JButton("b1");
        b2= new JButton("b2");
        b3=new JButton("b3");
        b4=new JButton("b4");
        b5=new JButton("b5");
        this.setLayout( new GridLayout( 2,3));
        this.add(b1);
        this.add(b2);
        this.add(b3);
        this.add(b4);
        this.add(b5);


    }
}
