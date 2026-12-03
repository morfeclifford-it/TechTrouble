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
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.*;

public class ReportProblemButton extends JPanel {

    private int radius = 25;

    private Color defaultColor = Color.decode("#134294");
    private Color hoverColor = Color.decode("#0C1E3D");

    private Color currentColor = defaultColor;
    private Color targetColor = defaultColor;

    private Timer animationTimer;

    public ReportProblemButton() {

        setOpaque(false);
        setBackground(defaultColor);
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        animationTimer = new Timer(15, e -> animateColor());

        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                targetColor = hoverColor;
                animationTimer.start();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                targetColor = defaultColor;
                animationTimer.start();
            }
        });
    }

    public ReportProblemButton(int radius) {
        this();
        this.radius = radius;
    }

    private void animateColor() {

        int speed = 8;

        int r = moveTowards(currentColor.getRed(), targetColor.getRed(), speed);
        int g = moveTowards(currentColor.getGreen(), targetColor.getGreen(), speed);
        int b = moveTowards(currentColor.getBlue(), targetColor.getBlue(), speed);

        currentColor = new Color(r, g, b);

        repaint();

        if (currentColor.equals(targetColor)) {
            animationTimer.stop();
        }
    }

    private int moveTowards(int current, int target, int speed) {

        if (current < target) {
            return Math.min(current + speed, target);
        } else if (current > target) {
            return Math.max(current - speed, target);
        }

        return current;
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setColor(currentColor);

        g2.fill(new RoundRectangle2D.Double(
            0, 0,
            getWidth(),
            getHeight(),
            radius,
            radius
        ));

        g2.dispose();
    }
}