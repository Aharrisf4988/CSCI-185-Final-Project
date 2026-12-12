import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;



class MainWindow extends JFrame {
    public MainWindow(){
   super("Hoop World - Leagues");
        setSize(500, 300);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(new JLabel("Select a League", SwingConstants.CENTER), BorderLayout.NORTH);

        // Example league buttons (replace or expand with your actual leagues)
        JPanel leagueButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton leagueABtn = new JButton("League A");
        JButton leagueBBtn = new JButton("League B");
        JButton leagueCBtn = new JButton("League C");

        leagueABtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openTeamsWindow("League A");
                dispose();
            }
        });

        leagueBBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openTeamsWindow("League B");
                dispose();
            }
        });

        leagueCBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openTeamsWindow("League C");
                dispose();
            }
        });

        leagueButtons.add(leagueABtn);
        leagueButtons.add(leagueBBtn);
        leagueButtons.add(leagueCBtn);
        add(leagueButtons, BorderLayout.CENTER);

        setLocationRelativeTo(null);
    }


    private void openTeamsWindow(String leagueName) {
        TeamWindow teamsWindow = new TeamWindow(leagueName);
        teamsWindow.setVisible(true);
    }
}

public class Main_Win {
    public static void main(String[] args) {
        
            JFrame.setDefaultLookAndFeelDecorated(true);
            new MainWindow().setVisible(true);
        };
    }

