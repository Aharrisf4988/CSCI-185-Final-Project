import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Collections;
import java.util.Map;

public class League_Win extends JFrame {
    private final Map<String, StatSheet[]> nbaTeams;
    private final Map<String, StatSheet[]> FIBATeams;

   public League_Win(Map<String, StatSheet[]> nbaTeams) {
       this(nbaTeams, Collections.emptyMap());
   }


   public League_Win(Map<String, StatSheet[]> nbaTeams, Map<String, StatSheet[]> FIBATeams) {
   super("Hoop World - Leagues");
        this.nbaTeams = nbaTeams;
        this.FIBATeams = FIBATeams;
        setSize(500, 300);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(new JLabel("Select a League", SwingConstants.CENTER), BorderLayout.NORTH);

        JPanel leagueButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton leagueABtn = new JButton("NBA");
        JButton FIBABtn = new JButton("Fiba");
        JButton leagueCBtn = new JButton("EuroLeague");

        leagueABtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openTeamsWindow("NBA", nbaTeams);
                dispose();
            }
        });

        FIBABtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openTeamsWindow("FIBA", FIBATeams);
                dispose();
            }
        });

        leagueCBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openTeamsWindow("EuroLeague", Collections.emptyMap());
                dispose();
            }
        });

        leagueButtons.add(leagueABtn);
        leagueButtons.add(FIBABtn);
        leagueButtons.add(EuroLeagueBtn);
        add(leagueButtons, BorderLayout.CENTER);

        setLocationRelativeTo(null);
    }


    private void openTeamsWindow(String leagueName, Map<String, StatSheet[]> teams) {
        TeamWindow teamsWindow = new TeamWindow(leagueName, teams, nbaTeams, FIBATeams);
        teamsWindow.setVisible(true);
    }
}

