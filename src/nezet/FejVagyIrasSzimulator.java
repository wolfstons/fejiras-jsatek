package nezet;

import java.util.Random;
import javax.swing.JCheckBox;
import javax.swing.JSpinner;

public class FejVagyIrasSzimulator extends javax.swing.JFrame {

    private static Random rnd = new Random();
    
    public FejVagyIrasSzimulator() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        tpnlJatek = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        pnlMegjelenit = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txaMegjelenit = new javax.swing.JTextArea();
        pnlBeallitas = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        numDobasokSzama = new javax.swing.JSpinner();
        chbHozzafuz = new javax.swing.JCheckBox();
        rdbSzokoz = new javax.swing.JRadioButton();
        rdbVesszo = new javax.swing.JRadioButton();
        btnIndit = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        RbbFej = new javax.swing.JRadioButton();
        RbbÍras = new javax.swing.JRadioButton();
        LblJatsz = new javax.swing.JLabel();
        LblGepvalasz = new javax.swing.JLabel();
        LblEredmeny = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        TxtEredmeny = new javax.swing.JTextArea();
        jScrollPane3 = new javax.swing.JScrollPane();
        TxtGepvalasza = new javax.swing.JTextArea();
        BtnStart = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Fej vagy Írás?");
        setResizable(false);
        setType(java.awt.Window.Type.UTILITY);

        pnlMegjelenit.setBorder(javax.swing.BorderFactory.createTitledBorder("Megjelenítés"));

        txaMegjelenit.setColumns(10);
        txaMegjelenit.setFont(new java.awt.Font("Consolas", 0, 14)); // NOI18N
        txaMegjelenit.setRows(5);
        jScrollPane1.setViewportView(txaMegjelenit);

        javax.swing.GroupLayout pnlMegjelenitLayout = new javax.swing.GroupLayout(pnlMegjelenit);
        pnlMegjelenit.setLayout(pnlMegjelenitLayout);
        pnlMegjelenitLayout.setHorizontalGroup(
            pnlMegjelenitLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMegjelenitLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 155, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnlMegjelenitLayout.setVerticalGroup(
            pnlMegjelenitLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMegjelenitLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(8, Short.MAX_VALUE))
        );

        pnlBeallitas.setBorder(javax.swing.BorderFactory.createTitledBorder("Beállítások"));

        jLabel1.setText("Dobások száma:");

        numDobasokSzama.setModel(new javax.swing.SpinnerNumberModel(1, 1, null, 1));

        chbHozzafuz.setSelected(true);
        chbHozzafuz.setText("Újat hozzáfűzi");

        buttonGroup1.add(rdbSzokoz);
        rdbSzokoz.setSelected(true);
        rdbSzokoz.setText("Szóközzel választ");

        buttonGroup1.add(rdbVesszo);
        rdbVesszo.setText("Vesszővel választ");

        javax.swing.GroupLayout pnlBeallitasLayout = new javax.swing.GroupLayout(pnlBeallitas);
        pnlBeallitas.setLayout(pnlBeallitasLayout);
        pnlBeallitasLayout.setHorizontalGroup(
            pnlBeallitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBeallitasLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlBeallitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlBeallitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(chbHozzafuz, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnlBeallitasLayout.createSequentialGroup()
                            .addComponent(jLabel1)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(numDobasokSzama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(rdbSzokoz)
                    .addComponent(rdbVesszo))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlBeallitasLayout.setVerticalGroup(
            pnlBeallitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBeallitasLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlBeallitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(numDobasokSzama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(chbHozzafuz)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rdbSzokoz)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rdbVesszo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btnIndit.setText("Indít");
        btnIndit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInditActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlBeallitas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlMegjelenit, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnIndit, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlBeallitas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pnlMegjelenit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnIndit)
                .addContainerGap())
        );

        tpnlJatek.addTab("Dobás", jPanel1);

        buttonGroup2.add(RbbFej);
        RbbFej.setSelected(true);
        RbbFej.setText("Fej");

        buttonGroup2.add(RbbÍras);
        RbbÍras.setText("Írás");

        LblJatsz.setText("Játsz a gép ellen!");

        LblGepvalasz.setText("Gép választása!");

        LblEredmeny.setText("Eredmény!");

        jScrollPane2.setHorizontalScrollBar(null);

        TxtEredmeny.setEditable(false);
        TxtEredmeny.setColumns(20);
        TxtEredmeny.setRows(3);
        TxtEredmeny.setAutoscrolls(false);
        jScrollPane2.setViewportView(TxtEredmeny);

        jScrollPane3.setHorizontalScrollBar(null);

        TxtGepvalasza.setEditable(false);
        TxtGepvalasza.setColumns(20);
        TxtGepvalasza.setRows(3);
        TxtGepvalasza.setAutoscrolls(false);
        jScrollPane3.setViewportView(TxtGepvalasza);

        BtnStart.setText("start");
        BtnStart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnStartActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addComponent(LblEredmeny)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(42, 42, 42)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(LblJatsz)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(RbbFej)
                                        .addGap(18, 18, 18)
                                        .addComponent(RbbÍras))))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(52, 52, 52)
                                .addComponent(LblGepvalasz)))
                        .addGap(0, 44, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(BtnStart)))))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(LblJatsz)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(RbbFej)
                    .addComponent(RbbÍras))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(LblGepvalasz)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(LblEredmeny)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(BtnStart)
                .addContainerGap(7, Short.MAX_VALUE))
        );

        RbbÍras.getAccessibleContext().setAccessibleDescription("");

        tpnlJatek.addTab("Játék", jPanel2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tpnlJatek, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tpnlJatek, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnInditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInditActionPerformed
        String erme = "F" ;
        int ism = 1;
        int dobasokSzama = (int)numDobasokSzama.getValue();
        if(!chbHozzafuz.isSelected()){
            txaMegjelenit.setText("");
        }
        while(ism <= dobasokSzama){
            /* dobás */
            boolean dobas = rnd.nextBoolean();
            /* ellenőrzés */
            if(dobas){
                erme = "I";
            }
            /* korábbi és aktuális kimenet */
            String korabbi = txaMegjelenit.getText() + "\n";
            txaMegjelenit.setText(korabbi + dobas + ": " + erme);
            TxtGepvalasza.setText(erme);

            /* ciklus kilépő feltételének beállítása */
            ism = ism + 1;
        }

    }//GEN-LAST:event_btnInditActionPerformed

    private void BtnStartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnStartActionPerformed
        boolean dobas =rnd.nextBoolean();
        boolean fejVálasztás = RbbFej.isSelected();
        if (dobas){
        TxtGepvalasza.setText("Írás");
        }else{
            TxtGepvalasza.setText("Fej");
        }
        if(fejVálasztás == dobas){
            TxtEredmeny.setText("Sajnálom, Vesztettél");
        }
        else{
        TxtEredmeny.setText("Gratulálok! Nyertél");
        }
        
    }//GEN-LAST:event_BtnStartActionPerformed

      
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FejVagyIrasSzimulator.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FejVagyIrasSzimulator.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FejVagyIrasSzimulator.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FejVagyIrasSzimulator.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FejVagyIrasSzimulator().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnStart;
    private javax.swing.JLabel LblEredmeny;
    private javax.swing.JLabel LblGepvalasz;
    private javax.swing.JLabel LblJatsz;
    private javax.swing.JRadioButton RbbFej;
    private javax.swing.JRadioButton RbbÍras;
    private javax.swing.JTextArea TxtEredmeny;
    private javax.swing.JTextArea TxtGepvalasza;
    private javax.swing.JButton btnIndit;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.JCheckBox chbHozzafuz;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JSpinner numDobasokSzama;
    private javax.swing.JPanel pnlBeallitas;
    private javax.swing.JPanel pnlMegjelenit;
    private javax.swing.JRadioButton rdbSzokoz;
    private javax.swing.JRadioButton rdbVesszo;
    private javax.swing.JTabbedPane tpnlJatek;
    private javax.swing.JTextArea txaMegjelenit;
    // End of variables declaration//GEN-END:variables

    private boolean getFocusTraversalKeysEnabled(JCheckBox chbUtolso) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
