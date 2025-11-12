package frame;

public class frameMenuUtama extends javax.swing.JFrame {

    public frameMenuUtama() {
        initComponents();
        this.setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        btnPerkebunan = new javax.swing.JButton();
        btnBlok = new javax.swing.JButton();
        btnTanaman = new javax.swing.JButton();
        btnPemupukan = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Menu Utama Perkebunan Sawit");

        btnPerkebunan.setText("Data Perkebunan");
        btnPerkebunan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPerkebunanActionPerformed(evt);
            }
        });

        btnBlok.setText("Data Blok");
        btnBlok.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBlokActionPerformed(evt);
            }
        });

        btnTanaman.setText("Data Tanaman Sawit");
        btnTanaman.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTanamanActionPerformed(evt);
            }
        });

        btnPemupukan.setText("Data Pemupukan");
        btnPemupukan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPemupukanActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnPerkebunan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnBlok, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnTanaman, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnPemupukan, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
                .addContainerGap(40, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(btnPerkebunan, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnBlok, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnTanaman, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnPemupukan, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );

        pack();
    }

    private void btnPerkebunanActionPerformed(java.awt.event.ActionEvent evt) {                                              
        new frameperkebunan().setVisible(true);
    }                                             

    private void btnBlokActionPerformed(java.awt.event.ActionEvent evt) {                                        
        new frameblok().setVisible(true);
    }                                       

    private void btnTanamanActionPerformed(java.awt.event.ActionEvent evt) {                                           
        new frametanamansawit().setVisible(true);
    }                                          

    private void btnPemupukanActionPerformed(java.awt.event.ActionEvent evt) {                                             
        new framepemupukan().setVisible(true);
    }                                            

    private javax.swing.JButton btnPerkebunan;
    private javax.swing.JButton btnBlok;
    private javax.swing.JButton btnTanaman;
    private javax.swing.JButton btnPemupukan;
}
