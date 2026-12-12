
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
        JPanel PlayerButtons = new JPanel(new GridLayout(2, 3, 1, 0));
        JLabel ManagerLabel = new JLabel("Manager: ");
        JRadioButton PlayerABtn = new JRadioButton("Player 1");
        JRadioButton PlayerBBtn = new JRadioButton("Player 2");
        JRadioButton PlayerCBtn = new JRadioButton("Player 3");
        JRadioButton PlayerDBtn = new JRadioButton("Player 4");
        JRadioButton PlayerEBtn = new JRadioButton("Player 5");

        PlayerButtons.add(PlayerABtn);
        PlayerButtons.add(PlayerBBtn);
        PlayerButtons.add(PlayerCBtn);
        PlayerButtons.add(PlayerDBtn);
        PlayerButtons.add(PlayerEBtn);

        add(ManagerLabel, BorderLayout.NORTH);
        add(PlayerButtons, BorderLayout.CENTER);

        JPanel BottomPanel = new JPanel(new FlowLayout());
        JButton backBtn = new JButton("Back");
        JButton statsBtn = new JButton("Stats");
        
        BottomPanel.add(backBtn);
        BottomPanel.add(statsBtn);
        add(BottomPanel, BorderLayout.SOUTH);

        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new TeamWindow(LeagueName).setVisible(true);
                dispose();
            }
        });
        statsBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String PlayerName = null;

                if(PlayerABtn.isSelected()) {
                    PlayerName = "Player 1";
                } else if(PlayerBBtn.isSelected()) {
                    PlayerName = "Player 2";
                } else if(PlayerCBtn.isSelected()) {
                    PlayerName = "Player 3";
                } else if(PlayerDBtn.isSelected()) {
                    PlayerName = "Player 4";
                } else if(PlayerEBtn.isSelected()) {
                    PlayerName = "Player 5";
                }
                if(PlayerName != null){
                    openPlayerStatsWindow(PlayerName, TeamName, LeagueName );
                    dispose();
                }
                
            }
        });

        
        
    }
    public void openPlayerStatsWindow(String PlayerName, String TeamName, String LeagueName){
            new PlayerStatsWindow(PlayerName, TeamName, LeagueName).setVisible(true);
            PlayerStatsWindow playerStatsWindow = new PlayerStatsWindow(PlayerName, TeamName, LeagueName);
            playerStatsWindow.setVisible(true);
    }
}

