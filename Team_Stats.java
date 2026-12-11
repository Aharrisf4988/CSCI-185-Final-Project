 import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

 abstract class TeamStatsWindow extends JFrame {
    
    public TeamStatsWindow(String TeamName) {
        super("Team Stats");
        setSize(500, 200);
        setLocation(100, 100);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }
}
