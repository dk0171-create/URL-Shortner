import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Clipboard;
import java.security.SecureRandom;

public class urlShortner {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Simple URL Shortener");
        frame.setSize(400, 200);
        frame.setLayout(new FlowLayout());

        JLabel label = new JLabel("Enter URL:");
        JTextField input = new JTextField(25);
        JButton shortenBtn = new JButton("Shorten");
        JLabel output = new JLabel("Short URL: ---");

        frame.add(label);
        frame.add(input);
        frame.add(shortenBtn);
        frame.add(output);

        shortenBtn.addActionListener(e -> {
            String longUrl = input.getText().trim();
            if (longUrl.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter a URL.");
                return;
            }

            // Generate fake short URL
            String shortUrl = "http://short.ly/" + generateCode(6);
            output.setText("Short URL: " + shortUrl);

            // Copy to clipboard
            copyToClipboard(shortUrl);
            JOptionPane.showMessageDialog(frame, "Copied to clipboard: " + shortUrl);
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    private static String generateCode(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }

    private static void copyToClipboard(String text) {
        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        clipboard.setContents(new StringSelection(text), null);
    }
}
