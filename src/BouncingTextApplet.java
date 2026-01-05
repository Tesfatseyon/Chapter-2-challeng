import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;

public class BouncingTextApplet extends Applet implements Runnable {
    private Thread thread;
    private int x = 0; // starting x-coordinate
    private String text = "Tesfatseyon"; // replace with your name
    private boolean running = false;

    @Override
    public void init() {
        setSize(400, 200); // applet size
        setBackground(Color.BLACK); // background color
    }

    @Override
    public void start() {
        if (thread == null) {
            running = true;
            thread = new Thread(this);
            thread.start();
        }
    }

    @Override
    public void stop() {
        running = false;
        thread = null;
    }

    @Override
    public void run() {
        while (running) {
            x += 10; // move text to the right
            if (x > getWidth()) {
                x = 0; // reset when hitting right edge
            }
            repaint(); // redraw
            try {
                Thread.sleep(100); // pause for animation
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void paint(Graphics g) {
        g.setColor(Color.WHITE); // text color
        g.drawString(text, x, 100); // draw text at current x
    }
}
