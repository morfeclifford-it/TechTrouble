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
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class ComputerInformationPanel extends JPanel {

    private int radius = 35;

    public ComputerInformationPanel() {
        setOpaque(false);
    }

    public ComputerInformationPanel(int radius) {
        this();
        this.radius = radius;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g.create();

        g2d.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        int width = getWidth();
        int height = getHeight();

        Color color1 = new Color(1, 6, 16);
        Color color2 = new Color(4, 18, 42);

        GradientPaint gradient = new GradientPaint(
            0, 0, color1,
            width, height, color2
        );

        g2d.setPaint(gradient);

        g2d.fillRoundRect(
            0, 0,
            width,
            height,
            radius,
            radius
        );

        g2d.dispose();
    }

    public void setRadius(int radius) {
        this.radius = radius;
        repaint();
    }

    public int getRadius() {
        return radius;
    }
}
