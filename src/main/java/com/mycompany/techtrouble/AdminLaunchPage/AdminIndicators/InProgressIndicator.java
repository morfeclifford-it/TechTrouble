
package com.mycompany.techtrouble.AdminLaunchPage.AdminIndicators;

import java.awt.*;
import javax.swing.*;

public class InProgressIndicator extends JPanel {

    private int radius = 20;
    private JLabel title;

    public InProgressIndicator() {
        setOpaque(false);
        setLayout(null);

        setPreferredSize(new Dimension(130, 35));
        setMinimumSize(new Dimension(130, 35));

        title = new JLabel("In Progress", SwingConstants.CENTER);
        title.setFont(new Font("Gadugi", Font.BOLD, 14));
        title.setForeground(Color.WHITE);
        title.setBounds(0, 0, 130, 35);

        add(title);
    }

    public void setStatus(String status) {

        if (status == null) {
            status = "Unknown";
        }

        title.setText(status);

        switch (status.trim().toLowerCase()) {

            case "pending":
                setBackground(Color.decode("#C79E48"));
                break;

            case "in progress":
            case "in-progress":
                setBackground(Color.decode("#1952A9"));
                break;

            case "resolved":
                setBackground(Color.decode("#4CAF50"));
                break;

            default:
                setBackground(Color.GRAY);
                break;
        }

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setColor(getBackground());
        g2.fillRoundRect(
            0, 0,
            getWidth(), getHeight(),
            radius, radius
        );

        g2.dispose();
    }

    public void setRadius(int radius) {
        this.radius = radius;
        repaint();
    }
}
