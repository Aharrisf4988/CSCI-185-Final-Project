import javax.swing.*;
/*import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;*/

class MainWindow extends JFrame{
    public MainWindow(){
        super("Weight Converter");
        setSize(500, 200);
        setLocation(100, 100);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        int x = 1;
    }
}

public class Main_Win {
    public static void main(String[] args) {
        JFrame.setDefaultLookAndFeelDecorated(true);

         new MainWindow().setVisible(true);
    }
}
