import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.nio.file.*;
import  java.io.IOException;

public class Button extends JButton {
    private int HEIGHT = 50;
    private int WIDTH = 150;
    
    Button(JTextArea area){
        setSize(WIDTH, HEIGHT);
        setText("SAVE NOTE");
        setBackground(Color.BLACK);
        setForeground(Color.WHITE);
        setFocusPainted(false);
        setOpaque(true);
        setLocation(325, 90);
        setVisible(true);
        
        addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent event){
                System.out.println("hai premuto il pulsante");
                Path percorso = Paths.get("diario.txt");
                String testo = area.getText();

                try{
                    Files.writeString(percorso, testo);
                    System.out.println("testo salvato con successo");
                }
                catch(IOException e){
                    System.out.println("errore mentre provavo a salvare il file " + e.getMessage());
                }
                
                
            }
        });    
    }
}
