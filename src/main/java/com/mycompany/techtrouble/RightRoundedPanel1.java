/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.techtrouble;

/**
 *
 * @author Morfe
 */

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.BasicStroke;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import javax.swing.JPanel;

public class RightRoundedPanel1 extends JPanel {

    private double radius = 22.5;
    private int strokeWidth = 1;

    private Color backgroundColor = Color.decode("#E8F0FF");
    private Color strokeColor = new Color(8, 19, 38, 50);

    public RightRoundedPanel1() {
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

        int w = getWidth();
        int h = getHeight();

        float half = strokeWidth / 2f;

        // Panel background shape
        Path2D background = new Path2D.Float();

        background.moveTo(0, 0);
        background.lineTo(w - radius, 0);

        // Top-right corner
        background.quadTo(w, 0, w, radius);

        background.lineTo(w, h - radius);

        // Bottom-right corner
        background.quadTo(w, h, w - radius, h);

        background.lineTo(0, h);
        background.closePath();

        // Draw background
        g2.setColor(backgroundColor);
        g2.fill(background);

        // Border without left vertical stroke
        Path2D border = new Path2D.Float();

        border.moveTo(half, half);
        border.lineTo(w - radius - half, half);

        // Top-right rounded border
        border.quadTo(
            w - half, half,
            w - half, radius + half
        );

        border.lineTo(w - half, h - radius - half);

        // Bottom-right rounded border
        border.quadTo(
            w - half, h - half,
            w - radius - half, h - half
        );

        border.lineTo(half, h - half);

        // Draw border
        g2.setColor(strokeColor);
        g2.setStroke(new BasicStroke(strokeWidth));
        g2.draw(border);

        g2.dispose();
    }

    // Change corner radius
    public void setRadius(int radius) {
        this.radius = radius;
        repaint();
    }

    // Change border thickness
    public void setStrokeWidth(int strokeWidth) {
        this.strokeWidth = strokeWidth;
        repaint();
    }

    // Change background color
    public void setBackgroundColor(Color color) {
        this.backgroundColor = color;
        repaint();
    }

    // Change border color
    public void setStrokeColor(Color color) {
        this.strokeColor = color;
        repaint();
    }
}
