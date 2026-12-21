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
            Roster EUROroster = new Roster();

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
            EuroTeams.put("Olympiacos", EUROroster.Olympiacos_Greece);
            EuroTeams.put("Valencia Basket", EUROroster.Valencia_Basket_Spain);
            EuroTeams.put("Fenerbahce", EUROroster.Fenerbahce_Turkey);
            EuroTeams.put("Dubai Basketball", EUROroster.Dubai_Baseketball_UAE);
            EuroTeams.put("Partizan", EUROroster.Partizan_Serbia);

            new League_Win(nbaTeams, FIBATeams, EuroTeams).setVisible(true);
        });
    }
}
