import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.io.*;

public class SwingProjectSite extends JFrame {

    // --- Persistence File ---
    private static final String POSTS_FILE = "posts.dat";

    // --- Static In-Memory Data Store ---
    private static List<Post> POSTS = new ArrayList<>();
    
    // Add a temporary static user (in a real app, this would be a User object)
    public static final String CURRENT_USER = "Student_Dev_101";

    // Static initializer block to load data when the application starts
    static {
        loadPostsFromFile();
    }

    public static void addPost(Post post) {
        POSTS.add(post);
        savePostsToFile(); // Save immediately after adding
    }
    
    public static List<Post> getAllPosts() {
        List<Post> reversedList = new ArrayList<>(POSTS);
        Collections.reverse(reversedList);
        return reversedList;
    }

    // --- Persistence Methods ---
    @SuppressWarnings("unchecked")
    private static void loadPostsFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(POSTS_FILE))) {
            POSTS = (List<Post>) ois.readObject();
            System.out.println("Posts loaded from " + POSTS_FILE);
        } catch (FileNotFoundException e) {
            // File not found is normal on first run
            System.out.println("Posts file not found. Starting with empty feed.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading posts: " + e.getMessage());
            POSTS = new ArrayList<>(); // Start fresh if loading fails
        }
    }

    private static void savePostsToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(POSTS_FILE))) {
            oos.writeObject(POSTS);
            System.out.println("Posts saved to " + POSTS_FILE);
        } catch (IOException e) {
            System.err.println("Error saving posts: " + e.getMessage());
        }
    }


    // Keys for CardLayout
    public static final String WELCOME_PANEL = "WelcomeView";
    public static final String LOGIN_PANEL = "LoginRegisterView";
    public static final String PROFILE_PANEL = "ProfileView";
    public static final String DASHBOARD_PANEL = "DashboardView";
    public static final String NETWORK_FEED_PANEL = "NetworkFeedView"; 

    private JPanel cardPanel;
    private NetworkFeedView networkFeedView; // Reference for refreshing

    public SwingProjectSite() {
        super("Student Project & Networking Hub");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null); 

        cardPanel = new JPanel(new CardLayout());

        // Initialize and add the different 'pages'
        WelcomeView welcomeView = new WelcomeView(this);
        LoginRegisterView loginRegisterView = new LoginRegisterView(this);
        ProfileView profileView = new ProfileView(this);
        DashboardView dashboardView = new DashboardView(this);
        networkFeedView = new NetworkFeedView(this); // Store reference

        cardPanel.add(welcomeView, WELCOME_PANEL);
        cardPanel.add(loginRegisterView, LOGIN_PANEL);
        cardPanel.add(profileView, PROFILE_PANEL);
        cardPanel.add(dashboardView, DASHBOARD_PANEL);
        cardPanel.add(networkFeedView, NETWORK_FEED_PANEL);

        add(cardPanel);

        // Start with the Welcome View
        showCard(WELCOME_PANEL);
        setVisible(true);
    }
    
    // --- Method to refresh the feed (Used by DashboardView) ---
    public void refreshNetworkFeed() {
        if (networkFeedView != null) {
            networkFeedView.refreshFeed();
        }
    }

    /**
     * Switches the view displayed in the main window.
     */
    public void showCard(String cardName) {
        CardLayout cl = (CardLayout) (cardPanel.getLayout());
        cl.show(cardPanel, cardName);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SwingProjectSite());
        // Ensures data is saved one last time when the JFrame is closed
        Runtime.getRuntime().addShutdownHook(new Thread(SwingProjectSite::savePostsToFile));
    }
}
