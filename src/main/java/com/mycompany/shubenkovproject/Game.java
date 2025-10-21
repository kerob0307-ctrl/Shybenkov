import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class Game extends JPanel {

    private BufferedImage logo;
    private int x = 20, y = 40;
    private int vx = 3, vy = 2;
    private final Timer timer;

    public Game() {
        setPreferredSize(new Dimension(800, 450));
        setBackground(Color.WHITE);

        try {
            // Загружаем логотип из src/main/resources/Images
            logo = ImageIO.read(getClass().getResource("/Images/logoSyn.png"));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Не удалось загрузить /Images/logoSyn.png\n" + e,
                    "Ошибка загрузки", JOptionPane.ERROR_MESSAGE);
        }

        // Таймер ~60 кадров в секунду
        timer = new Timer(16, e -> { move(); repaint(); });
        timer.start();

        // Управление: ПРОБЕЛ — пауза/продолжить; +/- — изменить скорость
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_SPACE -> { if (timer.isRunning()) timer.stop(); else timer.start(); }
                    case KeyEvent.VK_PLUS, KeyEvent.VK_EQUALS -> speed(1);
                    case KeyEvent.VK_MINUS -> speed(-1);
                }
            }
        });
    }

    private void speed(int d) {
        vx += (vx >= 0 ? 1 : -1) * d;
        vy += (vy >= 0 ? 1 : -1) * d;
        if (vx == 0) vx = 1;
        if (vy == 0) vy = 1;
    }

    private void move() {
        if (logo == null) return;
        int w = getWidth(), h = getHeight();
        int lw = logo.getWidth(), lh = logo.getHeight();
        x += vx; y += vy;
        if (x < 0 || x + lw > w) vx = -vx;
        if (y < 0 || y + lh > h) vy = -vy;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setFont(new Font("SansSerif", Font.BOLD, 20));
        g2.setColor(Color.BLACK);
        g2.drawString("Онлайн-обучение: курсы, вебинары, тесты, сертификаты", 16, 28);
        if (logo != null) g2.drawImage(logo, x, y, null);
        g2.dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Online Learning — demo");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setContentPane(new Game());
            f.pack();
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });
    }
}

