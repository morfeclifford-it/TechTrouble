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

public class CustomCheckBox extends JCheckBox {

    public CustomCheckBox() {
        setOpaque(false);
        setForeground(Color.WHITE);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);

        setIcon(new CheckBoxIcon());
        setSelectedIcon(new CheckBoxIcon());
    }

    private class CheckBoxIcon implements Icon {

        @Override
        public int getIconWidth() {
            return 18;
        }

        @Override
        public int getIconHeight() {
            return 18;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            // White outline
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRoundRect(x + 1, y + 1, 15, 15, 3, 3);

            // White checkmark
            if (((JCheckBox) c).isSelected()) {
                g2.setStroke(new BasicStroke(2f));
                g2.drawLine(x + 4, y + 9, x + 7, y + 12);
                g2.drawLine(x + 7, y + 12, x + 13, y + 5);
            }

            g2.dispose();
        }
    }
}