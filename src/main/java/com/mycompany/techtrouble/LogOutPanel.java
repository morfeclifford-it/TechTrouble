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
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import javax.swing.*;

public class LogOutPanel extends JPanel {

    private int radius = 30;

    private Color hoverColor = new Color(35, 63, 113); // #AD782A
    private float currentAlpha = 0f;
    private float targetAlpha = 0f;

    private Timer animationTimer;

    public LogOutPanel() {
        setOpaque(false);
        setBackground(new Color(0, 0, 0, 0));

        animationTimer = new Timer(15, e -> animate());

        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                targetAlpha = 0.5f;
                animationTimer.start();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                targetAlpha = 0f;
                animationTimer.start();
            }
        });
    }

    private void animate() {
        float speed = 0.04f;

        if (currentAlpha < targetAlpha) {
            currentAlpha = Math.min(currentAlpha + speed, targetAlpha);
        } else if (currentAlpha > targetAlpha) {
            currentAlpha = Math.max(currentAlpha - speed, targetAlpha);
        }

        repaint();

        if (currentAlpha == targetAlpha) {
            animationTimer.stop();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setColor(new Color(
            hoverColor.getRed(),
            hoverColor.getGreen(),
            hoverColor.getBlue(),
            (int) (currentAlpha * 255)
        ));

        g2.fill(new RoundRectangle2D.Double(
            0, 0,
            getWidth(), getHeight(),
            radius, radius
        ));

        g2.dispose();
    }

    public void setRadius(int radius) {
        this.radius = radius;
        repaint();
    }

    public void setHoverColor(Color color) {
        this.hoverColor = color;
        repaint();
    }
}
