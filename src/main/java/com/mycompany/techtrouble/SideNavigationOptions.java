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
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JPanel;
import javax.swing.Timer;

public class SideNavigationOptions extends JPanel {

    private final Color DEFAULT_COLOR = new Color(7, 37, 91);
    private final Color HOVER_COLOR = new Color(35, 63, 113);
    private final Color ACTIVE_COLOR = new Color(110, 148, 215);

    private boolean active = false;
    private boolean hovered = false;

    private int radius = 30;

    // Color animation
    private Color currentColor = DEFAULT_COLOR;
    private Color targetColor = DEFAULT_COLOR;

    private Timer animationTimer;

    public SideNavigationOptions() {

        setOpaque(false);
        setBackground(DEFAULT_COLOR);

        animationTimer = new Timer(15, e -> animateColor());
        animationTimer.setRepeats(true);

        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                hovered = true;
                updatePanelColor();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hovered = false;
                updatePanelColor();
            }
        });

        updatePanelColor();
    }

    public void setActive(boolean active) {
        this.active = active;
        updatePanelColor();
    }

    public boolean isActive() {
        return active;
    }

    private void updatePanelColor() {

        if (active) {
            targetColor = ACTIVE_COLOR;
        } else if (hovered) {
            targetColor = HOVER_COLOR;
        } else {
            targetColor = DEFAULT_COLOR;
        }

        animationTimer.start();
    }

    private void animateColor() {

        int speed = 10;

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

        g2.fillRoundRect(
            0,
            0,
            getWidth(),
            getHeight(),
            radius,
            radius
        );

        g2.dispose();
    }
}