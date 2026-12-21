import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Collections;
import java.util.Map;

abstract class CompareTeams extends JFrame {
    public CompareTeams(String teamA, String teamB, String leagueName) {
        this(teamA, teamB, leagueName, Collections.emptyMap());
    }

    public CompareTeams(
        String teamA,
        String teamB,
        String leagueName,
        Map<String, StatSheet[]> teams
    ) {
        this(
            teamA,
            teamB,
            leagueName,
            teams,
            "NBA".equals(leagueName) ? teams : Collections.emptyMap(),
            "FIBA".equals(leagueName) ? teams : Collections.emptyMap(),
            "EuroLeague".equals(leagueName) ? teams : Collections.emptyMap()
        );
    }

    public CompareTeams(
        String teamA,
        String teamB,
        String leagueName,
        Map<String, StatSheet[]> teams,
        Map<String, StatSheet[]> nbaTeams,
        Map<String, StatSheet[]> FIBATeams,
        Map<String, StatSheet[]> EUROTeams
    ) {
        super("Compare Teams");
        setSize(600, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        add(new JLabel("Team comparison", SwingConstants.CENTER), BorderLayout.NORTH);

        JPanel teamsPanel = new JPanel(new GridLayout(1, 2, 12, 0));
        teamsPanel.add(createTeamPanel(teamA));
        teamsPanel.add(createTeamPanel(teamB));
        add(teamsPanel, BorderLayout.CENTER);

        JButton backButton = new JButton("Back");
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new TeamWindow(leagueName, teams, nbaTeams, FIBATeams, EUROTeams).setVisible(true);
                dispose();
            }
        });
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    protected abstract String getTeamStats(String teamName);

    private JPanel createTeamPanel(String teamName) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(teamName));
        panel.add(new JLabel(getTeamStats(teamName), SwingConstants.CENTER), BorderLayout.CENTER);
        return panel;
    }
}