/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.techtrouble;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class RoundedButtonLogin extends JButton {

    private Color normalColor = new Color(0xF0BD4F);
    private Color hoverColor = new Color(0xFFDB8D);

    private Color currentColor = normalColor;
    private Color targetColor = normalColor;

    private int radius = 30;
    private int transitionStep = 0;

    private Timer transitionTimer;
    
public RoundedButtonLogin() {
    this("");
}

public RoundedButtonLogin(String text) {
    super(text);

    setFont(new Font("Gadugi", Font.BOLD, 18));
    setForeground(Color.BLACK);

    setFocusPainted(false);
    setBorderPainted(false);
    setContentAreaFilled(false);
    setOpaque(false);

    setBorder(new EmptyBorder(10, 20, 10, 20));
    setCursor(new Cursor(Cursor.HAND_CURSOR));

    transitionTimer = new Timer(15, e -> animateTransition());

    addMouseListener(new MouseAdapter() {

        @Override
        public void mouseEntered(MouseEvent e) {
            startTransition(hoverColor);
        }

        @Override
        public void mouseExited(MouseEvent e) {
            startTransition(normalColor);
        }
    });
}

    private void startTransition(Color color) {
        targetColor = color;
        transitionStep = 0;

        if (!transitionTimer.isRunning()) {
            transitionTimer.start();
        }
    }

    private void animateTransition() {
        transitionStep++;

        float progress = Math.min(transitionStep / 15f, 1f);

        currentColor = new Color(
            (int) (currentColor.getRed() +
            (targetColor.getRed() - currentColor.getRed()) * progress),

            (int) (currentColor.getGreen() +
            (targetColor.getGreen() - currentColor.getGreen()) * progress),

            (int) (currentColor.getBlue() +
            (targetColor.getBlue() - currentColor.getBlue()) * progress)
        );

        repaint();

        if (transitionStep >= 15) {
            currentColor = targetColor;
            transitionTimer.stop();
            repaint();
        }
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
            getWidth(), getHeight(),
            radius, radius
        ));

        g2.dispose();

        super.paintComponent(g);
    }

    @Override
    protected void paintBorder(Graphics g) {
        // No border
    }

    public void setRadius(int radius) {
        this.radius = radius;
        repaint();
    }

    public void setNormalColor(Color color) {
        this.normalColor = color;
        this.currentColor = color;
        this.targetColor = color;
        repaint();
    }

    public void setHoverColor(Color color) {
        this.hoverColor = color;
    }
}