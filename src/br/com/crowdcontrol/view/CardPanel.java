
package br.com.crowdcontrol.view;


public class CardPanel extends javax.swing.JPanel {

    private int arc = 20; 

    public CardPanel() {
        setOpaque(false); 
    }

    @Override
    protected void paintComponent(java.awt.Graphics g) {
        java.awt.Graphics2D g2 = (java.awt.Graphics2D) g;
        g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING,
                            java.awt.RenderingHints.VALUE_ANTIALIAS_ON);


        g2.setColor(java.awt.Color.WHITE);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);

        super.paintComponent(g);
    }
    
}
