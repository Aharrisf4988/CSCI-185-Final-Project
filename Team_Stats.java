 import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Collections;
import java.util.Map;

class TeamStatsWindow extends JFrame {
    
    public TeamStatsWindow(String TeamName, String leagueName) {
        this(TeamName, leagueName, Collections.emptyMap(), Collections.emptyMap(), Collections.emptyMap(), Collections.emptyMap());
    }

    public TeamStatsWindow(String TeamName, String leagueName, Map<String, StatSheet[]> teams) {
        this(TeamName, leagueName, teams, "NBA".equals(leagueName) ? teams : Collections.emptyMap(), "FIBA".equals(leagueName) ? teams : Collections.emptyMap(), "EuroLeague".equals(leagueName) ? teams : Collections.emptyMap());
    }

    public TeamStatsWindow(
        String TeamName,
        String leagueName,
        Map<String, StatSheet[]> teams,
        Map<String, StatSheet[]> nbaTeams,
        Map<String, StatSheet[]> FIBATeams,
        Map<String, StatSheet[]> EUROTeams
    ) {
        super("Team Stats: " + TeamName);
        setSize(500, 200);
        setLocation(100, 100);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        JPanel statsPanel = new JPanel(new GridLayout(6, 1));
        StatSheet[] roster = teams.get(TeamName);
        if (roster == null || roster.length == 0) {
            statsPanel.add(new JLabel("Team statistics are not available yet."));
        } else {
            double points = 0;
            double rebounds = 0;
            double assists = 0;
            double blocks = 0;
            double steals = 0;
            double rating = 0;
            for (StatSheet player : roster) {
                points += player.getPoints();
                rebounds += player.getRebounds();
                assists += player.getAssists();
                blocks += player.getBlocks();
                steals += player.getSteals();
                rating += player.getRating();
            }

            statsPanel.add(new JLabel("Average points: " + average(points, roster.length)));
            statsPanel.add(new JLabel("Average rebounds: " + average(rebounds, roster.length)));
            statsPanel.add(new JLabel("Average assists: " + average(assists, roster.length)));
            statsPanel.add(new JLabel("Average blocks: " + average(blocks, roster.length)));
            statsPanel.add(new JLabel("Average steals: " + average(steals, roster.length)));
            statsPanel.add(new JLabel("Average player rating: " + average(rating, roster.length)));
        }
        add(statsPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton backBtn = new JButton("Back");
        bottomPanel.add(backBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new TeamWindow(leagueName, teams, nbaTeams, FIBATeams, EUROTeams).setVisible(true);
                dispose();
            }
        });
    }

    private double average(double total, int count) {
        return count == 0 ? 0 : total / count;
    }
}
