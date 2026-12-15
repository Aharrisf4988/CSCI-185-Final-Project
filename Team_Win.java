
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

class TeamWindow extends JFrame{
    public TeamWindow(String leagueName){


        super(leagueName);
        setSize(500, 200);
        setLocation(100, 100);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);


        add(new JLabel("Select teams (choose two to compare)", SwingConstants.CENTER), BorderLayout.NORTH);
        JPanel TeamButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JCheckBox TeamABtn = new JCheckBox("Team A");
        JCheckBox TeamBBtn = new JCheckBox("Team B");
        JCheckBox TeamCBtn = new JCheckBox("Team C");
        JCheckBox TeamDBtn = new JCheckBox("Team D");
        JCheckBox TeamEBtn = new JCheckBox("Team E");
        JCheckBox[] teamButtons = {
            TeamABtn, TeamBBtn, TeamCBtn, TeamDBtn, TeamEBtn
        };

        JPanel transitionBtns = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton goToPlayBtn = new JButton("Players");
        JButton statsBtn = new JButton("Team Stats");
        JButton compareBtn = new JButton("Compare Teams");
        JButton backBtn = new JButton("Back");

        TeamButtons.add(TeamABtn);
        TeamButtons.add(TeamBBtn);
        TeamButtons.add(TeamCBtn);
        TeamButtons.add(TeamDBtn);
        TeamButtons.add(TeamEBtn);
        add(TeamButtons, BorderLayout.CENTER);


        transitionBtns.add(goToPlayBtn);
        transitionBtns.add(statsBtn);
        transitionBtns.add(compareBtn);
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

        compareBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                List<String> selectedTeams = new ArrayList<>();
                for (JCheckBox teamButton : teamButtons) {
                    if (teamButton.isSelected()) {
                        selectedTeams.add(teamButton.getText());
                    }
                }

                if (selectedTeams.size() != 2) {
                    JOptionPane.showMessageDialog(
                        TeamWindow.this,
                        "Select exactly two teams to compare.",
                        "Compare Teams",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                    return;
                }

                openCompareTeamsWindow(
                    selectedTeams.get(0),
                    selectedTeams.get(1),
                    leagueName
                );
                dispose();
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

    private void openCompareTeamsWindow(String teamA, String teamB, String leagueName) {
        CompareTeams compareTeamsWindow = new CompareTeams(teamA, teamB, leagueName) {
            protected String getTeamStats(String teamName) {
                return "Team statistics are not available yet.";
            }
        };
        compareTeamsWindow.setVisible(true);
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
     