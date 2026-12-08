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
import javax.swing.*;

public class GradientLayeredPane extends JLayeredPane {

    private Color topColor = Color.decode("#E0ECFF");
    private Color bottomColor = Color.decode("#A8C9EF");

    public GradientLayeredPane() {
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
            0, 0, topColor,
            0, getHeight(), bottomColor
        );

        g2.setPaint(gradient);
        g2.fillRect(0, 0, getWidth(), getHeight());

        g2.dispose();
    }

    public void setTopColor(Color color) {
        this.topColor = color;
        repaint();
    }

    public void setBottomColor(Color color) {
        this.bottomColor = color;
        repaint();
    }
}