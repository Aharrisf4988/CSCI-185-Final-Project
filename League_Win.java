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
    private final Map<String, StatSheet[]> EUROroster;

   public League_Win(Map<String, StatSheet[]> nbaTeams) {
       this(nbaTeams, Collections.emptyMap(), Collections.emptyMap());
   }


   public League_Win(Map<String, StatSheet[]> nbaTeams, Map<String, StatSheet[]> FIBATeams, Map<String, StatSheet[]> EUROroster) {
   super("Hoop World - Leagues");
        this.nbaTeams = nbaTeams;
        this.FIBATeams = FIBATeams;
        this.EUROroster = EUROroster;
        setSize(500, 300);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(new JLabel("Select a League", SwingConstants.CENTER), BorderLayout.NORTH);

        JPanel leagueButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton leagueABtn = new JButton("NBA");
        JButton FIBABtn = new JButton("FIBA");
        JButton EUROleagueBtn = new JButton("EuroLeague");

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

        EUROleagueBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openTeamsWindow("EuroLeague", EUROroster);
                dispose();
            }
        });

        leagueButtons.add(leagueABtn);
        leagueButtons.add(FIBABtn);
        leagueButtons.add(EUROleagueBtn);
        add(leagueButtons, BorderLayout.CENTER);

        setLocationRelativeTo(null);
    }


    private void openTeamsWindow(String leagueName, Map<String, StatSheet[]> teams) {
        TeamWindow teamsWindow = new TeamWindow(leagueName, teams, nbaTeams, FIBATeams, EUROroster);
        teamsWindow.setVisible(true);
    }
}

