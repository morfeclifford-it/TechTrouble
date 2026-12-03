/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.techtrouble;

/**
 *
 * @author Morfe
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class SendReportBTN extends JButton {

    private Color defaultColor = new Color(0x134294);
    private Color hoverColor = new Color(0x0C1E3D);
    private int radius = 20;

    public SendReportBTN() {
        setupButton();
    }

    public SendReportBTN(String text) {
        super(text);
        setupButton();
    }

    private void setupButton() {
        setFont(new Font("Gadugi", Font.BOLD, 14));
        setForeground(Color.WHITE);

        setBackground(defaultColor);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);

        setCursor(new Cursor(Cursor.HAND_CURSOR));

        setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                setBackground(hoverColor);
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(defaultColor);
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setColor(getBackground());

        g2.fillRoundRect(
            0, 0,
            getWidth(),
            getHeight(),
            radius,
            radius
        );

        g2.dispose();

        super.paintComponent(g);
    }

    public void setRadius(int radius) {
        this.radius = radius;
        repaint();
    }

    public void setDefaultColor(Color color) {
        this.defaultColor = color;
        setBackground(color);
        repaint();
    }

    public void setHoverColor(Color color) {
        this.hoverColor = color;
    }
}
