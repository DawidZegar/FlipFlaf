import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.Properties;

public class ProfessionalSettingsManager extends JFrame {

    private static final String CONFIG_FILE = "config.properties";
    private static final String THEME_KEY = "theme";

    public ProfessionalSettingsManager() {
        setTitle("Professional Settings Manager");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        initMenu();
        initUI();
    }

    private void initMenu() {
        JMenuBar menuBar = new JMenuBar();
        JMenu viewMenu = new JMenu("Widok");

        JMenuItem lightMode = new JMenuItem("Light Mode");
        JMenuItem darkMode = new JMenuItem("Dark Mode");

        lightMode.addActionListener(e -> switchTheme("light"));
        darkMode.addActionListener(e -> switchTheme("dark"));

        viewMenu.add(lightMode);
        viewMenu.add(darkMode);
        menuBar.add(viewMenu);

        setJMenuBar(menuBar);
    }

    private void initUI() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));


        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Imię:"));
        topPanel.add(new JTextField(15));
        topPanel.add(new JButton("Zapisz"));
        topPanel.add(new JCheckBox("Aktywny"));


        String[] columns = {"ID", "Imię", "Stanowisko"};
        Object[][] data = {
                {"1", "Wojtus Snop", "Rolnik"},
                {"2", "Kubus Puchatek", "Bajkopisarz"},
                {"3", "Piotr Tirowiec", "Tir"}
          };

        JTable table = new JTable(new DefaultTableModel(data, columns));
        JScrollPane scrollPane = new JScrollPane(table);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        add(panel);
    }

    private void switchTheme(String theme) {
        try {
            if (theme.equals("dark")) {
                FlatDarkLaf.setup();
            } else {
                FlatLightLaf.setup();
            }

            SwingUtilities.updateComponentTreeUI(this);
            this.repaint();
            this.revalidate();

            saveTheme(theme);

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void saveTheme(String theme) {
        Properties props = new Properties();
        props.setProperty(THEME_KEY, theme);

        try (FileOutputStream fos = new FileOutputStream(CONFIG_FILE)) {
            props.store(fos, "Application Settings");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static String loadTheme() {
        Properties props = new Properties();

        try (FileInputStream fis = new FileInputStream(CONFIG_FILE)) {
            props.load(fis);
            return props.getProperty(THEME_KEY, "light");
        } catch (IOException e) {
            return "light";
        }
    }

    public static void main(String[] args) {

        String savedTheme = loadTheme();

        try {
            if (savedTheme.equals("dark")) {
                FlatDarkLaf.setup();
            } else {
                FlatLightLaf.setup();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        SwingUtilities.invokeLater(() ->
                new ProfessionalSettingsManager().setVisible(true)
        );
    }
}