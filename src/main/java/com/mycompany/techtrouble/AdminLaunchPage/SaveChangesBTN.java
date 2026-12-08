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
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.*;

public class SaveChangesBTN extends JButton {

    private int radius = 30;

    private Color normalColor = Color.decode("#134294");
    private Color hoverColor = Color.decode("#071836");
    private Color currentColor = normalColor;

    private Timer hoverTimer;
    private float animationProgress = 0f;
    private boolean hovering = false;

    public SaveChangesBTN() {

        setFont(new Font("Gadugi", Font.BOLD, 16));
        setForeground(Color.decode("#D3E3FC"));

        setBorderPainted(false);
        setFocusPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);

        setCursor(new Cursor(Cursor.HAND_CURSOR));

        hoverTimer = new Timer(15, e -> {

            if (hovering) {
                animationProgress = Math.min(1f, animationProgress + 0.075f);
            } else {
                animationProgress = Math.max(0f, animationProgress - 0.075f);
            }

            currentColor = interpolateColor(
                normalColor,
                hoverColor,
                animationProgress
            );

            repaint();

            if ((hovering && animationProgress >= 1f)
                    || (!hovering && animationProgress <= 0f)) {
                hoverTimer.stop();
            }
        });

        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                hovering = true;
                hoverTimer.start();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hovering = false;
                hoverTimer.start();
            }
        });
    }

    private Color interpolateColor(Color start, Color end, float progress) {

        int r = (int) (start.getRed()
                + (end.getRed() - start.getRed()) * progress);

        int g = (int) (start.getGreen()
                + (end.getGreen() - start.getGreen()) * progress);

        int b = (int) (start.getBlue()
                + (end.getBlue() - start.getBlue()) * progress);

        return new Color(r, g, b);
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setColor(currentColor);

        g2.fill(new RoundRectangle2D.Float(
            0, 0,
            getWidth(),
            getHeight(),
            radius,
            radius
        ));

        g2.dispose();

        super.paintComponent(g);
    }

    @Override
    protected void paintBorder(Graphics g) {
        // Remove default border
    }

    public void setRadius(int radius) {
        this.radius = radius;
        repaint();
    }
}
