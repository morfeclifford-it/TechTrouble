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

public class MaintenanceHistoryPanel extends JPanel {

    private int radius = 45;

    private final Color[] gradientColors = {
        Color.decode("#0C1C38"),
        Color.decode("#102750"),
        Color.decode("#15366F"),
        Color.decode("#1A458F"),
        Color.decode("#1A458F"),
        Color.decode("#1F54B0")
    };

    public MaintenanceHistoryPanel() {
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        int width = getWidth();
        int height = getHeight();

        // Rounded panel shape
        RoundRectangle2D shape = new RoundRectangle2D.Float(
            0, 0, width, height, radius, radius
        );

        // Clip gradient inside rounded corners
        g2.setClip(shape);

        // -71 degree gradient angle
        double angle = Math.toRadians(-71);

        float centerX = width / 2f;
        float centerY = height / 2f;

        float dx = (float) (Math.cos(angle) * width / 2);
        float dy = (float) (Math.sin(angle) * height / 2);

        Point start = new Point(
            Math.round(centerX - dx),
            Math.round(centerY - dy)
        );

        Point end = new Point(
            Math.round(centerX + dx),
            Math.round(centerY + dy)
        );

        float[] fractions = {
            0.0f,
            0.20f,
            0.40f,
            0.60f,
            0.80f,
            1.0f
        };

        LinearGradientPaint gradient = new LinearGradientPaint(
            start,
            end,
            fractions,
            gradientColors
        );

        g2.setPaint(gradient);
        g2.fill(shape);

        g2.dispose();

        super.paintComponent(g);
    }

    public void setRadius(int radius) {
        this.radius = radius;
        repaint();
    }

    public int getRadius() {
        return radius;
    }
}
