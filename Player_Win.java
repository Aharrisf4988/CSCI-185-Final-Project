
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class PlayerWindow extends JFrame{
    
    public PlayerWindow(String TeamName, String LeagueName){
        super(TeamName);
        setSize(500, 200);
        setLocation(100, 100);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setVisible(true);

        add(new JLabel("Select a Player", SwingConstants.CENTER), BorderLayout.NORTH);
        JPanel PlayerButtons = new JPanel(new GridLayout(3, 1, 1, 5));
        JRadioButton PlayerABtn = new JRadioButton("Player 1");
        JRadioButton PlayerBBtn = new JRadioButton("Player 2");
        JRadioButton PlayerCBtn = new JRadioButton("Player 3");

        PlayerButtons.add(PlayerABtn);
        PlayerButtons.add(PlayerBBtn);
        PlayerButtons.add(PlayerCBtn);

        add(PlayerButtons, BorderLayout.CENTER);

        JPanel BottomPanel = new JPanel(new FlowLayout());
        JButton backBtn = new JButton("Back");
        JButton statsBtn = new JButton("Confirm");
        
        BottomPanel.add(backBtn);
        BottomPanel.add(statsBtn);
        add(BottomPanel, BorderLayout.SOUTH);

        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new TeamWindow(LeagueName).setVisible(true);
                dispose();
            }
        });
        /*statsBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Handle confirm button action
            }
        });*/
        };
        
    }

