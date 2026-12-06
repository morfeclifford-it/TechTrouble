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
import javax.swing.border.EmptyBorder;

public class BackNavigation extends JPanel {

    private int radius = 60;
    private int strokeWidth = 4;

    private Color normalBackground = new Color(0, 0, 0, 0);
    private Color hoverBackground = Color.decode("#F0BD4F");

    private Color strokeColor = Color.decode("#081326");
    private Color currentBackground = normalBackground;

    private Timer hoverTimer;
    private float animationProgress = 0f;
    private boolean hovering = false;

    public BackNavigation() {

        setOpaque(false);
        setBackground(new Color(0, 0, 0, 0));
        setBorder(new EmptyBorder(10, 10, 10, 10));

        hoverTimer = new Timer(15, e -> {

            if (hovering) {
                animationProgress = Math.min(1f, animationProgress + 0.08f);
            } else {
                animationProgress = Math.max(0f, animationProgress - 0.08f);
            }

            currentBackground = interpolateColor(
                normalBackground,
                hoverBackground,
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

        int a = (int) (start.getAlpha()
                + (end.getAlpha() - start.getAlpha()) * progress);

        return new Color(r, g, b, a);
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

        // Animated background
        g2.setColor(currentBackground);
        g2.fill(new RoundRectangle2D.Float(
            strokeWidth,
            strokeWidth,
            width - strokeWidth * 2,
            height - strokeWidth * 2,
            radius,
            radius
        ));

        // Fixed stroke
        g2.setColor(strokeColor);
        g2.setStroke(new BasicStroke(strokeWidth));

        g2.draw(new RoundRectangle2D.Float(
            strokeWidth / 2f,
            strokeWidth / 2f,
            width - strokeWidth,
            height - strokeWidth,
            radius,
            radius
        ));

        g2.dispose();
    }

    public void setRadius(int radius) {
        this.radius = radius;
        repaint();
    }

    public void setStrokeWidth(int strokeWidth) {
        this.strokeWidth = strokeWidth;
        repaint();
    }
}