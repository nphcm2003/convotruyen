package javax.microedition.lcdui;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import javax.microedition.midlet.MIDlet;

/* JADX INFO: loaded from: classes2.dex */
public class Alert extends Screen {
    public static final long DEFAULT_TIMEOUT = 3000;
    public static final int FOREVER = -2;
    private AlertDialog alert;
    private AlertDialog.Builder builder;
    private Thread eventThread;
    private Image image;
    private String message;
    private long timeout;
    private String title;
    private AlertType type;

    @Override // javax.microedition.lcdui.Displayable
    public View getView() {
        return null;
    }

    public Alert(String str) {
        this(str, null, null, null);
    }

    public Alert(String str, String str2, Image image, AlertType alertType) {
        this.timeout = DEFAULT_TIMEOUT;
        this.eventThread = Thread.currentThread();
        this.title = str;
        this.message = str2;
        this.image = image;
        this.type = alertType;
        AlertDialog.Builder builder = new AlertDialog.Builder(MIDlet.DEFAULT_ACTIVITY);
        this.builder = builder;
        String str3 = this.title;
        if (str3 != null) {
            builder.setTitle(str3);
        }
        String str4 = this.message;
        if (str4 != null) {
            this.builder.setMessage(str4);
        }
        Image image2 = this.image;
        if (image2 != null) {
            this.builder.setIcon(new BitmapDrawable(image2.getBitmap()));
        }
        this.builder.setCancelable(true);
    }

    @Override // javax.microedition.lcdui.Displayable
    public void addCommand(final Command command) {
        int i = 0;
        while (true) {
            if (i < this.commands.size()) {
                if (((Command) this.commands.elementAt(i)).getPriority() > command.getPriority()) {
                    this.commands.insertElementAt(command, i);
                    break;
                }
                i++;
            } else {
                this.commands.addElement(command);
                break;
            }
        }
        int commandType = command.getCommandType();
        if (commandType != 1 && commandType != 2 && commandType != 3) {
            this.builder.setPositiveButton(command.getLabel(), new DialogInterface.OnClickListener() { // from class: javax.microedition.lcdui.Alert.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    Alert.this.commandListener.commandAction(command, Alert.this);
                }
            });
        } else {
            this.builder.setNegativeButton(command.getLabel(), new DialogInterface.OnClickListener() { // from class: javax.microedition.lcdui.Alert.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    Alert.this.commandListener.commandAction(command, Alert.this);
                }
            });
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public void disposeDisplayable() {
        this.alert = null;
    }

    public Dialog getDialog() {
        return this.alert;
    }

    @Override // javax.microedition.lcdui.Displayable
    public void initDisplayable(MIDlet mIDlet) {
        this.alert = this.builder.create();
    }

    @Override // javax.microedition.lcdui.Displayable
    public void removeCommand(Command command) {
        this.commands.removeElement(command);
    }

    public void setTimeout(int i) {
        this.timeout = i;
    }
}
