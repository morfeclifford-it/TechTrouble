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
import java.awt.geom.RoundRectangle2D;
import javax.swing.*;

public class MainBackgroundPanels extends JPanel {

    private int radius = 30;
    private int shadowSpread = 15;
    private float strokeWidth = 3f;

    private Color backgroundColor = Color.decode("#E0ECFF");
    private Color strokeColor = Color.decode("#B7C8E4");

    public MainBackgroundPanels() {
        setOpaque(false);

        setBorder(BorderFactory.createEmptyBorder(
            shadowSpread,
            shadowSpread,
            shadowSpread,
            shadowSpread
        ));
    }

    public MainBackgroundPanels(int radius) {
        this();
        this.radius = radius;
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        int width = getWidth();
        int height = getHeight();

        int panelWidth = width - shadowSpread * 2;
        int panelHeight = height - shadowSpread * 2;

        // Wide, soft ambient shadow
        for (int i = shadowSpread; i >= 1; i--) {

            float progress = (float) i / shadowSpread;

            // Reduced shadow opacity
            int alpha = (int) (1 + (1 - progress) * 3);

            g2.setColor(new Color(5, 18, 42, alpha));

            int expand = i;

            g2.fill(new RoundRectangle2D.Double(
                shadowSpread - expand,
                shadowSpread - expand + 3,
                panelWidth + expand * 2,
                panelHeight + expand * 2,
                radius + expand * 2,
                radius + expand * 2
            ));
        }

        // Main panel background
        RoundRectangle2D panel = new RoundRectangle2D.Double(
            shadowSpread,
            shadowSpread,
            panelWidth,
            panelHeight,
            radius,
            radius
        );

        g2.setColor(backgroundColor);
        g2.fill(panel);

        // Panel stroke
        g2.setColor(strokeColor);
        g2.setStroke(new BasicStroke(strokeWidth));

        g2.draw(new RoundRectangle2D.Double(
            shadowSpread + strokeWidth / 2,
            shadowSpread + strokeWidth / 2,
            panelWidth - strokeWidth,
            panelHeight - strokeWidth,
            radius,
            radius
        ));

        g2.dispose();
    }
}
