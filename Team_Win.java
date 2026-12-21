
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

class TeamWindow extends JFrame{
    private final String leagueName;
    private final Map<String, StatSheet[]> teams;
    private final Map<String, StatSheet[]> nbaTeams;
    private final Map<String, StatSheet[]> FIBATeams;
    private final Map<String, StatSheet[]> EUROTeams;

    public TeamWindow(String leagueName) {
        this(leagueName, Collections.emptyMap(), Collections.emptyMap(), Collections.emptyMap(), Collections.emptyMap());
    }

    public TeamWindow(String leagueName, Map<String, StatSheet[]> teams){
        this(leagueName, teams, "NBA".equals(leagueName) ? teams : Collections.emptyMap(), "FIBA".equals(leagueName) ? teams : Collections.emptyMap(), "EuroLeague".equals(leagueName) ? teams : Collections.emptyMap());
    }

    public TeamWindow(
        String leagueName,
        Map<String, StatSheet[]> teams, Map<String, StatSheet[]> nbaTeams, Map<String, StatSheet[]> FIBATeams, Map<String, StatSheet[]> EUROTeams){

        super(leagueName);
        this.leagueName = leagueName;
        this.teams = teams;
        this.nbaTeams = nbaTeams;
        this.FIBATeams = FIBATeams;
        this.EUROTeams = EUROTeams;
        setSize(500, 200);
        setLocation(100, 100);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);


        add(new JLabel("Select teams (choose two to compare)", SwingConstants.CENTER), BorderLayout.NORTH);
        JPanel TeamButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        List<JCheckBox> teamButtons = new ArrayList<>();
        List<String> teamNames = teams.isEmpty()
            ? new ArrayList<>(java.util.Arrays.asList("Team A", "Team B", "Team C", "Team D", "Team E"))
            : new ArrayList<>(teams.keySet());
        for (String teamName : teamNames) {
            JCheckBox teamButton = new JCheckBox(teamName);
            teamButtons.add(teamButton);
            TeamButtons.add(teamButton);
        }

        JPanel transitionBtns = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton goToPlayBtn = new JButton("Players");
        JButton statsBtn = new JButton("Team Stats");
        JButton compareBtn = new JButton("Compare Teams");
        JButton backBtn = new JButton("Back");

        add(TeamButtons, BorderLayout.CENTER);


        transitionBtns.add(goToPlayBtn);
        transitionBtns.add(statsBtn);
        transitionBtns.add(compareBtn);
        transitionBtns.add(backBtn);
        add(transitionBtns, BorderLayout.SOUTH);


        goToPlayBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selectedTeam = getSelectedTeam(teamButtons);
                if (selectedTeam != null) {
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
                 String selectedTeam = getSelectedTeam(teamButtons);
                 if (selectedTeam != null) {
                    openTeamStatsWindow(selectedTeam, leagueName);
                    dispose();
                }
            }
        });

        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new League_Win(nbaTeams, FIBATeams, EUROTeams).setVisible(true);
                dispose();
            }
        });
        
    }

    private String getSelectedTeam(List<JCheckBox> teamButtons) {
        for (JCheckBox teamButton : teamButtons) {
            if (teamButton.isSelected()) {
                return teamButton.getText();
            }
        }
        return null;
    }

    private void openCompareTeamsWindow(String teamA, String teamB, String leagueName) {
        CompareTeams compareTeamsWindow = new CompareTeams(
            teamA, teamB, leagueName, teams, nbaTeams, FIBATeams, EUROTeams
        ) {
            protected String getTeamStats(String teamName) {
                StatSheet[] roster = teams.get(teamName);
                if (roster == null || roster.length == 0) {
                    return "Team statistics are not available yet.";
                }

                double points = 0;
                double rebounds = 0;
                double assists = 0;
                for (StatSheet player : roster) {
                    points += player.getPoints();
                    rebounds += player.getRebounds();
                    assists += player.getAssists();
                }
                return String.format(
                    "<html>Avg points: %.1f<br>Avg rebounds: %.1f<br>Avg assists: %.1f</html>",
                    points / roster.length,
                    rebounds / roster.length,
                    assists / roster.length
                );
            }
        };
        compareTeamsWindow.setVisible(true);
    }

    private void openPlayersWindow(String TeamName, String leagueName) {
        PlayerWindow playersWindow = new PlayerWindow(
            TeamName, leagueName, teams, nbaTeams, FIBATeams, EUROTeams
        );
        playersWindow.setVisible(true);
    }

    private void openTeamStatsWindow(String TeamName, String leagueName) {
        TeamStatsWindow teamStatsWindow = new TeamStatsWindow(
            TeamName, leagueName, teams, nbaTeams, FIBATeams, EUROTeams
        );
        teamStatsWindow.setVisible(true);
    }
}
     