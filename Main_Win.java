import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import java.util.LinkedHashMap;
import java.util.Map;

public class Main_Win {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame.setDefaultLookAndFeelDecorated(true);

            Roster NBAroster = new Roster();

            Roster FIBAroster = new Roster();

            Map<String, StatSheet[]> nbaTeams = new LinkedHashMap<>();
            nbaTeams.put("Celtics", NBAroster.NBAteamA);
            nbaTeams.put("Mavericks", NBAroster.NBAteamB);
            nbaTeams.put("Pacers", NBAroster.NBAteamC);
            nbaTeams.put("Timberwolves", NBAroster.NBAteamD);
            nbaTeams.put("Thunder", NBAroster.NBAteamE);

            Map<String, StatSheet[]> FIBATeams = new LinkedHashMap<>();
            FIBATeams.put("USA", FIBAroster.USA);
            FIBATeams.put("France", FIBAroster.France);
            FIBATeams.put("Serbia", FIBAroster.Serbia);
            FIBATeams.put("Canada", FIBAroster.Canada);
            FIBATeams.put("Germany", FIBAroster.Germany);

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
