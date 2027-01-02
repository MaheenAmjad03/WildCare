package App;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SideBar {

    private static JButton dashboard;
    private static JButton register;
    private static JButton discharge;

    public static JPanel getSidebar(){
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        dashboard = new JButton("Dashboard");
        register = new JButton("Register ");
        discharge = new JButton("Discharge");

        dashboard.setFocusPainted(false);
        register.setFocusPainted(false);
        discharge.setFocusPainted(false);

        dashboard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        register.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        discharge.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

        selectDashboard();

        dashboard.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SideBar.selectDashboard();
            }
        });

        register.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SideBar.selectRegister();
            }
        });

        discharge.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SideBar.selectDischarge();
            }
        });

        JLabel wildCare = new JLabel("WildCare");
        wildCare.setForeground(Colors.getWhite());
        wildCare.setFont(Fonts.getTitle());
        wildCare.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));
        wildCare.setHorizontalAlignment(JLabel.CENTER);

        sidebar.add(wildCare);
        sidebar.add(Box.createVerticalStrut(20));
        sidebar.add(dashboard);
        sidebar.add(Box.createVerticalStrut(20));
        sidebar.add(register);
        sidebar.add(Box.createVerticalStrut(20));
        sidebar.add(discharge);

        sidebar.setPreferredSize(new Dimension(200, 610));
        sidebar.setBackground(Colors.getForestGreen());

        return sidebar;

    }

    public static void selectDashboard(){

        dashboard.setFont(Fonts.getNormal());
        register.setFont(Fonts.getBold());
        discharge.setFont(Fonts.getBold());

        dashboard.setBackground(Colors.getSage());
        register.setBackground(Colors.getForestGreen());
        discharge.setBackground(Colors.getForestGreen());

        dashboard.setForeground(Colors.getForestGreen());
        register.setForeground(Colors.getSage());
        discharge.setForeground(Colors.getSage());

        dashboard.setBorder(
                BorderFactory.createLineBorder(Colors.getForestGreen(), 10)
        );
        register.setBorder(null);
        discharge.setBorder(null);

    }

    public static void selectRegister(){

        register.setFont(Fonts.getNormal());
        dashboard.setFont(Fonts.getBold());
        discharge.setFont(Fonts.getBold());

        register.setBackground(Colors.getSage());
        dashboard.setBackground(Colors.getForestGreen());
        discharge.setBackground(Colors.getForestGreen());

        register.setForeground(Colors.getForestGreen());
        dashboard.setForeground(Colors.getSage());
        discharge.setForeground(Colors.getSage());

        register.setBorder(
                BorderFactory.createLineBorder(Colors.getForestGreen(), 10)
        );
        dashboard.setBorder(null);
        discharge.setBorder(null);

    }

    public static void selectDischarge(){

        discharge.setFont(Fonts.getNormal());
        register.setFont(Fonts.getBold());
        dashboard.setFont(Fonts.getBold());

        discharge.setBackground(Colors.getSage());
        register.setBackground(Colors.getForestGreen());
        dashboard.setBackground(Colors.getForestGreen());

        discharge.setForeground(Colors.getForestGreen());
        register.setForeground(Colors.getSage());
        dashboard.setForeground(Colors.getSage());

        discharge.setBorder(
                BorderFactory.createLineBorder(Colors.getForestGreen(), 10)
        );
        register.setBorder(null);
        dashboard.setBorder(null);

    }
}