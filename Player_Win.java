
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class PlayerWindow extends JFrame{
    
    public PlayerWindow(String TeamName){
        super(TeamName);
        setSize(500, 200);
        setLocation(100, 100);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setVisible(true);

        add(new JLabel("Select a Player", SwingConstants.CENTER), BorderLayout.NORTH);
        JPanel PlayerButtons = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton PlayerABtn = new JButton("Player A");
        JButton PlayerBBtn = new JButton("Player B");
        JButton PlayerCBtn = new JButton("Player C");

        PlayerButtons.add(PlayerABtn);
        PlayerButtons.add(PlayerBBtn);
        PlayerButtons.add(PlayerCBtn);
        add(PlayerButtons, BorderLayout.CENTER);
        

        
    }

    
}
