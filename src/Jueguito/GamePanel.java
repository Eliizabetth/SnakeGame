package Jueguito;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.LinkedList;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import java.util.Random;
import java.awt.Font;
import java.awt.FontMetrics;

public class GamePanel extends JPanel {

	// Dimensiones del área de juego
	static final int WIDTH = 500;
	static final int HEIGHT = 500;

	// Tamaño de cada celda del tablero (grid)
	static final int UNIT_SIZE = 25;

	// Timer que controla el ciclo del juego
	Timer timer;

	// Coordenadas de la cabeza de la serpiente
	int snakeX;
	int snakeY;
	
	int manzanitaX;
	int manzanitaY;
	// Dirección actual de movimiento de la serpiente U = Up, D = Down, L = Left, R = Right
	char direction;
	
	boolean gameOver = false;
	boolean pausado = false;
	boolean crecer = false;

	
	int score= 0;
	int speed = 150;
	GameFrame frame;
	String dificultad;
	
	static final int inicioX = 250;
	static final int inicioY = 100;
	static final char inicioDireccion = 'R';
	static final int inicioSpeed = 150;
	Random random = new Random();
	// Lista enlazada que almacena todas las posiciones del cuerpo de la serpiente

	LinkedList<Point> snakeBody;

	public GamePanel(GameFrame frame, String dificultad) {
		this.frame = frame;
		this.dificultad = dificultad;
		
		
		// Posición inicial de la cabeza de la serpiente
		snakeX = 250;
		snakeY = 100;
		
		
		// Dirección inicial de movimiento
		direction = 'R';

		// Crear la lista que almacenará el cuerpo de la serpiente
		snakeBody = new LinkedList<Point>();

		// Agregar los primeros segmentos de la serpiente
		snakeBody.add(new Point(250, 100));
		snakeBody.add(new Point(225, 100));
		snakeBody.add(new Point(200, 100));
		
		//POSICION MANZANA
		nuevaManzana();
		
		// Configurar tamaño del panel
		this.setPreferredSize(new Dimension(WIDTH, HEIGHT));

		// Color de fondo
		this.setBackground(Color.black);

		// Permitir que el panel reciba eventos de teclado
		this.setFocusable(true);

		// Evita que las teclas de navegación (como el TAB) cambien el foco entre componentes
		setFocusTraversalKeysEnabled(false);

		// Solicitar el foco cuando el panel ya esté visible
		SwingUtilities.invokeLater(() -> requestFocusInWindow());

		// Listener para detectar las teclas presionadas
		this.addKeyListener(new KeyAdapter() {

			@Override
			public void keyPressed(KeyEvent e) {

				//Cambiar la dirección dependiendo de la tecla presionada
				switch (e.getKeyCode()) {
				case KeyEvent.VK_LEFT:
					if(direction != 'R') {
						direction = 'L';
					}
					
					break;

				case KeyEvent.VK_RIGHT:
					if (direction != 'L') {
                        direction = 'R';
                    }
					break;

				case KeyEvent.VK_UP:
					if (direction != 'D') {
                        direction = 'U';
                    }
					break;

				case KeyEvent.VK_DOWN:
					if (direction != 'U') {
                        direction = 'D';
                    }
					break;
					
					case KeyEvent.VK_P:
					pausado = !pausado; //pausa
					if(pausado) {
						timer.stop();
						
					}else {
						timer.start();
					}
					repaint();
					break;
					
				case KeyEvent.VK_R: //Reiniciar juego
				    if (gameOver) {
				        reiniciarJuego();
				    }
				    break;
				}
					
			}	
			
		});
			configurarDificultad();
		// Timer que ejecuta el ciclo del juego cada 150 ms
			timer = new Timer(speed, e -> {
				if(!gameOver) {
					move();     
					procesoManzana();//Se checa que la manzana sea comida
					choquePared();
				}
				
				repaint();  // Redibuja el panel 

			});
			timer.start();
	}
		
		private void configurarDificultad() {
			switch(dificultad) {
			case "FACIL":
				speed = 200;
				break;
			case "MEDIO":
				speed = 150;
				break;
			case "DIFICIL":
				speed = 100;
				break;
			}
		}
		// Método encargado de dibujar los elementos del juego
		public void paintComponent(Graphics g) {
			super.paintComponent(g);
		
			// Recorrer todas las partes de la serpiente
			for (int i = 0; i < snakeBody.size(); i++) {
		
				// La cabeza se dibuja de color amarillo
				if (i == 0) {
					g.setColor(Color.BLUE);
					//g.setColor(new Color(0, 255, 0));//Verde Oscuro
				} 
				// El resto del cuerpo se dibuja de color verde
				else {
					g.setColor(Color.WHITE);
					//g.setColor(new Color(0, 153, 0));//Verde brilloso
				}
		
				// Dibujar cada parte de la serpiente
				g.fillRoundRect(
					snakeBody.get(i).x,
					snakeBody.get(i).y,
					UNIT_SIZE,
					UNIT_SIZE,
					5,
					5
				);
				
				//Borde
				//g.setColor(Color.WHITE);
				//g.setColor(new Color(204, 204, 204));
				g.setColor(new Color(200, 200, 200)); 
				g.drawRoundRect(
				    snakeBody.get(i).x,
				    snakeBody.get(i).y,
				    UNIT_SIZE,
				    UNIT_SIZE,
				    5,
				    5
				);
			}
			
			//Manzana
		    g.setColor(new Color(255, 0, 0));
		    g.fillOval(manzanitaX, manzanitaY, UNIT_SIZE, UNIT_SIZE);
		    
		    //Borde Manzana
		    g.setColor(Color.WHITE);
		    g.drawOval(manzanitaX, manzanitaY, UNIT_SIZE, UNIT_SIZE);
		    
		    g.setColor(Color.WHITE);
		    g.drawString("Score: " + score, WIDTH - 100, 30);
			
		    if (gameOver) {
		        g.setColor(Color.RED);
		        String gameOv = "GAME OVER";
		        g.setFont(new Font("Times New Roman", Font.BOLD, 40));

		        FontMetrics fm = g.getFontMetrics();
		        int x = (getWidth() - fm.stringWidth(gameOv)) /2;
		        int y = (getHeight() - fm.stringWidth(gameOv)) /2 + fm.getAscent();
		        g.drawString(gameOv, x, y);
		        
		        g.setFont(new Font("Times New Roman", Font.BOLD, 20));
		        g.drawString("Score final: " + score, WIDTH / 2 - 60, HEIGHT / 2 + 0);
		        
		        g.setFont(new Font("Times New Roman", Font.BOLD, 16));
		        g.drawString("Presiona R para reiniciar", WIDTH / 2 - 90, HEIGHT / 2 + 70);
		        
		    }
		    if (pausado && !gameOver) {
		        g.setColor(Color.BLUE);
		        g.setFont(new Font("Times New Roman", Font.BOLD, 30));
		        String pausa = "PAUSADO";
		        FontMetrics fm = g.getFontMetrics();
		        int x = (getWidth() - fm.stringWidth(pausa)) /2;
		        int y = (getHeight() - fm.stringWidth(pausa)) /2 + fm.getAscent();
		        g.drawString(pausa, x, y);
		        
		        g.setFont(new Font("Times New Roman", Font.BOLD, 16));
		        g.drawString("Presiona P para continuar", WIDTH / 2 - 85, HEIGHT / 2 + 0);
		    }
		}
		
		//Manzana aleatoriamente
		public void nuevaManzana() {

	        boolean sobreSerpiente;

	        do {
	            //Maximo de celdas en X,Y
	            int maxX = WIDTH / UNIT_SIZE;
	            int maxY = HEIGHT / UNIT_SIZE;

	            //Se genera un numero entre ese maximo de celdas y se multiplica por UNITSIZE para que sea multiplo
	            manzanitaX = random.nextInt(maxX) * UNIT_SIZE;
	            manzanitaY = random.nextInt(maxY) * UNIT_SIZE;

	            sobreSerpiente = false;

	            //Revisa si la manzana esta sobre la serpiente
	            for (Point p : snakeBody) {
	                if (p.x == manzanitaX && p.y == manzanitaY) {
	                    sobreSerpiente = true;
	                    break;
	                }
	            }

	        } while (sobreSerpiente);//Se repite hasta que sea diferente
	    }
		
		// Método que actualiza la posición de la serpiente
		public void move() {
		
			Point cabezaActual = snakeBody.getFirst();
		    snakeX = cabezaActual.x;
		    snakeY = cabezaActual.y;
			
			// Cambiar la posición de la cabeza dependiendo de la dirección
			switch (direction) {
			case 'U':
				snakeY -= UNIT_SIZE;
				break;
		
			case 'D':
				snakeY += UNIT_SIZE;
				break;
		
			case 'L':
				snakeX -= UNIT_SIZE;
				break;
		
			case 'R':
				snakeX += UNIT_SIZE;
				break;
			}
		
			snakeBody.addFirst(new Point(snakeX, snakeY));
			
			if(!crecer) {
				snakeBody.removeLast();		
				}else {
					crecer = false;
				}
		}
		
		int manzanasComidas = 0;
		public void procesoManzana() {
		    Point cabeza = snakeBody.getFirst();
		    
		    if (cabeza.x == manzanitaX && cabeza.y == manzanitaY) {
		        crecer = true; 
		        score += 10;   
		        manzanasComidas++;

		        if (manzanasComidas % 3 == 0) {
		            speed -= 5;
		            if (speed < 50) speed = 50;
		            timer.setDelay(speed);
		        }
		        nuevaManzana();    
		    }
		}
		public void choquePared() {
		    Point cabeza = snakeBody.getFirst();

		    // Detectar si choca con paredes
		    if (cabeza.x < 0 || cabeza.x >= WIDTH || cabeza.y < 0 || cabeza.y >= HEIGHT) {
		        gameOver = true;
		        timer.stop();
		    }
		    for(int i=1; i < snakeBody.size(); i++) {
		    	if (cabeza.equals(snakeBody.get(i))) {
		    	    gameOver = true;
		    	    timer.stop();
		    	}
		    }
		}
	
		public void reiniciarJuego() {
			snakeX = inicioX;
			snakeY = inicioY;
			direction = inicioDireccion;
			
			score = 0;
			speed = inicioSpeed;
			crecer = false;
		    gameOver = false;
		    pausado = false;
		    manzanasComidas = 0;
		    
		    snakeBody.clear();
		    snakeBody.add(new Point(inicioX, inicioY));
		    snakeBody.add(new Point(inicioX - UNIT_SIZE, inicioY));
		    snakeBody.add(new Point(inicioX - (2 * UNIT_SIZE), inicioY));
		    
		    nuevaManzana();
		    
		    timer.setDelay(speed);
		    timer.restart();
		    repaint();

		    
		}	
		
		
}
