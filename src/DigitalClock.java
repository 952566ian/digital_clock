import javax.swing.*;
import java.awt.*;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class DigitalClock extends JFrame {
    private JPanel timeZonePanel;
    private Map<String, JLabel> timeLabels;
    private Timer timer;
    private DateTimeFormatter timeFormatter;

    public DigitalClock() {
        // Frame setup
        setTitle("Digital Clock - Multiple Time Zones");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setResizable(false);
        setBackground(Color.BLACK);

        // Initialize formatter
        timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        // Create main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBackground(Color.BLACK);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Title label
        JLabel titleLabel = new JLabel("World Clock");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // Time zone panel
        timeZonePanel = new JPanel();
        timeZonePanel.setLayout(new GridLayout(0, 2, 15, 15));
        timeZonePanel.setBackground(Color.BLACK);
        timeLabels = new LinkedHashMap<>();

        // Add time zones
        String[] timeZones = {
            "America/New_York",
            "Europe/London",
            "Europe/Paris",
            "Asia/Tokyo",
            "Asia/Dubai",
            "Australia/Sydney",
            "Asia/Singapore",
            "America/Los_Angeles"
        };

        for (String zone : timeZones) {
            JPanel zonePanel = createTimeZonePanel(zone);
            timeZonePanel.add(zonePanel);
        }

        JScrollPane scrollPane = new JScrollPane(timeZonePanel);
        scrollPane.setBackground(Color.BLACK);
        scrollPane.getViewport().setBackground(Color.BLACK);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);

        // Timer to update time every second
        timer = new Timer(1000, e -> updateTime());
        timer.start();

        // Initial time update
        updateTime();
    }

    private JPanel createTimeZonePanel(String zoneId) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(30, 30, 30));
        panel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));

        // Zone name
        JLabel nameLabel = new JLabel(zoneId.replace("_", " "));
        nameLabel.setFont(new Font("Arial", Font.BOLD, 12));
        nameLabel.setForeground(Color.CYAN);
        nameLabel.setHorizontalAlignment(JLabel.CENTER);

        // Time label
        JLabel timeLabel = new JLabel();
        timeLabel.setFont(new Font("Courier New", Font.BOLD, 18));
        timeLabel.setForeground(Color.GREEN);
        timeLabel.setHorizontalAlignment(JLabel.CENTER);
        timeLabels.put(zoneId, timeLabel);

        panel.add(nameLabel, BorderLayout.NORTH);
        panel.add(timeLabel, BorderLayout.CENTER);

        return panel;
    }

    private void updateTime() {
        for (Map.Entry<String, JLabel> entry : timeLabels.entrySet()) {
            String zoneId = entry.getKey();
            JLabel label = entry.getValue();

            ZonedDateTime now = ZonedDateTime.now(ZoneId.of(zoneId));
            String timeString = now.format(timeFormatter);
            label.setText(timeString);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DigitalClock clock = new DigitalClock();
            clock.setVisible(true);
        });
    }
}
