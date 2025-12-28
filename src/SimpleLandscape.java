import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SimpleLandscape extends JPanel {
    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 600;
    private final List<Bird> birds;

    public SimpleLandscape() {
        this.setPreferredSize(new Dimension(WINDOW_WIDTH, WINDOW_HEIGHT));
        this.setBackground(new Color(135, 206, 235));

        birds = new ArrayList<>();
        birds.add(new Bird(100, 150));
        birds.add(new Bird(150, 130));
        birds.add(new Bird(200, 170));
        birds.add(new Bird(500, 100));
        birds.add(new Bird(550, 120));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        drawGround(g2d);
        drawSun(g2d);
        drawClouds(g2d);
        drawHouse(g2d);
        drawBirds(g2d);
    }

    private void drawGround(Graphics2D g2d) {
        // земля
        g2d.setColor(Color.GREEN);
        g2d.fillRect(0, 450, WINDOW_WIDTH, 150);

        // Линия горизонта
        g2d.setColor(Color.DARK_GRAY);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawLine(0, 450, WINDOW_WIDTH, 450);
    }

    private void drawSun(Graphics2D g2d) {
        // солнце
        g2d.setColor(Color.YELLOW);
        g2d.fillOval(700, 50, 60, 60);

        // контур
        g2d.setColor(Color.ORANGE);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawOval(700, 50, 60, 60);
    }

    private void drawClouds(Graphics2D g2d) {
        g2d.setColor(Color.WHITE);

        // облака
        g2d.fillOval(100, 80, 60, 40);
        g2d.fillOval(130, 70, 70, 40);
        g2d.fillOval(160, 80, 60, 40);

        g2d.fillOval(300, 100, 50, 35);
        g2d.fillOval(330, 90, 60, 35);
        g2d.fillOval(360, 100, 50, 35);

        g2d.fillOval(500, 70, 70, 45);
        g2d.fillOval(530, 60, 80, 45);
        g2d.fillOval(560, 70, 70, 45);
    }

    private void drawHouse(Graphics2D g2d) {
        int houseY = 450 - 150;
        int houseX = 350;
        int width = 150;
        int height = 150;

        // Фундамент
        g2d.setColor(new Color(120, 90, 60));
        g2d.fillRect(houseX - 5, houseY + height - 10, width + 10, 15);

        // Стены
        g2d.setColor(new Color(240, 230, 200));
        g2d.fillRect(houseX, houseY, width, height);

        // Контур стен
        g2d.setColor(Color.DARK_GRAY);
        g2d.setStroke(new BasicStroke(3));
        g2d.drawRect(houseX, houseY, width, height);

        // Крыша
        g2d.setColor(new Color(180, 60, 60));
        int[] roofX = {houseX - 10, houseX + width/2, houseX + width + 10};
        int[] roofY = {houseY, houseY - 50, houseY};
        g2d.fillPolygon(roofX, roofY, 3);

        // Окно
        g2d.setColor(new Color(100, 80, 60));
        g2d.fillRect(houseX + 30, houseY + 50, 40, 40);

        g2d.setColor(new Color(200, 230, 255));
        g2d.fillRect(houseX + 33, houseY + 53, 34, 34);

        g2d.setColor(Color.BLACK);
        g2d.drawLine(houseX + 50, houseY + 53, houseX + 50, houseY + 87);
        g2d.drawLine(houseX + 33, houseY + 70, houseX + 67, houseY + 70);

        // Дверь
        int doorHeight = 80;
        int doorY = houseY + height - doorHeight;
        g2d.setColor(new Color(139, 69, 19));
        g2d.fillRect(houseX + width - 70, doorY, 40, doorHeight);

        // Контур двери
        g2d.setColor(Color.DARK_GRAY);
        g2d.drawRect(houseX + width - 70, doorY, 40, doorHeight);

        // Ручка двери
        g2d.setColor(Color.YELLOW);
        g2d.fillOval(houseX + width - 75, doorY + doorHeight/2, 8, 8);

        // Труба
        g2d.setColor(new Color(100, 100, 100));
        g2d.fillRect(houseX + 100, houseY - 40, 20, 40);
    }

    private void drawBirds(Graphics2D g2d) {
        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(2));

        for (Bird bird : birds) {
            bird.draw(g2d);
        }
    }

    private static class Bird {
        private final int x, y;

        public Bird(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void draw(Graphics2D g2d) {
            // птица
            g2d.drawArc(x, y, 20, 10, 0, 180);
            g2d.drawArc(x + 10, y, 20, 10, 0, 180);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Простой пейзаж с домом на земле");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            SimpleLandscape panel = new SimpleLandscape();
            frame.add(panel);

            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}