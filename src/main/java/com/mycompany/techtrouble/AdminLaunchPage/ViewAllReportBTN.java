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
import java.awt.geom.Path2D;
import javax.swing.*;

public class ViewAllReportBTN extends JButton {

    private Color normalColor = new Color(0, 0, 0, 0);
    private Color hoverColor = Color.decode("#051228");

    private Color currentColor = normalColor;
    private Color targetColor = normalColor;

    private int radius = 20;
    private float transition = 0f;

    private Timer timer;

    public ViewAllReportBTN() {

        setOpaque(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        setForeground(Color.WHITE);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                targetColor = hoverColor;
                startTransition();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                targetColor = normalColor;
                startTransition();
            }
        });
    }

    private void startTransition() {

        if (timer != null && timer.isRunning()) {
            timer.stop();
        }

        Color startColor = currentColor;
        Color endColor = targetColor;

        transition = 0f;

        timer = new Timer(15, e -> {

            transition += 0.08f;

            if (transition >= 1f) {
                transition = 1f;
                timer.stop();
            }

            currentColor = new Color(
                (int) (startColor.getRed() +
                (endColor.getRed() - startColor.getRed()) * transition),

                (int) (startColor.getGreen() +
                (endColor.getGreen() - startColor.getGreen()) * transition),

                (int) (startColor.getBlue() +
                (endColor.getBlue() - startColor.getBlue()) * transition),

                (int) (startColor.getAlpha() +
                (endColor.getAlpha() - startColor.getAlpha()) * transition)
            );

            repaint();
        });

        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        int w = getWidth();
        int h = getHeight();

        Path2D shape = new Path2D.Float();

        shape.moveTo(0, 0);
        shape.lineTo(w, 0);
        shape.lineTo(w, h - radius);
        shape.quadTo(w, h, w - radius, h);
        shape.lineTo(radius, h);
        shape.quadTo(0, h, 0, h - radius);
        shape.closePath();

        g2.setColor(currentColor);
        g2.fill(shape);

        g2.dispose();

        super.paintComponent(g);
    }
}
