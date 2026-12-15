
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

class PlayerWindow extends JFrame{
    
    private final Map<String, StatSheet[]> teams;

    public PlayerWindow(String TeamName, String LeagueName) {
        this(TeamName, LeagueName, Collections.emptyMap());
    }

    public PlayerWindow(String TeamName, String LeagueName, Map<String, StatSheet[]> teams){
        super(TeamName);
        this.teams = teams;
        setSize(500, 200);
        setLocation(100, 100);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        add(new JLabel("Select a Player", SwingConstants.CENTER), BorderLayout.NORTH);
        JPanel PlayerButtons = new JPanel(new GridLayout(2, 3, 1, 0));
        JLabel ManagerLabel = new JLabel("Manager: ");
        StatSheet[] selectedRoster = teams.get(TeamName);
        final StatSheet[] roster;
        if (selectedRoster == null) {
            roster = new StatSheet[] {
                new StatSheet("Player 1", 0, 0, 0, 0, 0),
                new StatSheet("Player 2", 0, 0, 0, 0, 0),
                new StatSheet("Player 3", 0, 0, 0, 0, 0),
                new StatSheet("Player 4", 0, 0, 0, 0, 0),
                new StatSheet("Player 5", 0, 0, 0, 0, 0)
            };
        } else {
            roster = selectedRoster;
        }
        List<JRadioButton> playerButtons = new ArrayList<>();
        ButtonGroup playerGroup = new ButtonGroup();
        for (StatSheet player : roster) {
            JRadioButton playerButton = new JRadioButton(player.getPlayerName());
            playerButtons.add(playerButton);
            playerGroup.add(playerButton);
            PlayerButtons.add(playerButton);
        }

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
                new TeamWindow(LeagueName, teams).setVisible(true);
                dispose();
            }
        });
        statsBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                for (int i = 0; i < playerButtons.size(); i++) {
                    if (playerButtons.get(i).isSelected()) {
                        openPlayerStatsWindow(roster[i], TeamName, LeagueName);
                        dispose();
                        break;
                    }
                }
            }
        });

        
        
    }
    public void openPlayerStatsWindow(StatSheet player, String TeamName, String LeagueName){
            PlayerStatsWindow playerStatsWindow = new PlayerStatsWindow(player, TeamName, player.getPlayerName(), LeagueName, teams);
            playerStatsWindow.setVisible(true);
    }
}

