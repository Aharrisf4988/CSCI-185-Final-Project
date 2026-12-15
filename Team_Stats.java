 import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Collections;
import java.util.Map;

class TeamStatsWindow extends JFrame {
    
    public TeamStatsWindow(String TeamName, String leagueName) {
        this(TeamName, leagueName, Collections.emptyMap());
    }

    public TeamStatsWindow(String TeamName, String leagueName, Map<String, StatSheet[]> teams) {
        super("Team Stats: " + TeamName);
        setSize(500, 200);
        setLocation(100, 100);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        StatSheet[] roster = teams.get(TeamName);
        if (roster != null) {
            double points = 0;
            double rebounds = 0;
            double assists = 0;
            double blocks = 0;
            double steals = 0;
            for (StatSheet player : roster) {
                points += player.getPoints();
                rebounds += player.getRebounds();
                assists += player.getAssists();
                blocks += player.getBlocks();
                steals += player.getSteals();
            }
            JPanel statsPanel = new JPanel(new java.awt.GridLayout(6, 1));
            statsPanel.add(new JLabel("Players: " + roster.length));
            statsPanel.add(new JLabel("Average points: " + average(points, roster.length)));
            statsPanel.add(new JLabel("Average rebounds: " + average(rebounds, roster.length)));
            statsPanel.add(new JLabel("Average assists: " + average(assists, roster.length)));
            statsPanel.add(new JLabel("Average blocks: " + average(blocks, roster.length)));
            statsPanel.add(new JLabel("Average steals: " + average(steals, roster.length)));
            add(statsPanel, BorderLayout.CENTER);
        }
        
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton backBtn = new JButton("Back");
        bottomPanel.add(backBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new TeamWindow(leagueName, teams).setVisible(true);
                dispose();
            }
        });
    }

    private double average(double total, int count) {
        return count == 0 ? 0 : total / count;
    }
}
