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
import java.awt.geom.Path2D;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class InnerTransparentPanel extends JPanel {

    private int radius = 80;

    private Color panelColor = new Color(156, 189, 239, 51);

    public InnerTransparentPanel() {
        setOpaque(false);
        setBorder(new EmptyBorder(5, 5, 5, 5));
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        int width = getWidth();
        int height = getHeight();

        Path2D path = new Path2D.Float();

        // Top-left rounded corner
        path.moveTo(0, radius);
        path.quadTo(0, 0, radius, 0);

        // Top edge and top-right rounded corner
        path.lineTo(width - radius, 0);
        path.quadTo(width, 0, width, radius);

        // Right edge
        path.lineTo(width, height);

        // Bottom edge (square corners)
        path.lineTo(0, height);
        path.closePath();

        g2.setColor(panelColor);
        g2.fill(path);

        g2.dispose();
    }

    public void setRadius(int radius) {
        this.radius = radius;
        repaint();
    }

    public void setPanelColor(Color color) {
        this.panelColor = color;
        repaint();
    }
}
