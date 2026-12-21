import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Collections;
import java.util.Map;


class PlayerStatsWindow extends JFrame {

    public PlayerStatsWindow(StatSheet player, String TeamName, String PlayerName, String LeagueName){
        this(
            player,
            TeamName,
            PlayerName,
            LeagueName,
            Collections.emptyMap(),
            Collections.emptyMap(),
            Collections.emptyMap(),
            Collections.emptyMap()
        );
    }

    public PlayerStatsWindow(
        StatSheet player,
        String TeamName,
        String PlayerName,
        String LeagueName,
        Map<String, StatSheet[]> teams
    ) {
        this(
            player,
            TeamName,
            PlayerName,
            LeagueName,
            teams,
            "NBA".equals(LeagueName) ? teams : Collections.emptyMap(),
            "FIBA".equals(LeagueName) ? teams : Collections.emptyMap(),
            "EuroLeague".equals(LeagueName) ? teams : Collections.emptyMap()

        );
    }

    public PlayerStatsWindow(
        StatSheet player,
        String TeamName,
        String PlayerName,
        String LeagueName,
        Map<String, StatSheet[]> teams,
        Map<String, StatSheet[]> nbaTeams,
        Map<String, StatSheet[]> FIBATeams,
        Map<String, StatSheet[]> EUROTeams
    ) {
        super(player.getPlayerName() + " - " + TeamName);
        setSize(500, 200);
        setLocation(100, 100);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        JPanel StatSheet = new JPanel(new GridLayout(6, 1));
        JLabel ptsLabel = new JLabel("Points: " + player.getPoints());
        JLabel reboundsLabel = new JLabel("Rebounds: " + player.getRebounds());
        JLabel assistsLabel = new JLabel("Assists: " + player.getAssists());
        JLabel blocksLabel = new JLabel("Blocks: " + player.getBlocks());
        JLabel stealsLabel = new JLabel("Steals: " + player.getSteals());
        JLabel ratingLabel = new JLabel("Overall Rating: " + player.getRating());

        StatSheet.add(ptsLabel);
        StatSheet.add(reboundsLabel);
        StatSheet.add(assistsLabel);
        StatSheet.add(blocksLabel);
        StatSheet.add(stealsLabel);
        StatSheet.add(ratingLabel);
        add(StatSheet, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton backBtn = new JButton("Back");
        bottomPanel.add(backBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new PlayerWindow(TeamName, LeagueName, teams, nbaTeams, FIBATeams, EUROTeams).setVisible(true);
                dispose();
            }
        });
    }
}
