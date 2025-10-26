import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.border.EmptyBorder; 

public class WelcomeView extends BackgroundPanel implements ActionListener {

    private SwingProjectSite mainFrame;
    private JButton getStartedButton;

    // Define custom colors
    private static final Color MAIN_BLUE = new Color(47, 72, 166); 
    private static final Color BUTTON_COLOR_START = new Color(94, 92, 230); 
    private static final Color BUTTON_COLOR_END = new Color(74, 58, 254);   
    private static final Color LIGHT_BACKGROUND = new Color(248, 248, 250); 

    public WelcomeView(SwingProjectSite mainFrame) {
        // Uses BackgroundPanel with light background color and image
        super(LIGHT_BACKGROUND, "/welcome_talent_hub.png"); 

        this.mainFrame = mainFrame;
        setLayout(new GridBagLayout()); 

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.NONE; 
        gbc.anchor = GridBagConstraints.CENTER; 

        // --- Icon Placeholder ---
        JPanel iconSquare = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(BUTTON_COLOR_START); 
                g.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20); 
                g.setColor(Color.WHITE);
                g.fillOval(getWidth() / 4, getHeight() / 4, getWidth() / 2, getHeight() / 2); 
                g.fillRect(getWidth() / 4, getHeight() / 2 + 5, getWidth() / 2, getHeight() / 4); 
            }
        };
        iconSquare.setPreferredSize(new Dimension(80, 80)); 
        iconSquare.setOpaque(false); 
        add(iconSquare, gbc);

        // --- Welcome to TalentHub Title ---
        gbc.gridy++;
        JLabel titleLabel = new JLabel("Welcome to TalentHub");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36)); 
        titleLabel.setForeground(MAIN_BLUE); 
        add(titleLabel, gbc);

        // --- Slogan Text (Single Line) ---
        gbc.gridy++;
        JLabel sloganLabel = new JLabel("The professional networking platform designed for students. Connect, share, and grow your career.");
        sloganLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        sloganLabel.setForeground(Color.DARK_GRAY); 
        sloganLabel.setHorizontalAlignment(SwingConstants.CENTER); 
        add(sloganLabel, gbc);


        // --- Get Started Button ---
        gbc.gridy++;
        gbc.insets = new Insets(30, 10, 10, 10); 
        getStartedButton = new JButton("Get Started") {
            // Custom paint for gradient background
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
        getStartedButton.setFont(new Font("Arial", Font.BOLD, 18));
        getStartedButton.setForeground(Color.WHITE);
        getStartedButton.setFocusPainted(false); 
        getStartedButton.setBorderPainted(false); 
        getStartedButton.setContentAreaFilled(false); 
        getStartedButton.setPreferredSize(new Dimension(200, 50)); 
        getStartedButton.addActionListener(this);
        add(getStartedButton, gbc);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == getStartedButton) {
            mainFrame.showCard(SwingProjectSite.LOGIN_PANEL); 
        }
    }
}
