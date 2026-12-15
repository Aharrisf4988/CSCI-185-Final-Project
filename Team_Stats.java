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
