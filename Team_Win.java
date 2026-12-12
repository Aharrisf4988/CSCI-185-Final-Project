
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
        JPanel TeamButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JRadioButton TeamABtn = new JRadioButton("Team A");
        JRadioButton TeamBBtn = new JRadioButton("Team B");
        JRadioButton TeamCBtn = new JRadioButton("Team C");
        JRadioButton TeamDBtn = new JRadioButton("Team D");
        JRadioButton TeamEBtn = new JRadioButton("Team E");

        JPanel transitionBtns = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton goToPlayBtn = new JButton("Players");
        JButton statsBtn = new JButton("Team Stats");
        JButton backBtn = new JButton("Back");

        TeamButtons.add(TeamABtn);
        TeamButtons.add(TeamBBtn);
        TeamButtons.add(TeamCBtn);
        TeamButtons.add(TeamDBtn);
        TeamButtons.add(TeamEBtn);
        add(TeamButtons, BorderLayout.CENTER);


        transitionBtns.add(goToPlayBtn);
        transitionBtns.add(statsBtn);
        transitionBtns.add(backBtn);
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
            } else if (TeamDBtn.isSelected()) {
                selectedTeam = TeamDBtn.getText();
            } else if (TeamEBtn.isSelected()) {
                selectedTeam = TeamEBtn.getText();
            }
                if(selectedTeam != null){
                    openPlayersWindow(selectedTeam, leagueName);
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
            } else if (TeamDBtn.isSelected()) {
                selectedTeam = TeamDBtn.getText();
            } else if (TeamEBtn.isSelected()) {
                selectedTeam = TeamEBtn.getText();
            }
                if(selectedTeam != null){
                    openTeamStatsWindow(selectedTeam, leagueName);
                    dispose();
                }
            }
        });

        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new MainWindow().setVisible(true);
                dispose();
            }
        });
        
    }


    private void openPlayersWindow(String TeamName, String leagueName) {
        PlayerWindow playersWindow = new PlayerWindow(TeamName, leagueName);
        playersWindow.setVisible(true);
    }

    private void openTeamStatsWindow(String TeamName, String leagueName) {
        TeamStatsWindow teamStatsWindow = new TeamStatsWindow(TeamName, leagueName);
        teamStatsWindow.setVisible(true);
    }
}
     