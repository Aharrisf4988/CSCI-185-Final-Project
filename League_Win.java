import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Collections;
import java.util.Map;

public class League_Win extends JFrame {
    private final Map<String, StatSheet[]> nbaTeams;

   public League_Win() {
       this(Collections.emptyMap());
   }

   public League_Win(Map<String, StatSheet[]> nbaTeams) {
   super("Hoop World - Leagues");
        this.nbaTeams = nbaTeams;
        setSize(500, 300);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(new JLabel("Select a League", SwingConstants.CENTER), BorderLayout.NORTH);

        JPanel leagueButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton leagueABtn = new JButton("NBA");
        JButton leagueBBtn = new JButton("League B");
        JButton leagueCBtn = new JButton("League C");

        leagueABtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openTeamsWindow("NBA", nbaTeams);
                dispose();
            }
        });

        leagueBBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openTeamsWindow("League B", Collections.emptyMap());
                dispose();
            }
        });

        leagueCBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openTeamsWindow("League C", Collections.emptyMap());
                dispose();
            }
        });

        leagueButtons.add(leagueABtn);
        leagueButtons.add(leagueBBtn);
        leagueButtons.add(leagueCBtn);
        add(leagueButtons, BorderLayout.CENTER);

        setLocationRelativeTo(null);
    }


    private void openTeamsWindow(String leagueName, Map<String, StatSheet[]> teams) {
        TeamWindow teamsWindow = new TeamWindow(leagueName, teams);
        teamsWindow.setVisible(true);
    }
}

