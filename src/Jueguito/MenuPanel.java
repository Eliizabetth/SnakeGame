package Jueguito;
import javax.swing.*;
import java.awt.*;
import javax.swing.JComboBox;
public class MenuPanel  extends JPanel{
/* GridBagLayout = Tipo de Layout para centrar
 * GridBagConstraints = Son restricciones para saber donde poner las cosas
 * Almacena las instrucciones de posicionamiento y comportamiento
 * Insets*/
		public MenuPanel(GameFrame frame) {
	       
			JPanel mainPanel = new JPanel();
			mainPanel.setBackground(Color.BLACK);
			mainPanel.setLayout(new GridBagLayout());
			GridBagConstraints restricciones = new GridBagConstraints();
			
			JLabel titulo = new JLabel ("SNAKE GAME");
			titulo.setFont(new Font("Times New Roman", Font.BOLD, 50));
			titulo.setPreferredSize(new Dimension(600, 80));
			titulo.setHorizontalAlignment(SwingConstants.CENTER);			
			titulo.setForeground(Color.GREEN);
			restricciones.gridx = 0;
			restricciones.gridy = 0;
			restricciones.insets = new Insets(0,0,70,0);
			mainPanel.add(titulo, restricciones);
						
			String[] niveles = {"DIFICULTAD","FACIL", "MEDIO", "DIFICIL"};
			JComboBox<String> comboDificultad = new JComboBox<>(niveles);
			
			restricciones.gridy = 1;
			restricciones.insets = new Insets(0,50,20,50);
			mainPanel.add(comboDificultad, restricciones);
			comboDificultad.setPreferredSize(new Dimension(200, 50));

			JButton jugar = new JButton("JUGAR");
			restricciones.gridy = 2;
			estilizarBoton(jugar);
			//restricciones.insets = new Insets(0,0,15,0);
			mainPanel.add(jugar, restricciones);
			
			
			
			JButton salir = new JButton("SALIR");
			estilizarBoton(salir);
			restricciones.gridy = 3;
			mainPanel.add(salir, restricciones);
			
			jugar.addActionListener(e -> {
				String dificultad = (String) comboDificultad.getSelectedItem();
				frame.iniciarJuego(dificultad);
			});
			
			salir.addActionListener(e -> System.exit(0));
			add(mainPanel);
			}
			private void estilizarBoton(JButton boton) {
				boton.setPreferredSize(new Dimension(200, 50));
				boton.setFont(new Font("Times New Roman", Font.BOLD, 18));
				boton.setFocusPainted(false);
				boton.setBackground(Color.DARK_GRAY);
				boton.setForeground(Color.BLACK);
			}
			
			
		
		/*setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        JLabel titulo = new JLabel("SNAKE GAME", JLabel.CENTER);
        titulo.setFont(new Font("Times New Roman", Font.BOLD, 40));
        titulo.setForeground(Color.WHITE);

        JPanel botones = new JPanel();
        botones.setLayout(new GridLayout(3, 1, 10, 10));
        botones.setBackground(Color.BLACK);

        JButton jugar = new JButton("JUGAR");
        JButton salir = new JButton("SALIR");

        jugar.setFont(new Font("Times New Roman", Font.BOLD, 20));
        salir.setFont(new Font("Times New Roman", Font.BOLD, 20));

        jugar.addActionListener(e -> frame.iniciarJuego());


        salir.addActionListener(e -> System.exit(0));

        botones.add(jugar);
        botones.add(salir);

        add(titulo, BorderLayout.NORTH);
        add(botones, BorderLayout.CENTER);*/
}
