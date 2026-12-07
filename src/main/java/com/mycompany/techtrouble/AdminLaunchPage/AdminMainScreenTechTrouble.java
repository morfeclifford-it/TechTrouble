/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.techtrouble.AdminLaunchPage;

/**
 *
 * @author Morfe
 */
import java.awt.CardLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import com.mycompany.techtrouble.AdminLaunchPage.AdminPageFragment.AdminHomeFragment;
import com.mycompany.techtrouble.AdminLaunchPage.AdminPageFragment.AdminComputerPageFragment;
import com.mycompany.techtrouble.AdminLaunchPage.AdminPageFragment.AdminRecentReportFragment;
import com.mycompany.techtrouble.AdminLaunchPage.AdminPageFragment.AdminUserManagementFragment;
import com.mycompany.techtrouble.AdminLaunchPage.AdminPageFragment.AdminMaintenanceHistoryFragment;

import com.mycompany.techtrouble.SideNavigationOptions;

import com.mycompany.techtrouble.AdminLaunchPage.AdminPageFragment.ComputerSelectionPage.AdminLab1;
import com.mycompany.techtrouble.AdminLaunchPage.AdminPageFragment.ComputerSelectionPage.AdminLab2;
import com.mycompany.techtrouble.AdminLaunchPage.AdminPageFragment.ComputerSelectionPage.AdminLab3;
import com.mycompany.techtrouble.AdminLaunchPage.AdminPageFragment.ComputerSelectionPage.AdminLab4;
import com.mycompany.techtrouble.AdminLaunchPage.AdminPageFragment.ComputerSelectionPage.AdminBMMALab;
import com.mycompany.techtrouble.AdminLaunchPage.AdminPageFragment.ComputerSelectionPage.AdminTESDALab;
import com.mycompany.techtrouble.LoginRegisterPage.LoginPage;
import javax.swing.JOptionPane;


public class AdminMainScreenTechTrouble extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(AdminMainScreenTechTrouble.class.getName());

    private CardLayout cardLayout;

    private String email;
    

    
    public AdminMainScreenTechTrouble(String email) {
        initComponents();
        
        this.email = email;
        label_displayemail.setText(email);
        
        initializeNavigation();
       
    }
    
    public AdminMainScreenTechTrouble() {
        this("");
    }
    
    private void logout() {

    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to log out?",
            "Confirm Logout",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
    );

    if (confirm == JOptionPane.YES_OPTION) {

        LoginPage login = new LoginPage();
        login.setVisible(true);
        this.dispose();
    }
}
    

    // ==========================================
    // SCALE ICONS
    // ==========================================
    
    // ==========================================
    // INITIALIZE PAGE NAVIGATION
    // ==========================================

   private void initializeNavigation() {

    cardLayout = new CardLayout();
    panel2.setLayout(cardLayout);

    // Computer Laboratories
    AdminComputerPageFragment computerPage =
            new AdminComputerPageFragment();

    computerPage.setOnLabClick(page -> showPage(page));

    // Main pages
    panel2.add(new AdminHomeFragment(), "HOME");
    panel2.add(computerPage, "LABORATORIES");
    panel2.add(new AdminRecentReportFragment(email), "REPORT");
    panel2.add(new AdminUserManagementFragment(email), "USER MANAGEMENT");
    panel2.add(new AdminMaintenanceHistoryFragment(), "MAINTENANCE HISTORY");

    // Laboratory pages
    panel2.add(new AdminLab1(), "ADMIN_LAB_1");
    panel2.add(new AdminLab2(), "ADMIN_LAB_2");
    panel2.add(new AdminLab3(), "ADMIN_LAB_3");
    panel2.add(new AdminLab4(), "ADMIN_LAB_4");
    panel2.add(new AdminBMMALab(), "ADMIN_BMMA_LAB");
    panel2.add(new AdminTESDALab(), "ADMIN_TESDA_LAB");

    // Sidebar navigation
    addNavigationClick(sideNavigationOptions1, jLabel1, "HOME");
    addNavigationClick(sideNavigationOptions5, jLabel5, "LABORATORIES");
    addNavigationClick(sideNavigationOptions4, jLabel4, "REPORT");
    addNavigationClick(sideNavigationOptions7, jLabel14, "USER MANAGEMENT");
    addNavigationClick(sideNavigationOptions6, jLabel11, "MAINTENANCE HISTORY");

    // Default page
    showPage("HOME");
    setActivePanel(sideNavigationOptions1);
}
    // ==========================================
    // NAVIGATION CLICK LISTENERS
    // ==========================================

    private void addNavigationClick(
            SideNavigationOptions panel,
            javax.swing.JLabel label,
            String pageName) {

        MouseAdapter listener = new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent evt) {

                showPage(pageName);

                // Update selected navigation panel
                setActivePanel(panel);
            }
        };

        panel.addMouseListener(listener);
        label.addMouseListener(listener);
    }

    // ==========================================
    // ACTIVE SIDEBAR PANEL
    // ==========================================

    private void setActivePanel(SideNavigationOptions activePanel) {

    // Reset all navigation panels
    sideNavigationOptions1.setActive(false);
    sideNavigationOptions4.setActive(false);
    sideNavigationOptions5.setActive(false);
    sideNavigationOptions6.setActive(false);
    sideNavigationOptions7.setActive(false);

    // Highlight the selected panel
    activePanel.setActive(true);

    // Refresh sidebar
    sideNavigationPanel2.revalidate();
    sideNavigationPanel2.repaint();
}

    // ==========================================
    // DISPLAY SELECTED FRAGMENT
    // ==========================================


    public void showPage(String pageName) {

        cardLayout.show(panel2, pageName);

        panel2.revalidate();
        panel2.repaint();
    }


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        sideNavigationPanel2 = new com.mycompany.techtrouble.SideNavigationPanel();
        bottomRoundedPanel1 = new com.mycompany.techtrouble.BottomRoundedPanel();
        label_displayemail = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        sideNavigationOptions1 = new com.mycompany.techtrouble.SideNavigationOptions();
        jLabel1 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        sideNavigationOptions4 = new com.mycompany.techtrouble.SideNavigationOptions();
        jLabel4 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        sideNavigationOptions5 = new com.mycompany.techtrouble.SideNavigationOptions();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        sideNavigationOptions6 = new com.mycompany.techtrouble.SideNavigationOptions();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        sideNavigationOptions7 = new com.mycompany.techtrouble.SideNavigationOptions();
        jLabel14 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        logOutPanel3 = new com.mycompany.techtrouble.LogOutPanel();
        btn_logout = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        panel2 = new java.awt.Panel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        sideNavigationPanel2.setPreferredSize(new java.awt.Dimension(379, 605));

        label_displayemail.setBackground(new java.awt.Color(224, 236, 255));
        label_displayemail.setFont(new java.awt.Font("Yu Gothic UI", 0, 14)); // NOI18N
        label_displayemail.setForeground(new java.awt.Color(224, 236, 255));
        label_displayemail.setText("user@dasmarinas.sti.edu.ph");

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Profile.png"))); // NOI18N

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/TechTroubleLogo.png"))); // NOI18N

        javax.swing.GroupLayout bottomRoundedPanel1Layout = new javax.swing.GroupLayout(bottomRoundedPanel1);
        bottomRoundedPanel1.setLayout(bottomRoundedPanel1Layout);
        bottomRoundedPanel1Layout.setHorizontalGroup(
            bottomRoundedPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bottomRoundedPanel1Layout.createSequentialGroup()
                .addGroup(bottomRoundedPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(bottomRoundedPanel1Layout.createSequentialGroup()
                        .addGap(61, 61, 61)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(label_displayemail))
                    .addGroup(bottomRoundedPanel1Layout.createSequentialGroup()
                        .addGap(93, 93, 93)
                        .addComponent(jLabel7)))
                .addContainerGap(59, Short.MAX_VALUE))
        );
        bottomRoundedPanel1Layout.setVerticalGroup(
            bottomRoundedPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bottomRoundedPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addGroup(bottomRoundedPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, bottomRoundedPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(14, 14, 14))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, bottomRoundedPanel1Layout.createSequentialGroup()
                        .addComponent(label_displayemail)
                        .addGap(31, 31, 31))))
        );

        jLabel1.setBackground(new java.awt.Color(224, 236, 255));
        jLabel1.setFont(new java.awt.Font("Yu Gothic UI", 0, 16)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(224, 236, 255));
        jLabel1.setText("Home");

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Home.png"))); // NOI18N

        javax.swing.GroupLayout sideNavigationOptions1Layout = new javax.swing.GroupLayout(sideNavigationOptions1);
        sideNavigationOptions1.setLayout(sideNavigationOptions1Layout);
        sideNavigationOptions1Layout.setHorizontalGroup(
            sideNavigationOptions1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sideNavigationOptions1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        sideNavigationOptions1Layout.setVerticalGroup(
            sideNavigationOptions1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sideNavigationOptions1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1)
                .addContainerGap(17, Short.MAX_VALUE))
            .addGroup(sideNavigationOptions1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jLabel4.setBackground(new java.awt.Color(224, 236, 255));
        jLabel4.setFont(new java.awt.Font("Yu Gothic UI", 0, 16)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(224, 236, 255));
        jLabel4.setText("Manage Report");

        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ManageReportIcon.png"))); // NOI18N

        javax.swing.GroupLayout sideNavigationOptions4Layout = new javax.swing.GroupLayout(sideNavigationOptions4);
        sideNavigationOptions4.setLayout(sideNavigationOptions4Layout);
        sideNavigationOptions4Layout.setHorizontalGroup(
            sideNavigationOptions4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sideNavigationOptions4Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel16)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        sideNavigationOptions4Layout.setVerticalGroup(
            sideNavigationOptions4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sideNavigationOptions4Layout.createSequentialGroup()
                .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(sideNavigationOptions4Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel16)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        jLabel5.setBackground(new java.awt.Color(224, 236, 255));
        jLabel5.setFont(new java.awt.Font("Yu Gothic UI", 0, 16)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(224, 236, 255));
        jLabel5.setText("Computer Laboratories");

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ComputerPage.png"))); // NOI18N

        javax.swing.GroupLayout sideNavigationOptions5Layout = new javax.swing.GroupLayout(sideNavigationOptions5);
        sideNavigationOptions5.setLayout(sideNavigationOptions5Layout);
        sideNavigationOptions5Layout.setHorizontalGroup(
            sideNavigationOptions5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sideNavigationOptions5Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addContainerGap(125, Short.MAX_VALUE))
        );
        sideNavigationOptions5Layout.setVerticalGroup(
            sideNavigationOptions5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, sideNavigationOptions5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12))
            .addGroup(sideNavigationOptions5Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel5)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        jLabel11.setBackground(new java.awt.Color(224, 236, 255));
        jLabel11.setFont(new java.awt.Font("Yu Gothic UI", 0, 16)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(224, 236, 255));
        jLabel11.setText("Maintenance History");

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/HistoryIcon.png"))); // NOI18N

        javax.swing.GroupLayout sideNavigationOptions6Layout = new javax.swing.GroupLayout(sideNavigationOptions6);
        sideNavigationOptions6.setLayout(sideNavigationOptions6Layout);
        sideNavigationOptions6Layout.setHorizontalGroup(
            sideNavigationOptions6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sideNavigationOptions6Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel11)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        sideNavigationOptions6Layout.setVerticalGroup(
            sideNavigationOptions6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sideNavigationOptions6Layout.createSequentialGroup()
                .addGroup(sideNavigationOptions6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, 49, Short.MAX_VALUE)
                    .addGroup(sideNavigationOptions6Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );

        jLabel14.setBackground(new java.awt.Color(224, 236, 255));
        jLabel14.setFont(new java.awt.Font("Yu Gothic UI", 0, 16)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(224, 236, 255));
        jLabel14.setText("User Management");

        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/UserManagementIcon.png"))); // NOI18N

        javax.swing.GroupLayout sideNavigationOptions7Layout = new javax.swing.GroupLayout(sideNavigationOptions7);
        sideNavigationOptions7.setLayout(sideNavigationOptions7Layout);
        sideNavigationOptions7Layout.setHorizontalGroup(
            sideNavigationOptions7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sideNavigationOptions7Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel14)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        sideNavigationOptions7Layout.setVerticalGroup(
            sideNavigationOptions7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sideNavigationOptions7Layout.createSequentialGroup()
                .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, 49, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(sideNavigationOptions7Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel17)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btn_logout.setBackground(new java.awt.Color(224, 236, 255));
        btn_logout.setFont(new java.awt.Font("Yu Gothic UI", 0, 16)); // NOI18N
        btn_logout.setForeground(new java.awt.Color(127, 134, 145));
        btn_logout.setText("Logout");
        btn_logout.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_logoutMouseClicked(evt);
            }
        });

        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/logout .png"))); // NOI18N

        javax.swing.GroupLayout logOutPanel3Layout = new javax.swing.GroupLayout(logOutPanel3);
        logOutPanel3.setLayout(logOutPanel3Layout);
        logOutPanel3Layout.setHorizontalGroup(
            logOutPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(logOutPanel3Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel18)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_logout)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        logOutPanel3Layout.setVerticalGroup(
            logOutPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, logOutPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(logOutPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btn_logout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(logOutPanel3Layout.createSequentialGroup()
                        .addGap(0, 2, Short.MAX_VALUE)
                        .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );

        javax.swing.GroupLayout sideNavigationPanel2Layout = new javax.swing.GroupLayout(sideNavigationPanel2);
        sideNavigationPanel2.setLayout(sideNavigationPanel2Layout);
        sideNavigationPanel2Layout.setHorizontalGroup(
            sideNavigationPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sideNavigationPanel2Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(sideNavigationPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(sideNavigationOptions5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(bottomRoundedPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(sideNavigationOptions6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(logOutPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(sideNavigationOptions4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(sideNavigationOptions7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(sideNavigationOptions1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        sideNavigationPanel2Layout.setVerticalGroup(
            sideNavigationPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sideNavigationPanel2Layout.createSequentialGroup()
                .addComponent(bottomRoundedPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(sideNavigationOptions1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(sideNavigationOptions5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(sideNavigationOptions4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(sideNavigationOptions7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(sideNavigationOptions6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 201, Short.MAX_VALUE)
                .addComponent(logOutPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31))
        );

        panel2.setBackground(new java.awt.Color(224, 236, 255));

        javax.swing.GroupLayout panel2Layout = new javax.swing.GroupLayout(panel2);
        panel2.setLayout(panel2Layout);
        panel2Layout.setHorizontalGroup(
            panel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 881, Short.MAX_VALUE)
        );
        panel2Layout.setVerticalGroup(
            panel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(sideNavigationPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(panel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(0, 0, 0))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(sideNavigationPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 800, Short.MAX_VALUE)
            .addComponent(panel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_logoutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_logoutMouseClicked
        // TODO add your handling code here:
        logout();
    }//GEN-LAST:event_btn_logoutMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new AdminMainScreenTechTrouble().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.mycompany.techtrouble.BottomRoundedPanel bottomRoundedPanel1;
    private javax.swing.JLabel btn_logout;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel label_displayemail;
    private com.mycompany.techtrouble.LogOutPanel logOutPanel3;
    private java.awt.Panel panel2;
    private com.mycompany.techtrouble.SideNavigationOptions sideNavigationOptions1;
    private com.mycompany.techtrouble.SideNavigationOptions sideNavigationOptions4;
    private com.mycompany.techtrouble.SideNavigationOptions sideNavigationOptions5;
    private com.mycompany.techtrouble.SideNavigationOptions sideNavigationOptions6;
    private com.mycompany.techtrouble.SideNavigationOptions sideNavigationOptions7;
    private com.mycompany.techtrouble.SideNavigationPanel sideNavigationPanel2;
    // End of variables declaration//GEN-END:variables
}
