/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.techtrouble.AdminLaunchPage;

import com.mycompany.techtrouble.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class SearchTextField extends JTextField {

    private int radius = 25;

    public SearchTextField() {
        setOpaque(false);
        setBorder(new EmptyBorder(5, 15, 5, 15));
        setBackground(Color.decode("#273552"));
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setColor(getBackground());

        g2.fill(new RoundRectangle2D.Float(
            0, 0,
            getWidth(),
            getHeight(),
            radius,
            radius
        ));

        g2.dispose();

        super.paintComponent(g);
    }
}

    
