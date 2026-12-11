package javax.microedition.lcdui;

import android.view.MenuItem;
import android.view.View;
import com.lori.app.PipActivity;
import java.util.Iterator;
import java.util.Vector;
import javax.microedition.midlet.MIDlet;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Displayable {
    protected CommandListener commandListener;
    Vector commands = new Vector();
    private Display currentDisplay;
    private int menuItemIds;
    Displayable preDisplayable;

    private void addCommandToDisplay(Command command, Display display) {
    }

    private void removeCommandFromDisplay(Command command, Display display) {
    }

    public abstract void disposeDisplayable();

    public abstract View getView();

    public abstract void initDisplayable(MIDlet mIDlet);

    public void setTitle(String str) {
    }

    private class CallbackOnMenuItemClickListener implements MenuItem.OnMenuItemClickListener {
        private Command source;

        public CallbackOnMenuItemClickListener(Command command) {
            this.source = command;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Displayable.this.commandListener == null) {
                return false;
            }
            Displayable.this.commandListener.commandAction(this.source, Displayable.this);
            return true;
        }
    }

    private void removeCommandsFromDisplay(Display display) {
        Iterator it = this.commands.iterator();
        while (it.hasNext()) {
            removeCommandFromDisplay((Command) it.next(), display);
        }
    }

    public void addCommand(Command command) {
        this.commands.addElement(command);
        Display display = this.currentDisplay;
        if (display != null) {
            addCommandToDisplay(command, display);
        }
    }

    public void addCommandsToDisplay(Display display) {
        Iterator it = this.commands.iterator();
        while (it.hasNext()) {
            addCommandToDisplay((Command) it.next(), display);
        }
    }

    public CommandListener getCommandListener() {
        return this.commandListener;
    }

    public Vector getCommands() {
        return this.commands;
    }

    public Display getCurrentDisplay() {
        return this.currentDisplay;
    }

    public int getHeight() {
        return PipActivity.displayHeight;
    }

    public Displayable getPreDisplayable() {
        return this.preDisplayable;
    }

    public int getWidth() {
        return PipActivity.displayWidth;
    }

    public boolean isShown() {
        return getView().isShown();
    }

    public void removeCommand(Command command) {
        this.commands.removeElement(command);
        Display display = this.currentDisplay;
        if (display != null) {
            removeCommandFromDisplay(command, display);
        }
    }

    public void setCommandListener(CommandListener commandListener) {
        this.commandListener = commandListener;
    }

    public void setCurrentDisplay(Display display) {
        Display display2 = this.currentDisplay;
        if (display2 != null) {
            removeCommandsFromDisplay(display2);
        }
        this.currentDisplay = display;
        if (display != null) {
            addCommandsToDisplay(display);
        }
    }

    public void setPreDisplayable(Displayable displayable) {
        this.preDisplayable = displayable;
    }
}
