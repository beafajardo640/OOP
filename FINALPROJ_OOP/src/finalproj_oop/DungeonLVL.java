/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package finalproj_oop;

/**
 *
 * @author admin
 */
public class DungeonLVL extends javax.swing.JFrame {

  public DungeonLVL() {

        initComponents();

    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        dunTITLE = new javax.swing.JLabel();
        LVLtitle = new javax.swing.JLabel();
        LVLFIVE = new javax.swing.JButton();
        BACK = new javax.swing.JButton();
        lvlONE = new javax.swing.JButton();
        lvlThree = new javax.swing.JButton();
        lvlFOUR = new javax.swing.JButton();
        lvlSix = new javax.swing.JButton();
        lvlSeven = new javax.swing.JButton();
        lvlEighth = new javax.swing.JButton();
        lvlNine = new javax.swing.JButton();
        lvlTEN = new javax.swing.JButton();
        lvlTWO = new javax.swing.JButton();
        dungeonBG = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        dunTITLE.setFont(new java.awt.Font("Snap ITC", 1, 26)); // NOI18N
        dunTITLE.setForeground(new java.awt.Color(255, 192, 0));
        dunTITLE.setText("          DUNGEON");
        getContentPane().add(dunTITLE, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 40, 400, 70));

        LVLtitle.setFont(new java.awt.Font("Sitka Text", 1, 18)); // NOI18N
        LVLtitle.setForeground(new java.awt.Color(255, 192, 0));
        LVLtitle.setText("LEVELS");
        getContentPane().add(LVLtitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 100, -1, 30));

        LVLFIVE.setFont(new java.awt.Font("Snap ITC", 0, 18)); // NOI18N
        LVLFIVE.setForeground(new java.awt.Color(255, 192, 0));
        LVLFIVE.setText("Level 5");
        LVLFIVE.setContentAreaFilled(false);
        LVLFIVE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LVLFIVEActionPerformed(evt);
            }
        });
        getContentPane().add(LVLFIVE, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 180, 130, 30));

        BACK.setBackground(new java.awt.Color(158, 101, 21));
        BACK.setFont(new java.awt.Font("Snap ITC", 1, 24)); // NOI18N
        BACK.setForeground(new java.awt.Color(255, 192, 0));
        BACK.setText("<");
        BACK.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        BACK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BACKActionPerformed(evt);
            }
        });
        getContentPane().add(BACK, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 50, 40));

        lvlONE.setFont(new java.awt.Font("Snap ITC", 0, 18)); // NOI18N
        lvlONE.setForeground(new java.awt.Color(255, 192, 0));
        lvlONE.setText("Level 1");
        lvlONE.setContentAreaFilled(false);
        lvlONE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lvlONEActionPerformed(evt);
            }
        });
        getContentPane().add(lvlONE, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 177, -1, -1));

        lvlThree.setFont(new java.awt.Font("Snap ITC", 0, 18)); // NOI18N
        lvlThree.setForeground(new java.awt.Color(255, 192, 0));
        lvlThree.setText("Level 3");
        lvlThree.setContentAreaFilled(false);
        getContentPane().add(lvlThree, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 180, -1, 30));

        lvlFOUR.setFont(new java.awt.Font("Snap ITC", 0, 18)); // NOI18N
        lvlFOUR.setForeground(new java.awt.Color(255, 192, 0));
        lvlFOUR.setText("Level 4");
        lvlFOUR.setContentAreaFilled(false);
        getContentPane().add(lvlFOUR, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 180, -1, 30));

        lvlSix.setFont(new java.awt.Font("Snap ITC", 0, 18)); // NOI18N
        lvlSix.setForeground(new java.awt.Color(255, 192, 0));
        lvlSix.setText("Level 6");
        lvlSix.setContentAreaFilled(false);
        lvlSix.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lvlSixActionPerformed(evt);
            }
        });
        getContentPane().add(lvlSix, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 370, -1, 40));

        lvlSeven.setFont(new java.awt.Font("Snap ITC", 0, 18)); // NOI18N
        lvlSeven.setForeground(new java.awt.Color(255, 192, 0));
        lvlSeven.setText("Level 7");
        lvlSeven.setContentAreaFilled(false);
        getContentPane().add(lvlSeven, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 370, -1, 30));

        lvlEighth.setFont(new java.awt.Font("Snap ITC", 0, 18)); // NOI18N
        lvlEighth.setForeground(new java.awt.Color(255, 192, 0));
        lvlEighth.setText("Level 8");
        lvlEighth.setContentAreaFilled(false);
        getContentPane().add(lvlEighth, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 370, -1, -1));

        lvlNine.setFont(new java.awt.Font("Snap ITC", 0, 18)); // NOI18N
        lvlNine.setForeground(new java.awt.Color(255, 192, 0));
        lvlNine.setText("Level 9");
        lvlNine.setContentAreaFilled(false);
        getContentPane().add(lvlNine, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 370, -1, 40));

        lvlTEN.setFont(new java.awt.Font("Snap ITC", 0, 18)); // NOI18N
        lvlTEN.setForeground(new java.awt.Color(255, 192, 0));
        lvlTEN.setText("Level 10");
        lvlTEN.setContentAreaFilled(false);
        lvlTEN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lvlTENActionPerformed(evt);
            }
        });
        getContentPane().add(lvlTEN, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 373, -1, 30));

        lvlTWO.setFont(new java.awt.Font("Snap ITC", 0, 18)); // NOI18N
        lvlTWO.setForeground(new java.awt.Color(255, 192, 0));
        lvlTWO.setText("Level 2");
        lvlTWO.setContentAreaFilled(false);
        getContentPane().add(lvlTWO, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 180, -1, 30));

        dungeonBG.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/dungeon.png"))); // NOI18N
        getContentPane().add(dungeonBG, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void LVLFIVEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LVLFIVEActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LVLFIVEActionPerformed

    private void BACKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BACKActionPerformed
       story SPage = new story();
        SPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_BACKActionPerformed

    private void lvlTENActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lvlTENActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_lvlTENActionPerformed

    private void lvlONEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lvlONEActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_lvlONEActionPerformed

    private void lvlSixActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lvlSixActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_lvlSixActionPerformed

    

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
    
          java.awt.EventQueue.invokeLater(new Runnable() {

            public void run() {

                new DungeonLVL().setVisible(true);

            }

        });

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BACK;
    private javax.swing.JButton LVLFIVE;
    private javax.swing.JLabel LVLtitle;
    private javax.swing.JLabel dunTITLE;
    private javax.swing.JLabel dungeonBG;
    private javax.swing.JButton lvlEighth;
    private javax.swing.JButton lvlFOUR;
    private javax.swing.JButton lvlNine;
    private javax.swing.JButton lvlONE;
    private javax.swing.JButton lvlSeven;
    private javax.swing.JButton lvlSix;
    private javax.swing.JButton lvlTEN;
    private javax.swing.JButton lvlTWO;
    private javax.swing.JButton lvlThree;
    // End of variables declaration//GEN-END:variables
}
