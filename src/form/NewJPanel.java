/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package form;

import java.awt.Graphics;
import java.util.ArrayList;

public class NewJPanel extends javax.swing.JPanel {

    ArrayList<Form> former = new ArrayList();
    FileManager pavi = new FileManager();

    public NewJPanel() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        RadioRektangel = new javax.swing.JRadioButton();
        RadioTriangel = new javax.swing.JRadioButton();
        RadioCirkel = new javax.swing.JRadioButton();
        Starta = new javax.swing.JButton();
        Rensa = new javax.swing.JButton();
        Spara = new javax.swing.JButton();
        Hämta = new javax.swing.JButton();

        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                formMouseClicked(evt);
            }
        });

        buttonGroup1.add(RadioRektangel);
        RadioRektangel.setText("Rektangel");

        buttonGroup1.add(RadioTriangel);
        RadioTriangel.setText("Triangel");

        buttonGroup1.add(RadioCirkel);
        RadioCirkel.setSelected(true);
        RadioCirkel.setText("Cirkel");

        Starta.setText("Starta");

        Rensa.setText("Rensa");
        Rensa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RensaActionPerformed(evt);
            }
        });

        Spara.setText("Spara");
        Spara.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SparaActionPerformed(evt);
            }
        });

        Hämta.setText("Hämta");
        Hämta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                HämtaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(RadioRektangel)
                .addGap(18, 18, 18)
                .addComponent(RadioTriangel)
                .addGap(18, 18, 18)
                .addComponent(RadioCirkel)
                .addGap(18, 18, 18)
                .addComponent(Starta)
                .addGap(18, 18, 18)
                .addComponent(Rensa)
                .addGap(18, 18, 18)
                .addComponent(Spara)
                .addGap(18, 18, 18)
                .addComponent(Hämta)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(RadioRektangel)
                    .addComponent(RadioTriangel)
                    .addComponent(Starta)
                    .addComponent(Rensa)
                    .addComponent(RadioCirkel)
                    .addComponent(Spara)
                    .addComponent(Hämta))
                .addContainerGap(467, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void formMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMouseClicked
        int x = evt.getX();
        int y = evt.getY();
        int B = (int) (Math.random() * 200);
        int H = (int) (Math.random() * 200);

        if (RadioCirkel.isSelected()) {
            Form c = new Cirkel(x - (B / 2), y - (B / 2), B, true);
            former.add(c);
        } else if (RadioRektangel.isSelected()) {
            Form R = new Rektangel(x - (B / 2), y - (H / 2), B, H, true);
            former.add(R);
        } else if (RadioTriangel.isSelected()) {
            Form T = new Triangel(x - (B / 2), y + (H / 2), B, H, true);
            former.add(T);
        }
        repaint();


    }//GEN-LAST:event_formMouseClicked

    private void RensaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RensaActionPerformed
        // TODO add your handling code here:
        former.clear();
        repaint();
    }//GEN-LAST:event_RensaActionPerformed

    private void SparaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SparaActionPerformed
        pavi.saveToFile(former);
    }//GEN-LAST:event_SparaActionPerformed

    private void HämtaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HämtaActionPerformed
        former = pavi.readFromFile();
        repaint();
    }//GEN-LAST:event_HämtaActionPerformed
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int y = 0; y < former.size(); y++) {
            former.get(y).draw(g);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Hämta;
    private javax.swing.JRadioButton RadioCirkel;
    private javax.swing.JRadioButton RadioRektangel;
    private javax.swing.JRadioButton RadioTriangel;
    private javax.swing.JButton Rensa;
    private javax.swing.JButton Spara;
    private javax.swing.JButton Starta;
    private javax.swing.ButtonGroup buttonGroup1;
    // End of variables declaration//GEN-END:variables
}
