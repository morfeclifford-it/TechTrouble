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
import java.awt.event.*;
import javax.swing.*;

public class Computers extends JPanel {

    private int radius = 20;
    private int strokeWidth = 3;

    // Default colors
    private Color strokeColor = Color.decode("#BCCDEB");
    private Color backgroundColor = new Color(0, 0, 0, 0);

    // Hover colors
    private Color hoverStrokeColor = Color.decode("#2F3C51");
    private Color hoverBackgroundColor = Color.decode("#F0BD4F");

    // Animated colors
    private Color currentStroke = strokeColor;
    private Color currentBackground = backgroundColor;

    private Timer hoverTimer;
    private int animationStep = 0;
    private boolean hovered = false;

    private static final int DURATION = 300;
    private static final int DELAY = 15;

    public Computers() {

        setOpaque(false);

        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                hovered = true;
                animateHover();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hovered = false;
                animateHover();
            }
        });
    }

    private void animateHover() {

        if (hoverTimer != null && hoverTimer.isRunning()) {
            hoverTimer.stop();
        }

        Color startStroke = currentStroke;
        Color startBackground = currentBackground;

        Color targetStroke =
                hovered ? hoverStrokeColor : strokeColor;

        Color targetBackground =
                hovered ? hoverBackgroundColor : backgroundColor;

        animationStep = 0;

        hoverTimer = new Timer(DELAY, e -> {

            animationStep++;

            float progress = Math.min(
                1f,
                (float) (animationStep * DELAY) / DURATION
            );

            // Smooth easing
            float smooth = progress * progress * (3 - 2 * progress);

            currentStroke = interpolateColor(
                startStroke, targetStroke, smooth
            );

            currentBackground = interpolateColor(
                startBackground, targetBackground, smooth
            );

            repaint();

            if (progress >= 1f) {
                currentStroke = targetStroke;
                currentBackground = targetBackground;

                hoverTimer.stop();
                repaint();
            }
        });

        hoverTimer.start();
    }

    private Color interpolateColor(Color start, Color end, float progress) {

        return new Color(
            interpolate(start.getRed(), end.getRed(), progress),
            interpolate(start.getGreen(), end.getGreen(), progress),
            interpolate(start.getBlue(), end.getBlue(), progress),
            interpolate(start.getAlpha(), end.getAlpha(), progress)
        );
    }

    private int interpolate(int start, int end, float progress) {
        return Math.round(start + (end - start) * progress);
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Animated background
        g2.setColor(currentBackground);

        g2.fillRoundRect(
            0, 0,
            getWidth(), getHeight(),
            radius, radius
        );

        // Animated stroke
        g2.setColor(currentStroke);

        g2.setStroke(new BasicStroke(strokeWidth));

        g2.drawRoundRect(
            strokeWidth / 2,
            strokeWidth / 2,
            getWidth() - strokeWidth,
            getHeight() - strokeWidth,
            radius, radius
        );

        g2.dispose();
    }

    public void setRadius(int radius) {
        this.radius = radius;
        repaint();
    }

    public void setStrokeColor(Color color) {
        this.strokeColor = color;
        if (!hovered) currentStroke = color;
        repaint();
    }

    public void setHoverStrokeColor(Color color) {
        this.hoverStrokeColor = color;
        repaint();
    }

    public void setHoverBackgroundColor(Color color) {
        this.hoverBackgroundColor = color;
        repaint();
    }

    public void setStrokeWidth(int width) {
        this.strokeWidth = width;
        repaint();
    }
}