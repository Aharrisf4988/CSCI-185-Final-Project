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

             Map<String, StatSheet[]> EuroTeams = new LinkedHashMap<>();
            FIBATeams.put("Olympiacos ", roster.Olympiacos_Greece);
            FIBATeams.put("Valencia Basket", roster.Valencia_Basket);
            FIBATeams.put("Fenerbahce", roster.Fenerbahce_Turkey);
            FIBATeams.put("Dubai Baseketball", roster.Dubai_Baseketball_UAE);
            FIBATeams.put("Partizan", roster.Partizan_Serbia);

            new League_Win(nbaTeams).setVisible(true);
            new League_Win(FIBATeams).setVisible(true);
            new League_Win(EuroTeams).setVisible(true);
        });
    }
}
