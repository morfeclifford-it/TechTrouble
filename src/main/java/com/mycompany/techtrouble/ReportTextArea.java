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
import java.awt.Insets;
import javax.swing.JTextArea;
import javax.swing.BorderFactory;

public class ReportTextArea extends JTextArea {

    private int radius = 25;

    private final Color backgroundColor = new Color(0xC0D0EB);
    private final Color hintColor = new Color(0x95A2B9);

    private String hint = "Please provide the description of the problem";

    public ReportTextArea() {
        setOpaque(false);
        setLineWrap(true);
        setWrapStyleWord(true);

        setForeground(new Color(0x071836));
        setBackground(backgroundColor);

        setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Rounded background
        g2.setColor(backgroundColor);
        g2.fillRoundRect(
            0, 0,
            getWidth(),
            getHeight(),
            radius,
            radius
        );

        g2.dispose();

        super.paintComponent(g);

        // Placeholder text
        if (getText().isEmpty() && !isFocusOwner()) {

            Graphics2D gHint = (Graphics2D) g.create();

            gHint.setRenderingHint(
                RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON
            );

            gHint.setColor(hintColor);
            gHint.setFont(getFont());

            Insets insets = getInsets();

            gHint.drawString(
                hint,
                insets.left,
                insets.top + gHint.getFontMetrics().getAscent()
            );

            gHint.dispose();
        }
    }

    public void setHint(String hint) {
        this.hint = hint;
        repaint();
    }

    public void setRadius(int radius) {
        this.radius = radius;
        repaint();
    }
}
