package Jueguito;

import java.awt.Dimension;

import javax.swing.JFrame;

public class GameFrame extends JFrame {

    MenuPanel menu;
    GamePanel juego;

    public GameFrame() {

        setTitle("Snake");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        
        menu = new MenuPanel(this);
        add(menu);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }


    public void iniciarJuego(String dificultad) {
        remove(menu);

        juego = new GamePanel(this, dificultad);
        add(juego);

        pack();
        revalidate();
        repaint();

        juego.requestFocusInWindow(); 
    }

    
    public void volverMenu() {
        remove(juego);
        menu = new MenuPanel(this);
        add(menu);

        setPreferredSize(new Dimension(500,500));
        revalidate();
        repaint();
    }
}