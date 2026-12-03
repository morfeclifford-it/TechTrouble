/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.techtrouble;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class RoundedButtonAdmin extends JButton {

    private int radius = 30;

    private Color strokeColor = Color.decode("#05122A");
    private Color hoverColor = Color.decode("#F0BD4F");

    private Color normalTextColor = Color.WHITE;
    private Color hoverTextColor = Color.decode("#05122A");

    private Color currentFillColor = new Color(0, 0, 0, 0);
    private Color currentTextColor = normalTextColor;

    private int strokeWidth = 2;

    private float animationProgress = 0f;
    private boolean hovered = false;

    private Timer transitionTimer;

    public RoundedButtonAdmin() {

        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);

        setBackground(new Color(0, 0, 0, 0));
        setForeground(normalTextColor);

        setBorder(new EmptyBorder(10, 20, 10, 20));
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        transitionTimer = new Timer(15, e -> animateTransition());

        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent evt) {
                hovered = true;
                startTransition();
            }

            @Override
            public void mouseExited(MouseEvent evt) {
                hovered = false;
                startTransition();
            }
        });
    }

    private void startTransition() {
        animationProgress = 0f;

        if (!transitionTimer.isRunning()) {
            transitionTimer.start();
        }
    }

    private void animateTransition() {

        animationProgress += 0.08f;

        if (animationProgress > 1f) {
            animationProgress = 1f;
        }

        float progress = animationProgress;

        Color targetFill = hovered
                ? hoverColor
                : new Color(0, 0, 0, 0);

        Color targetText = hovered
                ? hoverTextColor
                : normalTextColor;

        currentFillColor = interpolateColor(
                currentFillColor,
                targetFill,
                progress
        );

        currentTextColor = interpolateColor(
                currentTextColor,
                targetText,
                progress
        );

        setForeground(currentTextColor);
        repaint();

        if (animationProgress >= 1f) {

            currentFillColor = targetFill;
            currentTextColor = targetText;

            setForeground(currentTextColor);

            transitionTimer.stop();
            repaint();
        }
    }

    private Color interpolateColor(Color start, Color end, float progress) {

        int red = (int) (start.getRed()
                + (end.getRed() - start.getRed()) * progress);

        int green = (int) (start.getGreen()
                + (end.getGreen() - start.getGreen()) * progress);

        int blue = (int) (start.getBlue()
                + (end.getBlue() - start.getBlue()) * progress);

        int alpha = (int) (start.getAlpha()
                + (end.getAlpha() - start.getAlpha()) * progress);

        return new Color(red, green, blue, alpha);
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Background fill inside the stroke
        if (currentFillColor.getAlpha() > 0) {

            g2.setColor(currentFillColor);

            g2.fillRoundRect(
                    strokeWidth + 1,
                    strokeWidth + 1,
                    getWidth() - (strokeWidth * 2) - 2,
                    getHeight() - (strokeWidth * 2) - 2,
                    radius,
                    radius
            );
        }

        // Stroke drawn on top of background
        g2.setColor(strokeColor);
        g2.setStroke(new BasicStroke(strokeWidth));

        g2.drawRoundRect(
                strokeWidth,
                strokeWidth,
                getWidth() - (strokeWidth * 2),
                getHeight() - (strokeWidth * 2),
                radius,
                radius
        );

        g2.dispose();

        super.paintComponent(g);
    }

    @Override
    protected void paintBorder(Graphics g) {
        // Custom rounded stroke is handled in paintComponent()
    }

    public void setRadius(int radius) {
        this.radius = radius;
        repaint();
    }

    public void setStrokeColor(Color color) {
        this.strokeColor = color;
        repaint();
    }

    public void setHoverColor(Color color) {
        this.hoverColor = color;
    }

    public void setNormalTextColor(Color color) {
        this.normalTextColor = color;

        if (!hovered) {
            currentTextColor = color;
            setForeground(color);
        }
    }

    public void setHoverTextColor(Color color) {
        this.hoverTextColor = color;

        if (hovered) {
            currentTextColor = color;
            setForeground(color);
        }
    }

    public void setStrokeWidth(int width) {
        this.strokeWidth = width;
        repaint();
    }
}