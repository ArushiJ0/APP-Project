import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Post implements Serializable {
    // Required for serialization to ensure compatibility when loading the file
    private static final long serialVersionUID = 1L; 

    private String username;
    private String content;
    private LocalDateTime timestamp;

    public Post(String username, String content) {
        this.username = username;
        this.content = content;
        this.timestamp = LocalDateTime.now();
    }

    public String getUsername() { return username; }
    public String getContent() { return content; }

    // Formats the post for display in the feed
    public String getDisplayContent() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, HH:mm");
        return String.format("[%s @%s]\n%s", 
                             timestamp.format(formatter), 
                             username, 
                             content);
    }
}