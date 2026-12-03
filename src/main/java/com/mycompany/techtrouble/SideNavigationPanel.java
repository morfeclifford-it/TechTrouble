/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.techtrouble;

import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;

/**
 *
 * @author Morfe
 */
public class SideNavigationPanel extends JPanel {
    
    public SideNavigationPanel() {
        setBackground(new Color(1, 6, 16)); 
 
        setOpaque(true); 
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        int width = getWidth();
        int height = getHeight();

        Color color1 = new Color(1, 6, 16);
        Color color2 = new Color(17, 35, 68);

        GradientPaint gd = new GradientPaint(0, 0, color1, width, height, color2);
        
        g2d.setPaint(gd);
        g2d.fillRect(0, 0, width, height);
    }
}

