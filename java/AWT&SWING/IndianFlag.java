import java.awt.*;
import javax.swing.*;

public class IndianFlag extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // Set background color (optional)
        this.setBackground(Color.WHITE);

        // Draw the flag rectangle
        int flagX = 50, flagY = 50;
        int flagWidth = 300, flagHeight = 200;
        g2.setColor(Color.BLACK);
        g2.drawRect(flagX, flagY, flagWidth, flagHeight);

        // Draw the Saffron rectangle
        g2.setColor(new Color(255, 153, 51)); // Saffron
        g2.fillRect(flagX, flagY, flagWidth, flagHeight / 3);

        // Draw the White rectangle
        g2.setColor(Color.WHITE); // White
        g2.fillRect(flagX, flagY + flagHeight / 3, flagWidth, flagHeight / 3);

        // Draw the Green rectangle
        g2.setColor(new Color(19, 136, 8)); // Green
        g2.fillRect(flagX, flagY + 2 * flagHeight / 3, flagWidth, flagHeight / 3);

        // Draw the Ashoka Chakra (Blue circle with 24 spokes)
        int chakraRadius = 30;
        int chakraX = flagX + flagWidth / 2;
        int chakraY = flagY + flagHeight / 2;
        g2.setColor(new Color(0, 0, 128)); // Navy Blue
        g2.drawOval(chakraX - chakraRadius, chakraY - chakraRadius, 2 * chakraRadius, 2 * chakraRadius);

        // Draw spokes
        for (int i = 0; i < 24; i++) {
            double angle = Math.toRadians(i * 15); // 360° divided by 24
            int x2 = chakraX + (int) (chakraRadius * Math.cos(angle));
            int y2 = chakraY + (int) (chakraRadius * Math.sin(angle));
            g2.drawLine(chakraX, chakraY, x2, y2);
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Indian Flag");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.add(new IndianFlag());
        frame.setVisible(true);
    }
}
