import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.border.EmptyBorder;

public class NetworkFeedView extends JPanel implements ActionListener {

    private SwingProjectSite mainFrame;
    private JTextField searchField;
    private JTextArea feedArea;
    private JButton dashboardNavButton;

    // Define custom colors
    private static final Color MAIN_BLUE = new Color(47, 72, 166);
    private static final Color LIGHT_BACKGROUND = new Color(248, 248, 250);
    private static final Color ACCENT_COLOR = new Color(74, 58, 254);

    public NetworkFeedView(SwingProjectSite mainFrame) {
        this.mainFrame = mainFrame;
        setBackground(LIGHT_BACKGROUND);
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // --- North Panel (Header and Search) ---
        JPanel headerPanel = new JPanel(new BorderLayout(10, 10));
        headerPanel.setOpaque(false);
        
        JLabel title = new JLabel("Network Feed & Posts", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(MAIN_BLUE);
        headerPanel.add(title, BorderLayout.NORTH);
        
        // Search Panel
        JPanel searchPanel = new JPanel(new BorderLayout(5, 0));
        searchPanel.setOpaque(false);
        searchField = new JTextField(30);
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        JButton searchButton = new JButton("Search/Filter");
        searchButton.setBackground(ACCENT_COLOR);
        searchButton.setForeground(Color.WHITE);
        searchButton.addActionListener(this);
        searchButton.setActionCommand("SEARCH");
        
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchButton, BorderLayout.EAST);
        
        headerPanel.add(searchPanel, BorderLayout.CENTER);
        
        add(headerPanel, BorderLayout.NORTH);

        // --- Center Panel (Feed Display) ---
        feedArea = new JTextArea();
        feedArea.setEditable(false);
        feedArea.setFont(new Font("Monospaced", Font.PLAIN, 14)); 
        feedArea.setBorder(BorderFactory.createLineBorder(MAIN_BLUE.brighter()));
        JScrollPane scrollPane = new JScrollPane(feedArea);
        
        add(scrollPane, BorderLayout.CENTER);

        // --- South Panel (Navigation) ---
        JPanel southPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        southPanel.setOpaque(false);
        dashboardNavButton = new JButton("Back to Dashboard");
        dashboardNavButton.addActionListener(this);
        dashboardNavButton.setActionCommand("DASHBOARD");
        southPanel.add(dashboardNavButton);
        
        add(southPanel, BorderLayout.SOUTH);
        
        // Load initial posts when the view is created
        loadPosts("");
    }
    
    /**
     * Loads all posts from the in-memory store, filtering by a search term.
     */
    private void loadPosts(String searchTerm) {
        feedArea.setText(""); 
        List<Post> allPosts = SwingProjectSite.getAllPosts();
        
        if (allPosts.isEmpty()) {
            feedArea.setText("\n\n\n\t--- No posts have been shared yet. Be the first! ---");
            return;
        }

        StringBuilder feedBuilder = new StringBuilder();
        String lowerSearchTerm = searchTerm.toLowerCase();
        
        for (Post post : allPosts) {
            // Check if the post content or username contains the search term
            if (searchTerm.isEmpty() || 
                post.getContent().toLowerCase().contains(lowerSearchTerm) ||
                post.getUsername().toLowerCase().contains(lowerSearchTerm)) {
                
                feedBuilder.append("===================================================\n");
                feedBuilder.append(post.getDisplayContent()).append("\n");
            }
        }
        
        if (feedBuilder.length() > 0) {
            feedBuilder.append("===================================================\n");
            feedArea.setText(feedBuilder.toString());
        } else {
            feedArea.setText("\n\n\n\t--- No posts match your search term: \"" + searchTerm + "\" ---");
        }
        
        feedArea.setCaretPosition(0); 
    }

    /**
     * Public method to allow the main application to force a refresh.
     */
    public void refreshFeed() {
        if (searchField != null) {
            searchField.setText("");
        }
        loadPosts(""); 
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        
        if (command.equals("SEARCH")) {
            String searchTerm = searchField.getText();
            loadPosts(searchTerm);
        } else if (command.equals("DASHBOARD")) {
            mainFrame.showCard(SwingProjectSite.DASHBOARD_PANEL);
        }
    }
}
