package shopgame;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

public class ShopGame extends JFrame {

    private static ShopGame game_window;
    private static long last_frame_time;
    private static Image fon;
    private static Image gift;
    private static Image end;
    private static float drop_left = 200;
    private static float drop_top = -100;
    private static float drop_v = 200;
    private static int score = 0;

    public static void main(String[] args) throws IOException {
        fon = ImageIO.read(ShopGame.class.getResourceAsStream("fon.png"));
        gift = ImageIO.read(ShopGame.class.getResourceAsStream("gift.png")).getScaledInstance(90, 90, Image.SCALE_SMOOTH);
        end = ImageIO.read(ShopGame.class.getResourceAsStream("end.png")).getScaledInstance(400, 220, Image.SCALE_SMOOTH);

        game_window = new ShopGame();
        game_window.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        game_window.setLocation(200, 50);
        game_window.setSize(900, 500);
        game_window.setResizable(false);
        game_window.setTitle("Магазин подарков | Очки: 0");

        last_frame_time = System.nanoTime();
        GameField game_field = new GameField();

        game_field.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int x = e.getX();
                int y = e.getY();
                float drop_right = drop_left + 90;
                float drop_bottom = drop_top + 90;
                boolean is_drop = x >= drop_left && x <= drop_right && y >= drop_top && y <= drop_bottom;

                if (is_drop) {
                    drop_top = -100;
                    drop_left = (int) (Math.random() * (game_field.getWidth() - 90));
                    drop_v = drop_v + 15;
                    score++;
                    game_window.setTitle("Магазин подарков | Очки: " + score);
                }
            }
        });

        game_window.add(game_field);
        game_window.setVisible(true);
    }

    private static void onRepaint(Graphics g) {
        long current_time = System.nanoTime();
        float delta_time = (current_time - last_frame_time) * 0.000000001f;
        last_frame_time = current_time;

        drop_top = drop_top + drop_v * delta_time;
        g.drawImage(fon, 0, 0, 900, 500, null);
        g.drawImage(gift, (int) drop_left, (int) drop_top, null);

        if (drop_top > game_window.getHeight()) {
            g.drawImage(end, 250, 130, null);
        }
    }

    private static class GameField extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            onRepaint(g);
            repaint();
        }
    }
}
