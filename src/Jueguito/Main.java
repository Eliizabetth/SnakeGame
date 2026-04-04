package Jueguito;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
    
    	
    	//Limitacion del sistema de radio
    	try {
    		UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    	
        new GameFrame();
    }
}
