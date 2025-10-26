import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.io.InputStream;

public class BackgroundPanel extends JPanel {
    private Image backgroundImage;
    private Color backgroundColor;

    // Constructor for solid color background
    public BackgroundPanel(Color bgColor) {
        this.backgroundColor = bgColor;
        setLayout(new GridBagLayout());
        setOpaque(true);
        setBackground(bgColor);
    }

    // Constructor for color background AND image
    public BackgroundPanel(Color bgColor, String imagePath) {
        this(bgColor); // Call color constructor first
        try {
            // Use getResourceAsStream for classpath access (robust for JAR files)
            InputStream is = getClass().getResourceAsStream(imagePath);
            if (is != null) {
                backgroundImage = ImageIO.read(is);
            } else {
                System.err.println("Image path not found: " + imagePath);
                backgroundImage = null;
            }
        } catch (IOException e) {
            System.err.println("Could not load background image: " + imagePath);
            e.printStackTrace();
            backgroundImage = null;
        } 
        // We set opaque to false here so the paintComponent override can work properly
        setOpaque(false); 
    }


    @Override
    protected void paintComponent(Graphics g) {
        // First, draw the background color
        g.setColor(backgroundColor);
        g.fillRect(0, 0, getWidth(), getHeight());
        
        // Then, draw the image on top if it exists
        if (backgroundImage != null) {
            // Scale the image to fit the panel
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
        
        // Finally, let the super class paint any child components
        super.paintComponent(g); 
    }
}