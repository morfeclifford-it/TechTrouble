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
import java.awt.geom.Path2D;
import javax.swing.*;

public class RecentReportTableDescriptionPanel extends JPanel {

    private int topRadius = 20;
    private int bottomRadius = 10;

    public RecentReportTableDescriptionPanel() {
        setOpaque(false);
        setBackground(Color.decode("#6E94D7"));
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

        Path2D path = new Path2D.Float();

        // Top-left
        path.moveTo(0, topRadius);
        path.quadTo(0, 0, topRadius, 0);

        // Top-right
        path.lineTo(width - topRadius, 0);
        path.quadTo(width, 0, width, topRadius);

        // Bottom-right
        path.lineTo(width, height - bottomRadius);
        path.quadTo(width, height, width - bottomRadius, height);

        // Bottom-left
        path.lineTo(bottomRadius, height);
        path.quadTo(0, height, 0, height - bottomRadius);

        path.closePath();

        g2.setColor(getBackground());
        g2.fill(path);

        g2.dispose();
    }
}
