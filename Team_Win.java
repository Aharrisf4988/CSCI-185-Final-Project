
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class TeamWindow extends JFrame{
    public TeamWindow(String leagueName){


        super(leagueName);
        setSize(500, 200);
        setLocation(100, 100);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);


        add(new JLabel("Select a Team", SwingConstants.CENTER), BorderLayout.NORTH);
        JPanel TeamButtons = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JRadioButton TeamABtn = new JRadioButton("Team A");
        JRadioButton TeamBBtn = new JRadioButton("Team B");
        JRadioButton TeamCBtn = new JRadioButton("Team C");

        JPanel transitionBtns = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton goToPlayBtn = new JButton("Players");
        JButton statsBtn = new JButton("Team Stats");

        TeamButtons.add(TeamABtn);
        TeamButtons.add(TeamBBtn);
        TeamButtons.add(TeamCBtn);
        add(TeamButtons, BorderLayout.CENTER);


        transitionBtns.add(goToPlayBtn);
        transitionBtns.add(statsBtn);
        add(transitionBtns, BorderLayout.SOUTH);


        goToPlayBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            String selectedTeam = null;

            if (TeamABtn.isSelected()) {
                selectedTeam = TeamABtn.getText();
            } else if (TeamBBtn.isSelected()) {
                selectedTeam = TeamBBtn.getText();
            } else if (TeamCBtn.isSelected()) {
                selectedTeam = TeamCBtn.getText();
            }
                if(selectedTeam != null){
                    openPlayersWindow(selectedTeam);
                    dispose();
                }
            }
        });

        statsBtn.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent e) {
                String selectedTeam = null;

            if (TeamABtn.isSelected()) {
                selectedTeam = TeamABtn.getText();
            } else if (TeamBBtn.isSelected()) {
                selectedTeam = TeamBBtn.getText();
            } else if (TeamCBtn.isSelected()) {
                selectedTeam = TeamCBtn.getText();
            }
                if(selectedTeam != null){
                    openPlayersWindow(selectedTeam);
                    dispose();
                }
            }
        });
        
    }


    private void openPlayersWindow(String TeamName) {
        PlayerWindow playersWindow = new PlayerWindow(TeamName);
        playersWindow.setVisible(true);
    }

    /*private void openTeamStatsWindow(String TeamName) {
        TeamStatsWindow teamStatsWindow = new TeamStatsWindow(TeamName);
        teamStatsWindow.setVisible(true);
    }*/
}
     