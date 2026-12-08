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


public class PopUpTextFieldBG extends JPanel {

      private int radius = 40;
    private Color backgroundColor = Color.decode("#ACBCD8");

    public PopUpTextFieldBG() {
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setColor(backgroundColor);

        g2.fill(new RoundRectangle2D.Float(
            0, 0,
            getWidth(),
            getHeight(),
            radius,
            radius
        ));

        g2.dispose();
    }
}
