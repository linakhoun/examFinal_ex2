import javax.swing.*;
import java.awt.*;

public class Fenetre extends JFrame implements Observateur {
    private final JLabel label = new JLabel();
    private final Horloge horloge;

    public Fenetre() {
//
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setSize(200, 80);
//
        this.horloge = new Horloge();
//
        Font police = new Font("DS-digital", Font.TYPE1_FONT, 30);
        this.label.setFont(police);
        this.label.setHorizontalAlignment(JLabel.CENTER);
        this.label.setText("----");
        this.getContentPane().add(this.label, BorderLayout.CENTER);
    }
//

    public static void main(String[] args) {
        Fenetre fen = new Fenetre();
        Horloge h = new Horloge();
        h.addObservateur(fen);
        fen.setVisible(true);
        h.run();
    }

    @Override
    public void update(String hour) {
        this.label.setText(hour);
    }
}
