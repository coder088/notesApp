import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.Border;
import java.nio.file.*;
import  java.io.IOException;
//TO DO : AGGIUNGERE TUTTE LE NOTE SCRITTE IN PASSATO ALL'APERTURA DEL PROGRAMMA
public class App {
    public static void main(String[] args) throws Exception {
        //Create
        Path percorso = Paths.get("diario.txt");
        String text = " ";
        try{
         text = Files.readString(percorso);
        System.out.println("file letto e caricato correttamente");
        }
        catch(IOException e){
            System.out.println("could not load the file " + e.getMessage());
        }
        JTextArea textArea = new JTextArea();
        Window window = new Window();
        Button button = new Button(textArea);
        Border textAreaBorder = BorderFactory.createLineBorder(Color.BLACK,2,true);
        
        //Gestione TextArea
        
        textArea.setBackground(Color.LIGHT_GRAY);
        textArea.setForeground(Color.BLACK);
        textArea.setFont(new Font("Arial", 0, 20));
        textArea.setBorder(textAreaBorder);
        textArea.setText(text);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBounds(10, 10, 300, 200);
        scrollPane.setBackground(Color.gray);
        //Add e setVisible
        window.add(scrollPane);      
        window.add(button);
        window.setVisible(true);
        scrollPane.setVisible(true);

        }
    }
