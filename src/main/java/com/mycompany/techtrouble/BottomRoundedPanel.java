/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.techtrouble;

/**
 *
 * @author Morfe
 */
import java.awt.*;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;
import javax.swing.*;

public class BottomRoundedPanel extends JPanel {

    private int radius = 35;

    public BottomRoundedPanel() {
        setOpaque(false);
        setBackground(Color.decode("#07132C"));
    }

    public BottomRoundedPanel(int radius) {
        this.radius = radius;
        setOpaque(false);
        setBackground(Color.decode("#07132C"));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        int w = getWidth();
        int h = getHeight();
        int r = radius;

        Path2D path = new Path2D.Double();

        // Top-left
        path.moveTo(0, 0);

        // Top-right
        path.lineTo(w, 0);

        // Right side
        path.lineTo(w, h - r);

        // Bottom-right curve
        path.quadTo(w, h, w - r, h);

        // Bottom edge
        path.lineTo(r, h);

        // Bottom-left curve
        path.quadTo(0, h, 0, h - r);

        path.closePath();

        g2.setColor(getBackground());
        g2.fill(path);

        g2.dispose();
    }
}