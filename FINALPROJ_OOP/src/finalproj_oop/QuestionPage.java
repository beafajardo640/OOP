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
public class QuestionPage extends javax.swing.JFrame {
  
    public QuestionPage() { initComponents(); }
        @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        questionBORDER = new javax.swing.JLabel();
        questTITLE = new javax.swing.JLabel();
        choiceA = new javax.swing.JButton();
        choiceB = new javax.swing.JButton();
        choiceC = new javax.swing.JButton();
        choiceD = new javax.swing.JButton();
        Qbg = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        questionBORDER.setFont(new java.awt.Font("Georgia", 0, 18)); // NOI18N
        questionBORDER.setForeground(new java.awt.Color(255, 255, 255));
        questionBORDER.setText("   ");
        questionBORDER.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(158, 101, 21)));
        getContentPane().add(questionBORDER, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 180, 590, 50));

        questTITLE.setFont(new java.awt.Font("Snap ITC", 1, 24)); // NOI18N
        questTITLE.setForeground(new java.awt.Color(255, 192, 0));
        questTITLE.setText("          QUESTION");
        getContentPane().add(questTITLE, new org.netbeans.lib.awtextra.AbsoluteConstraints(311, 60, 380, 70));

        choiceA.setBackground(new java.awt.Color(93, 58, 33));
        choiceA.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        choiceA.setForeground(new java.awt.Color(255, 192, 0));
        choiceA.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        choiceA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                choiceAActionPerformed(evt);
            }
        });
        getContentPane().add(choiceA, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 280, 570, 40));

        choiceB.setBackground(new java.awt.Color(93, 58, 33));
        choiceB.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        choiceB.setForeground(new java.awt.Color(255, 192, 0));
        choiceB.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        choiceB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                choiceBActionPerformed(evt);
            }
        });
        getContentPane().add(choiceB, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 340, 570, 40));

        choiceC.setBackground(new java.awt.Color(93, 58, 33));
        choiceC.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        choiceC.setForeground(new java.awt.Color(255, 192, 0));
        choiceC.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        choiceC.setBorderPainted(false);
        choiceC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                choiceCActionPerformed(evt);
            }
        });
        getContentPane().add(choiceC, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 400, 570, 40));

        choiceD.setBackground(new java.awt.Color(93, 58, 33));
        choiceD.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        choiceD.setForeground(new java.awt.Color(255, 192, 0));
        choiceD.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        choiceD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                choiceDActionPerformed(evt);
            }
        });
        getContentPane().add(choiceD, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 460, 570, 40));

        Qbg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/quest.png"))); // NOI18N
        getContentPane().add(Qbg, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 980, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void choiceAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_choiceAActionPerformed
        // TODO add your handling code here:

    }//GEN-LAST:event_choiceAActionPerformed

    private void choiceCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_choiceCActionPerformed
        // TODO add your handling code here:

    }//GEN-LAST:event_choiceCActionPerformed

    private void choiceDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_choiceDActionPerformed
        // TODO add your handling code here:

    }//GEN-LAST:event_choiceDActionPerformed

    private void choiceBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_choiceBActionPerformed
        // TODO add your handling code here:

    }//GEN-LAST:event_choiceBActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
       try {
        for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
                javax.swing.UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }
    } catch (Exception ex) {
        java.util.logging.Logger.getLogger(QuestionPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    }

    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            DungeonLVL dungeon = new DungeonLVL();
        new QuestionPage().setVisible(true);        }
    });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Qbg;
    private javax.swing.JButton choiceA;
    private javax.swing.JButton choiceB;
    private javax.swing.JButton choiceC;
    private javax.swing.JButton choiceD;
    private javax.swing.JLabel questTITLE;
    private javax.swing.JLabel questionBORDER;
    // End of variables declaration//GEN-END:variables
}
