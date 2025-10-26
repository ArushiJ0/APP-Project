import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.border.EmptyBorder;

public class ProfileView extends JPanel implements ActionListener {

    private SwingProjectSite mainFrame;
    private JTextField nameField;
    private JTextArea journeyArea;
    private JButton createProfileButton;
    
    private JLabel displayNameLabel;
    private JTextArea displayJourneyArea;

    // Define custom colors
    private static final Color MAIN_BLUE = new Color(47, 72, 166); 
    private static final Color LIGHT_BACKGROUND = new Color(248, 248, 250); 
    private static final Color BUTTON_COLOR_START = new Color(94, 92, 230); 
    private static final Color BUTTON_COLOR_END = new Color(74, 58, 254);   
    private static final Color ACCENT_COLOR = new Color(74, 58, 254);

    public ProfileView(SwingProjectSite mainFrame) {
        this.mainFrame = mainFrame;
        setBackground(LIGHT_BACKGROUND);
        setLayout(new BorderLayout(20, 20)); 
        setBorder(new EmptyBorder(30, 30, 30, 30));

        // --- Profile Header ---
        JLabel header = new JLabel("Your Student Profile", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 30));
        header.setForeground(MAIN_BLUE);
        add(header, BorderLayout.NORTH);

        // --- Main Content Panel (using GridBagLayout for flexible form/display) ---
        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTHWEST;

        // --- INPUT SECTION ---
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel nameLabel = new JLabel("Full Name:");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        contentPanel.add(nameLabel, gbc);

        gbc.gridy++;
        nameField = new JTextField(30);
        nameField.setBorder(BorderFactory.createLineBorder(MAIN_BLUE.brighter()));
        contentPanel.add(nameField, gbc);

        gbc.gridy++;
        JLabel journeyLabel = new JLabel("My Journey/Bio (Share your goals!):");
        journeyLabel.setFont(new Font("Arial", Font.BOLD, 14));
        contentPanel.add(journeyLabel, gbc);

        gbc.gridy++;
        journeyArea = new JTextArea(8, 30);
        journeyArea.setLineWrap(true);
        journeyArea.setBorder(BorderFactory.createLineBorder(MAIN_BLUE.brighter()));
        JScrollPane scrollPane = new JScrollPane(journeyArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        contentPanel.add(scrollPane, gbc);
        
        gbc.gridy++;
        gbc.insets = new Insets(20, 10, 10, 10);
        createProfileButton = createStyledButton("Save Profile & Go to Dashboard");
        createProfileButton.addActionListener(this);
        contentPanel.add(createProfileButton, gbc);

        // --- DISPLAY SECTION ---
        
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridheight = 4;
        contentPanel.add(new JSeparator(SwingConstants.VERTICAL), gbc);
        
        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.gridheight = 1;
        JLabel displayTitle = new JLabel("Live Profile Preview");
        displayTitle.setFont(new Font("Arial", Font.BOLD, 20));
        displayTitle.setForeground(ACCENT_COLOR);
        contentPanel.add(displayTitle, gbc);
        
        gbc.gridy++;
        displayNameLabel = new JLabel("Name: (Not Saved Yet)");
        displayNameLabel.setFont(new Font("Arial", Font.BOLD, 18));
        displayNameLabel.setForeground(MAIN_BLUE);
        contentPanel.add(displayNameLabel, gbc);

        gbc.gridy++;
        JLabel journeyHeader = new JLabel("My Journey:");
        journeyHeader.setFont(new Font("Arial", Font.BOLD, 16));
        contentPanel.add(journeyHeader, gbc);
        
        gbc.gridy++;
        displayJourneyArea = new JTextArea("Your journey will appear here once you save your profile.");
        displayJourneyArea.setLineWrap(true);
        displayJourneyArea.setEditable(false);
        displayJourneyArea.setRows(10);
        displayJourneyArea.setBackground(LIGHT_BACKGROUND.brighter()); 
        displayJourneyArea.setBorder(BorderFactory.createLineBorder(ACCENT_COLOR.brighter()));
        JScrollPane displayScroll = new JScrollPane(displayJourneyArea);
        displayScroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        contentPanel.add(displayScroll, gbc);

        add(contentPanel, BorderLayout.CENTER);
    }
    
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text) {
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
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setPreferredSize(new Dimension(250, 45));
        return button;
    }

    private void updateProfileDisplay(String name, String journey) {
        displayNameLabel.setText("Name: " + name);
        displayJourneyArea.setText(journey);
        displayJourneyArea.setCaretPosition(0); 
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == createProfileButton) {
            String name = nameField.getText();
            String journey = journeyArea.getText();

            if (!name.trim().isEmpty() && !journey.trim().isEmpty()) {
                updateProfileDisplay(name, journey);
                
                JOptionPane.showMessageDialog(this, "Profile saved successfully! Welcome to the hub!", "Profile Saved", JOptionPane.INFORMATION_MESSAGE);
                mainFrame.showCard(SwingProjectSite.DASHBOARD_PANEL);
            } else {
                JOptionPane.showMessageDialog(this, "Please fill in both Name and Journey/Bio to save.", "Input Required", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}