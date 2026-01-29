import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Collections;
import javax.swing.*;

public class Tetris extends JPanel {

    private static final long serialVersionUID = 1L;

    private final Point[][][] Tetraminos = {
        // I
        {
            { p(0,1), p(1,1), p(2,1), p(3,1) },
            { p(1,0), p(1,1), p(1,2), p(1,3) },
            { p(0,1), p(1,1), p(2,1), p(3,1) },
            { p(1,0), p(1,1), p(1,2), p(1,3) }
        },
        // J
        {
            { p(0,1), p(1,1), p(2,1), p(2,0) },
            { p(1,0), p(1,1), p(1,2), p(2,2) },
            { p(0,1), p(1,1), p(2,1), p(0,2) },
            { p(1,0), p(1,1), p(1,2), p(0,0) }
        },
        // L
        {
            { p(0,1), p(1,1), p(2,1), p(2,2) },
            { p(1,0), p(1,1), p(1,2), p(0,2) },
            { p(0,1), p(1,1), p(2,1), p(0,0) },
            { p(1,0), p(1,1), p(1,2), p(2,0) }
        },
        // O
        {
            { p(0,0), p(1,0), p(0,1), p(1,1) },
            { p(0,0), p(1,0), p(0,1), p(1,1) },
            { p(0,0), p(1,0), p(0,1), p(1,1) },
            { p(0,0), p(1,0), p(0,1), p(1,1) }
        },
        // S
        {
            { p(1,0), p(2,0), p(0,1), p(1,1) },
            { p(0,0), p(0,1), p(1,1), p(1,2) },
            { p(1,0), p(2,0), p(0,1), p(1,1) },
            { p(0,0), p(0,1), p(1,1), p(1,2) }
        },
        // T
        {
            { p(1,0), p(0,1), p(1,1), p(2,1) },
            { p(1,0), p(0,1), p(1,1), p(1,2) },
            { p(0,1), p(1,1), p(2,1), p(1,2) },
            { p(1,0), p(1,1), p(2,1), p(1,2) }
        },
        // Z
        {
            { p(0,0), p(1,0), p(1,1), p(2,1) },
            { p(1,0), p(0,1), p(1,1), p(0,2) },
            { p(0,0), p(1,0), p(1,1), p(2,1) },
            { p(1,0), p(0,1), p(1,1), p(0,2) }
        }
    };

    private final Color[] colors = {
        Color.cyan, Color.blue, Color.orange,
        Color.yellow, Color.green, Color.magenta, Color.red
    };

    private Color[][] well;
    private Point pieceOrigin;
    private int currentPiece, rotation;
    private long score;
    private final ArrayList<Integer> bag = new ArrayList<>();

    public Tetris() {
        setPreferredSize(new Dimension(12 * 26, 23 * 26));
        setBackground(Color.BLACK);
        init();
        setupKeys();
        new Timer(1000, e -> drop()).start();
    }

    private void init() {
        well = new Color[12][23];
        for (int x = 0; x < 12; x++) {
            for (int y = 0; y < 23; y++) {
                well[x][y] = (x == 0 || x == 11 || y == 22)
                        ? Color.GRAY : Color.BLACK;
            }
        }
        newPiece();
    }

    private void newPiece() {
        pieceOrigin = new Point(5, 1);
        rotation = 0;
        if (bag.isEmpty()) {
            for (int i = 0; i < 7; i++) bag.add(i);
            Collections.shuffle(bag);
        }
        currentPiece = bag.remove(0);
    }

    private boolean collides(int x, int y, int r) {
        for (Point p : Tetraminos[currentPiece][r]) {
            int nx = p.x + x;
            int ny = p.y + y;
            if (nx < 0 || nx >= 12 || ny < 0 || ny >= 23 ||
                well[nx][ny] != Color.BLACK) {
                return true;
            }
        }
        return false;
    }

    private void rotate(int dir) {
        int nr = (rotation + dir + 4) % 4;
        if (!collides(pieceOrigin.x, pieceOrigin.y, nr)) {
            rotation = nr;
        }
        repaint();
    }

    private void move(int dx) {
        if (!collides(pieceOrigin.x + dx, pieceOrigin.y, rotation)) {
            pieceOrigin.x += dx;
        }
        repaint();
    }

    private void drop() {
        if (!collides(pieceOrigin.x, pieceOrigin.y + 1, rotation)) {
            pieceOrigin.y++;
        } else {
            fixToWell();
        }
        repaint();
    }

    private void fixToWell() {
        for (Point p : Tetraminos[currentPiece][rotation]) {
            well[pieceOrigin.x + p.x][pieceOrigin.y + p.y] =
                    colors[currentPiece];
        }
        clearRows();
        newPiece();
    }

    private void clearRows() {
        for (int y = 21; y > 0; y--) {
            boolean full = true;
            for (int x = 1; x < 11; x++) {
                if (well[x][y] == Color.BLACK) {
                    full = false;
                    break;
                }
            }
            if (full) {
                for (int yy = y; yy > 0; yy--) {
                    for (int x = 1; x < 11; x++) {
                        well[x][yy] = well[x][yy - 1];
                    }
                }
                score += 100;
                y++;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (int x = 0; x < 12; x++) {
            for (int y = 0; y < 23; y++) {
                g.setColor(well[x][y]);
                g.fillRect(x * 26, y * 26, 25, 25);
            }
        }

        g.setColor(colors[currentPiece]);
        for (Point p : Tetraminos[currentPiece][rotation]) {
            g.fillRect((pieceOrigin.x + p.x) * 26,
                       (pieceOrigin.y + p.y) * 26,
                       25, 25);
        }

        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 10, 20);
    }

    private void setupKeys() {
        setFocusable(true);
        requestFocusInWindow();

        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT -> move(-1);
                    case KeyEvent.VK_RIGHT -> move(1);
                    case KeyEvent.VK_UP -> rotate(1);
                    case KeyEvent.VK_DOWN -> rotate(-1);
                    case KeyEvent.VK_SPACE -> drop();
                }
            }
        });
    }

    private static Point p(int x, int y) {
        return new Point(x, y);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Tetris");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.add(new Tetris());
            f.pack();
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });
    }
}
