package test.example.midlet;

import androidx.core.view.ViewCompat;
import com.lori.app.PipActivity;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: classes3.dex */
public class TestCanvas extends Canvas implements Runnable, CommandListener {
    public static final Font FONT;
    public static final int FONT_HEIGHT;
    private static int gKey;
    public Graphics g;
    boolean isRunning = true;

    @Override // javax.microedition.lcdui.CommandListener
    public void commandAction(Command command, Displayable displayable) {
    }

    @Override // javax.microedition.lcdui.Canvas
    protected void keyReleased(int i) {
    }

    @Override // javax.microedition.lcdui.Canvas
    protected void pointerDragged(int i, int i2) {
    }

    @Override // javax.microedition.lcdui.Canvas
    protected void pointerPressed(int i, int i2) {
    }

    @Override // javax.microedition.lcdui.Canvas
    protected void pointerReleased(int i, int i2) {
    }

    static {
        Font font = Font.getFont(0, 0, 0);
        FONT = font;
        FONT_HEIGHT = font.getHeight();
    }

    public TestCanvas() {
        setFullScreenMode(true);
    }

    @Override // javax.microedition.lcdui.Canvas
    protected void keyPressed(int i) {
        gKey = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (this.isRunning) {
            try {
                repaint();
                serviceRepaints();
                Thread.sleep(50L);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // javax.microedition.lcdui.Canvas
    protected void paint(Graphics graphics) {
        if (this.g == null) {
            this.g = graphics;
        }
        Font font = this.g.getFont();
        Font font2 = FONT;
        if (font != font2) {
            this.g.setFont(font2);
        }
        this.g.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.g.fillRect(0, 0, PipActivity.displayWidth, PipActivity.displayHeight);
        this.g.setColor(-1);
        this.g.drawString("Hello!!", 0, 0, 0);
    }
}
