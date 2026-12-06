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
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JPanel;


public class RecentReportTablePanel extends JPanel {

       private int radius = 30;

    private Color backgroundColor = Color.decode("#DAE6FA");
    private Color hoverColor = Color.decode("#C4D9FE");
    private Color clickedColor = Color.decode("#F0BD4F");

    private boolean hovered = false;
    private boolean clicked = false;

    public RecentReportTablePanel() {
        setOpaque(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                hovered = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hovered = false;
                repaint();
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                clicked = !clicked;
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Determine background color
        if (clicked) {
            g2.setColor(clickedColor);
        } else if (hovered) {
            g2.setColor(hoverColor);
        } else {
            g2.setColor(backgroundColor);
        }

        g2.fill(new RoundRectangle2D.Float(
            0, 0,
            getWidth(),
            getHeight(),
            radius,
            radius
        ));

        g2.dispose();
    }

    // Allow other components to set active state
    public void setClicked(boolean clicked) {
        this.clicked = clicked;
        repaint();
    }

    public boolean isClicked() {
        return clicked;
    }
}