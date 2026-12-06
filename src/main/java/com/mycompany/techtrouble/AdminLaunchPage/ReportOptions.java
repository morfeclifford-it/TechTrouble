/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.techtrouble.AdminLaunchPage;

/**
 *
 * @author Morfe
 */
import com.mycompany.techtrouble.LaboratoriesPages.*;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JPanel;

public class ReportOptions extends JPanel {

    private int radius = 15;

    private Color defaultColor = Color.decode("#134294");
    private Color hoverColor = Color.decode("#6E94D7");
    private Color activeColor = Color.decode("#071836");

    private Color currentColor = defaultColor;

    private boolean active = false;
    private boolean hovered = false;

    public ReportOptions() {

        setOpaque(false);
        setBackground(defaultColor);
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                hovered = true;
                updateColor();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hovered = false;
                updateColor();
            }
        });
    }

    public ReportOptions(int radius) {
        this();
        this.radius = radius;
    }

    // Set active or inactive state
    public void setActive(boolean active) {
        this.active = active;
        updateColor();
    }

    public boolean isActive() {
        return active;
    }

    // Update background color
    private void updateColor() {

        if (active) {
            currentColor = activeColor;
        } else if (hovered) {
            currentColor = hoverColor;
        } else {
            currentColor = defaultColor;
        }

        repaint();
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
        0,
        0,
        getWidth(),
        getHeight(),
        radius,
        radius
    ));

    g2.dispose();
}
}