/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.techtrouble.AdminLaunchPage.AdminIndicators;

/**
 *
 * @author Morfe
 */
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.*;

public class InProgressIndicator extends JPanel {

    private int radius = 28;

    public InProgressIndicator() {
        setOpaque(false);
        setBackground(Color.decode("#1952A9"));
        
     JLabel title = new JLabel("In-Progress");

        title.setFont(new Font("Gadugi", Font.BOLD, 14));
        title.setForeground(Color.WHITE);

        title.setBounds(20, 20, 200, 30);

        add(title);
    }

    @Override
    protected void paintComponent(Graphics g) {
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
 