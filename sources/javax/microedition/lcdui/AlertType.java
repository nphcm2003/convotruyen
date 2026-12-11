package javax.microedition.lcdui;

/* JADX INFO: loaded from: classes2.dex */
public class AlertType {
    public static final AlertType ALARM = new AlertType();
    public static final AlertType CONFIRMATION = new AlertType();
    public static final AlertType ERROR = new AlertType();
    public static final AlertType INFO = new AlertType();
    public static final AlertType WARNING = new AlertType();

    public boolean playSound(Display display) {
        return false;
    }

    protected AlertType() {
    }
}
