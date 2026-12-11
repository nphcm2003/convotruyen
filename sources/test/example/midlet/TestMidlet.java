package test.example.midlet;

import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

/* JADX INFO: loaded from: classes3.dex */
public class TestMidlet extends MIDlet {
    public static Display display;
    public static TestMidlet myMidlet;
    public static TestCanvas tcanvas;

    @Override // javax.microedition.midlet.MIDlet
    public void destroyApp(boolean z) {
    }

    @Override // javax.microedition.midlet.MIDlet
    public void pauseApp() {
    }

    public TestMidlet() {
        myMidlet = this;
        display = Display.getDisplay(this);
    }

    @Override // javax.microedition.midlet.MIDlet
    public void startApp() {
        if (tcanvas == null) {
            System.out.println("&&&&&TestMidlet.startApp!!!!!!!!!!!!!!");
            TestCanvas testCanvas = new TestCanvas();
            tcanvas = testCanvas;
            display.setCurrent(testCanvas);
            new Thread(tcanvas).start();
        }
    }
}
