import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.border.EmptyBorder;

public class LoginRegisterView extends JPanel implements ActionListener {

    private SwingProjectSite mainFrame;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    // Define custom colors
    private static final Color MAIN_BLUE = new Color(47, 72, 166); 
    private static final Color LIGHT_BACKGROUND = new Color(248, 248, 250); 
    private static final Color BUTTON_COLOR_START = new Color(94, 92, 230); 
    private static final Color BUTTON_COLOR_END = new Color(74, 58, 254);   

    public LoginRegisterView(SwingProjectSite mainFrame) {
        this.mainFrame = mainFrame;
        setBackground(LIGHT_BACKGROUND); 
        setLayout(new GridBagLayout());
        setBorder(new EmptyBorder(50, 50, 50, 50)); 

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // --- Title ---
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2; 
        JLabel formTitle = new JLabel("Login or Register");
        formTitle.setFont(new Font("Arial", Font.BOLD, 28));
        formTitle.setForeground(MAIN_BLUE);
        formTitle.setHorizontalAlignment(SwingConstants.CENTER);
        add(formTitle, gbc);

        // --- Separator ---
        gbc.gridy++;
        gbc.insets = new Insets(5, 0, 20, 0); 
        add(new JSeparator(), gbc);

        // Reset for form elements
        gbc.gridwidth = 1;
        gbc.insets = new Insets(8, 10, 8, 10);

        // --- Username Field ---
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        usernameLabel.setForeground(MAIN_BLUE.darker());
        add(usernameLabel, gbc);

        gbc.gridx = 1;
        usernameField = new JTextField(20);
        usernameField.setFont(new Font("Arial", Font.PLAIN, 16));
        usernameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(MAIN_BLUE.brighter(), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10))); 
        add(usernameField, gbc);

        // --- Password Field ---
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        passwordLabel.setForeground(MAIN_BLUE.darker());
        add(passwordLabel, gbc);

        gbc.gridx = 1;
        passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 16));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(MAIN_BLUE.brighter(), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        add(passwordField, gbc);

        // --- Login Button ---
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2; 
        gbc.insets = new Insets(20, 10, 10, 10); 
        loginButton = new JButton("Login / Register") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(0, 0, BUTTON_COLOR_START, 0, getHeight(), BUTTON_COLOR_END));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                super.paintComponent(g);
                g2.dispose();
            }
            @Override
            protected void paintBorder(Graphics g) { }
        };
        loginButton.setFont(new Font("Arial", Font.BOLD, 18));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setContentAreaFilled(false);
        loginButton.setPreferredSize(new Dimension(250, 50));
        loginButton.addActionListener(this);
        add(loginButton, gbc);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword()); 

            // Check if both username and password fields are NOT empty (FIX IMPLEMENTED)
            if (!username.trim().isEmpty() && !password.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Welcome, " + username + "! Please create your profile.", "Login Successful", JOptionPane.INFORMATION_MESSAGE);
                mainFrame.showCard(SwingProjectSite.PROFILE_PANEL);
            } else {
                JOptionPane.showMessageDialog(this, "Both Username and Password are required.", "Login Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}