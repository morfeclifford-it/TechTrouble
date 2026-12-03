/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.techtrouble.LaboratoriesPages;

/**
 *
 * @author Morfe
 */
import java.awt.*;
import javax.swing.*;

public class InformationPanel extends JPanel {

    private int radius = 40;

    private Color backgroundColor = Color.decode("#07255B");

    public InformationPanel() {
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Background fill
        g2.setColor(backgroundColor);

        g2.fillRoundRect(
            0, 0,
            getWidth(),
            getHeight(),
            radius,
            radius
        );

        g2.dispose();
    }

    public void setRadius(int radius) {
        this.radius = radius;
        repaint();
    }

    public void setBackgroundColor(Color color) {
        this.backgroundColor = color;
        repaint();
    }
}