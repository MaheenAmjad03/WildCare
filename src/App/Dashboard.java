package App;

import javax.swing.*;
import java.awt.*;

public class Dashboard {

    public static void main(String[] args){

        JFrame frame = new JFrame("WildCare");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 600);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        frame.setLayout(new BorderLayout());

        frame.add(SideBar.getSidebar(), BorderLayout.WEST);
        frame.add(panel, BorderLayout.CENTER);

        frame.setVisible(true);

    }

}