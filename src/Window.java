import java.awt.Color;

import javax.swing.*; 
public class Window extends JFrame {
    private int WIDTH = 500;
    private int HEIGHT = 500; 

    
    public Window(){
        setSize(WIDTH, HEIGHT);
        setResizable(false);
        setBackground(Color.WHITE);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        

    }
}
