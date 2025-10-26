import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.Random;
import javax.swing.border.EmptyBorder;

public class DashboardView extends JPanel implements ActionListener {

    private SwingProjectSite mainFrame;
    private JButton logoutButton;
    private JButton uploadResumeButton;
    private JTextArea postArea;
    private JButton postJourneyButton;
    private JButton profileNavButton;
    private JButton feedNavButton;
    private JLabel atsResultLabel;

    // Define custom colors
    private static final Color MAIN_BLUE = new Color(47, 72, 166); 
    private static final Color LIGHT_BACKGROUND = new Color(248, 248, 250); 
    private static final Color ACCENT_COLOR = new Color(74, 58, 254);
    private static final Color SIDEBAR_BG = new Color(55, 75, 180); 

    public DashboardView(SwingProjectSite mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout()); 
        setBackground(LIGHT_BACKGROUND);

        JPanel sidebar = createSidebar();
        add(sidebar, BorderLayout.WEST);

        JPanel mainContent = createMainContentArea();
        add(mainContent, BorderLayout.CENTER);
    }
    
    // --- Helper method to create the Sidebar (Unchanged) ---
    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(SIDEBAR_BG);
        sidebar.setPreferredSize(new Dimension(200, getHeight()));
        sidebar.setBorder(new EmptyBorder(20, 10, 20, 10));

        JLabel logo = new JLabel("TalentHub", SwingConstants.CENTER);
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 24));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(30)); 

        JButton homeNavButton = createNavButton("Home");
        homeNavButton.setEnabled(false); 
        profileNavButton = createNavButton("My Profile");
        feedNavButton = createNavButton("Network Feed");
        
        sidebar.add(homeNavButton);
        sidebar.add(profileNavButton);
        sidebar.add(feedNavButton);
        sidebar.add(Box.createVerticalGlue()); 

        logoutButton = createNavButton("Logout");
        sidebar.add(logoutButton);
        
        homeNavButton.addActionListener(this);
        profileNavButton.addActionListener(this);
        feedNavButton.addActionListener(this);
        logoutButton.addActionListener(this);

        return sidebar;
    }
    
    // --- Helper method to style navigation buttons (Unchanged) ---
    private JButton createNavButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setForeground(Color.WHITE);
        button.setBackground(SIDEBAR_BG);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(true);
        button.setPreferredSize(new Dimension(180, 40));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (button.isEnabled()) button.setBackground(ACCENT_COLOR.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                if (button.isEnabled()) button.setBackground(SIDEBAR_BG);
            }
        });

        return button;
    }

    // --- Helper method to create the Main Content Area (Unchanged) ---
    private JPanel createMainContentArea() {
        JPanel mainContent = new JPanel();
        mainContent.setLayout(new BoxLayout(mainContent, BoxLayout.Y_AXIS)); 
        mainContent.setBackground(LIGHT_BACKGROUND);
        mainContent.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel welcomeHeader = new JLabel("Welcome to the Student Hub!");
        welcomeHeader.setFont(new Font("Arial", Font.BOLD, 30));
        welcomeHeader.setForeground(MAIN_BLUE);
        welcomeHeader.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainContent.add(welcomeHeader);
        mainContent.add(Box.createVerticalStrut(25));

        JPanel postSection = createPostSection();
        postSection.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainContent.add(postSection);
        mainContent.add(Box.createVerticalStrut(30));

        JPanel atsSection = createATSSection();
        atsSection.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainContent.add(atsSection);
        mainContent.add(Box.createVerticalStrut(15)); 

        atsResultLabel = new JLabel("Upload your resume above to get your simulated ATS Score!");
        atsResultLabel.setFont(new Font("Arial", Font.ITALIC, 16));
        atsResultLabel.setForeground(MAIN_BLUE.darker());
        atsResultLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainContent.add(atsResultLabel);


        mainContent.add(Box.createVerticalGlue()); 
        
        return mainContent;
    }
    
    // --- Helper method for Post Section (Unchanged) ---
    private JPanel createPostSection() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(MAIN_BLUE.brighter(), 1),
            new EmptyBorder(15, 15, 15, 15)));

        JLabel postTitle = new JLabel("Share Your Journey Update:");
        postTitle.setFont(new Font("Arial", Font.BOLD, 18));
        postTitle.setForeground(ACCENT_COLOR);
        panel.add(postTitle);
        panel.add(Box.createVerticalStrut(10));

        postArea = new JTextArea(4, 60);
        postArea.setLineWrap(true);
        postArea.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        JScrollPane scrollPane = new JScrollPane(postArea);
        panel.add(scrollPane);
        panel.add(Box.createVerticalStrut(10));

        postJourneyButton = createActionStyledButton("Post Journey Update");
        postJourneyButton.addActionListener(this);
        postJourneyButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(postJourneyButton);
        
        return panel;
    }

    // --- Helper methods for ATS and Buttons (Unchanged) ---
    private JPanel createATSSection() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panel.setBackground(LIGHT_BACKGROUND);
        
        JLabel atsTitle = new JLabel("ATS Resume Checker: ");
        atsTitle.setFont(new Font("Arial", Font.BOLD, 18));
        atsTitle.setForeground(MAIN_BLUE);
        panel.add(atsTitle);
        
        uploadResumeButton = createActionStyledButton("Upload Document (.PDF, .DOCX)");
        uploadResumeButton.addActionListener(this);
        panel.add(Box.createHorizontalStrut(15));
        panel.add(uploadResumeButton);
        
        return panel;
    }
    
    private JButton createActionStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(ACCENT_COLOR);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT_COLOR.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT_COLOR);
            }
        });
        return button;
    }
    
    private int simulateATSCheck(File file) {
        Random rand = new Random();
        int score = 60 + rand.nextInt(31); 
        if (file.getName().length() > 30) {
            score += 5; 
        }
        String fileName = file.getName().toLowerCase();
        if (fileName.endsWith(".pdf") || fileName.endsWith(".docx")) {
            score += 5; 
        }
        return Math.min(score, 100);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == logoutButton) {
            JOptionPane.showMessageDialog(this, "Logging out...", "Goodbye", JOptionPane.INFORMATION_MESSAGE);
            mainFrame.showCard(SwingProjectSite.WELCOME_PANEL); 
        } else if (e.getSource() == profileNavButton) {
            mainFrame.showCard(SwingProjectSite.PROFILE_PANEL);
        } else if (e.getSource() == feedNavButton) { 
            mainFrame.showCard(SwingProjectSite.NETWORK_FEED_PANEL);
        } else if (e.getSource() == postJourneyButton) {
            String postContent = postArea.getText();
            if (!postContent.trim().isEmpty()) {
                Post newPost = new Post(SwingProjectSite.CURRENT_USER, postContent);
                SwingProjectSite.addPost(newPost);
                
                // 🛑 NEW: Call to refresh the feed after posting 🛑
                mainFrame.refreshNetworkFeed(); 
                
                JOptionPane.showMessageDialog(this, "Post successfully shared to the network!", "Post Shared", JOptionPane.INFORMATION_MESSAGE);
                postArea.setText(""); 
            } else {
                JOptionPane.showMessageDialog(this, "Post content cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == uploadResumeButton) {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Select Resume Document (.docx, .pdf, .ppt)");
            
            int userSelection = fileChooser.showOpenDialog(this);

            if (userSelection == JFileChooser.APPROVE_OPTION) {
                File fileToUpload = fileChooser.getSelectedFile();
                
                int score = simulateATSCheck(fileToUpload);
                
                String scoreMessage = String.format("<html><div style='text-align: left;'>File analyzed: <b>%s</b><br>" +
                                                    "Your Simulated ATS Score is: <span style='color: #4A3AFE; font-size: 1.2em;'><b>%d%%</b></span><br>" +
                                                    "<i>(Score based on a simple simulation; check formatting and keywords for real success.)</i></div></html>", 
                                                    fileToUpload.getName(), score);

                atsResultLabel.setText(scoreMessage);
                
                JOptionPane.showMessageDialog(this, scoreMessage, "ATS Check Complete", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
}