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
import javax.swing.*;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.border.EmptyBorder;

public class DropDownStatus extends JComboBox<String> {

    private int radius = 15;

    private final Color backgroundColor = Color.decode("#134294");
    private final Color hoverColor = Color.decode("#F0BD4F");
    private final Color textColor = Color.WHITE;

    // Required no-argument constructor for NetBeans Palette
    public DropDownStatus() {
        this(new String[]{
            "Select Status",
            "Working",
            "Under Maintenance",
            "Broken"
        });
    }

    public DropDownStatus(String[] items) {
        super(items);

        setOpaque(false);
        setFocusable(false);
        setFont(new Font("Gadugi", Font.PLAIN, 14));
        setForeground(textColor);
        setBackground(backgroundColor);
        setBorder(null);
        setMaximumRowCount(5);

        setUI(new BasicComboBoxUI() {

            @Override
            protected void installDefaults() {
                super.installDefaults();
                comboBox.setBorder(null);
                comboBox.setOpaque(false);
            }

            @Override
            protected JButton createArrowButton() {

                JButton button = new JButton();

                java.net.URL imageURL =
                        getClass().getResource("/DropDownIcon.png");

                if (imageURL != null) {
                    ImageIcon icon = new ImageIcon(imageURL);

                    Image scaledImage = icon.getImage()
                            .getScaledInstance(
                                    16,
                                    16,
                                    Image.SCALE_SMOOTH
                            );

                    button.setIcon(new ImageIcon(scaledImage));

                } else {
                    button.setText("▼");
                    button.setForeground(Color.WHITE);
                }

                button.setBackground(backgroundColor);

                // Right-side padding for the icon
                button.setBorder(
                        new EmptyBorder(0, 0, 0, 10)
                );

                button.setBorderPainted(false);
                button.setFocusPainted(false);
                button.setContentAreaFilled(false);
                button.setOpaque(false);

                return button;
            }

            @Override
            public void paintCurrentValueBackground(
                    Graphics g,
                    Rectangle bounds,
                    boolean hasFocus) {
                // Prevent default selection background.
            }
        });

        // Dropdown item styling
        setRenderer(new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                    JList<?> list,
                    Object value,
                    int index,
                    boolean isSelected,
                    boolean cellHasFocus) {

                JLabel label = (JLabel) super
                        .getListCellRendererComponent(
                                list,
                                value,
                                index,
                                isSelected,
                                cellHasFocus
                        );

                label.setOpaque(true);
                label.setFont(new Font("Gadugi", Font.PLAIN, 14));

                label.setBorder(
                        new EmptyBorder(8, 12, 8, 12)
                );

                if (isSelected) {
                    label.setBackground(hoverColor);
                    label.setForeground(Color.BLACK);
                } else {
                    label.setBackground(backgroundColor);
                    label.setForeground(textColor);
                }

                return label;
            }
        });
    } // Correctly closes the constructor

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setColor(backgroundColor);

        g2.fillRoundRect(
                0,
                0,
                getWidth(),
                getHeight(),
                radius,
                radius
        );

        g2.dispose();

        super.paintComponent(g);
    }
}