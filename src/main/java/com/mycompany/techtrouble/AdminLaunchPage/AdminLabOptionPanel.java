/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.techtrouble.AdminLaunchPage;

/**
 *
 * @author Morfe
 */

import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.*;

public class AdminLabOptionPanel extends JLayeredPane {

    private int radius = 24;

     private Color endColor = Color.decode("#0B317D");
    private Color startColor = Color.decode("#0D2148");

    public AdminLabOptionPanel() {
        setOpaque(false);
        setLayout(null);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        GradientPaint gradient = new GradientPaint(
            0, 0, startColor,
            getWidth(), 0, endColor
        );

        g2.setPaint(gradient);

        g2.fill(new RoundRectangle2D.Float(
            0, 0,
            getWidth(),
            getHeight(),
            radius,
            radius
        ));

        g2.dispose();
    }
}