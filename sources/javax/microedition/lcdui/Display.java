package javax.microedition.lcdui;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.lori.app.PipActivity;
import java.util.Hashtable;
import javax.microedition.midlet.MIDlet;

/* JADX INFO: loaded from: classes2.dex */
public class Display {
    public static final int ALERT = 1;
    public static final int CHOICE_GROUP_ELEMENT = 2;
    public static final int COLOR_BACKGROUND = 0;
    public static final int COLOR_BORDER = 2;
    public static final int COLOR_FOREGROUND = 1;
    public static final int COLOR_HIGHLIGHTED_BACKGROUND = 3;
    public static final int COLOR_HIGHLIGHTED_BORDER = 5;
    public static final int COLOR_HIGHLIGHTED_FOREGROUND = 4;
    private static final Hashtable DISPLAYS = new Hashtable(1);
    public static final int LIST_ELEMENT = 0;
    private Displayable current;
    private MIDlet midlet;

    public int getBestImageHeight(int i) {
        return 48;
    }

    public int getBestImageWidth(int i) {
        return 48;
    }

    public int getColor(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 16777215;
        }
        if (i == 2) {
            return 8947848;
        }
        if (i == 3) {
            return 16745984;
        }
        if (i != 4) {
            return i != 5 ? 16711680 : 11184810;
        }
        return 0;
    }

    private Display(MIDlet mIDlet) {
        this.midlet = mIDlet;
    }

    public static Display getDisplay(MIDlet mIDlet) {
        Hashtable hashtable = DISPLAYS;
        Display display = (Display) hashtable.get(mIDlet);
        if (display != null) {
            return display;
        }
        Display display2 = new Display(mIDlet);
        hashtable.put(mIDlet, display2);
        return display2;
    }

    public Displayable getCurrent() {
        return this.current;
    }

    public MIDlet getMIDlet() {
        return this.midlet;
    }

    public void setCurrent(final Alert alert, Displayable displayable) {
        setCurrent(displayable);
        ((PipActivity) MIDlet.DEFAULT_ACTIVITY).invokeAndWait(new Runnable() { // from class: javax.microedition.lcdui.Display.1
            @Override // java.lang.Runnable
            public void run() {
                alert.initDisplayable(Display.this.midlet);
                alert.getDialog().show();
            }
        });
    }

    public void setCurrent(Displayable displayable) {
        if (displayable == null) {
            return;
        }
        if (displayable instanceof Alert) {
            setCurrent((Alert) displayable, this.current);
            return;
        }
        final Displayable displayable2 = this.current;
        if (displayable != displayable2) {
            displayable.preDisplayable = displayable2;
            if ((displayable instanceof Canvas) && (displayable2 instanceof Form)) {
                System.out.println("back form Form -> Canvas (hide input method)!!!!!!!");
                ((InputMethodManager) MIDlet.DEFAULT_ACTIVITY.getSystemService("input_method")).hideSoftInputFromWindow(MIDlet.DEFAULT_ACTIVITY.getCurrentFocus().getWindowToken(), 2);
            }
            this.current = displayable;
            this.midlet.invokeAndWait(new Runnable() { // from class: javax.microedition.lcdui.Display.2
                @Override // java.lang.Runnable
                public void run() {
                    Displayable displayable3 = displayable2;
                    View view = null;
                    if (displayable3 != null) {
                        displayable3.setCurrentDisplay(null);
                    }
                    if (Display.this.current != null) {
                        Display.this.current.setCurrentDisplay(Display.this);
                        Display.this.current.initDisplayable(Display.this.midlet);
                        view = Display.this.current.getView();
                    }
                    if (view != null) {
                        ((PipActivity) MIDlet.DEFAULT_ACTIVITY).setCurrentDisplay(Display.this.current);
                    }
                }
            });
        }
    }
}
