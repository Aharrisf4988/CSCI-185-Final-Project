import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import java.util.LinkedHashMap;
import java.util.Map;

public class Main_Win {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame.setDefaultLookAndFeelDecorated(true);

            Roster roster = new Roster();

            Map<String, StatSheet[]> nbaTeams = new LinkedHashMap<>();
            nbaTeams.put("Team A", roster.NBAteamA);
            nbaTeams.put("Team B", roster.NBAteamB);
            nbaTeams.put("Team C", roster.NBAteamC);
            nbaTeams.put("Team D", roster.NBAteamD);
            nbaTeams.put("Team E", roster.NBAteamE);



            Map<String, StatSheet[]> FIBATeams = new LinkedHashMap<>();
            FIBATeams.put("USA", roster.USA);
            FIBATeams.put("France", roster.France);
            FIBATeams.put("Serbia", roster.Serbia);
            FIBATeams.put("Canada", roster.Canada);
            FIBATeams.put("Germany", roster.Germany);

            new League_Win(nbaTeams).setVisible(true);
            new League_Win(FIBATeams).setVisible(true);
        });
    }
}
